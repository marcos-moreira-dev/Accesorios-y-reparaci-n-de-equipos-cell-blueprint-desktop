package com.marcosmoreira.appdemo.modules.enviostercero;

import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.module.WorkspaceView;
import com.marcosmoreira.appdemo.app.navigation.ModuleId;
import com.marcosmoreira.appdemo.core.query.PageRequest;
import com.marcosmoreira.appdemo.core.query.PageResult;
import com.marcosmoreira.appdemo.core.ui.components.AppPaginationBar;
import com.marcosmoreira.appdemo.core.ui.components.AppStatusBadge;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import com.marcosmoreira.appdemo.core.ui.controls.AppCheckBox;
import com.marcosmoreira.appdemo.core.ui.controls.AppComboBox;
import com.marcosmoreira.appdemo.core.ui.controls.AppDatePicker;
import com.marcosmoreira.appdemo.core.ui.controls.AppSearchField;
import com.marcosmoreira.appdemo.core.ui.model.StatusBadgeModel;
import com.marcosmoreira.appdemo.core.ui.util.TableViewFactory;
import com.marcosmoreira.appdemo.core.util.DateTimeFormatters;
import com.marcosmoreira.appdemo.domain.serviciotecnico.CasoTecnico;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class EnviosTerceroWorkspaceView implements WorkspaceView {

    private static final int PAGE_SIZE = 5;

    private final ModuleContext context;
    private final EnviosTerceroFacade facade;
    private final EnviosTerceroFilters filters = new EnviosTerceroFilters();

    private final ObservableList<EnviosTerceroRowModel> rows = FXCollections.observableArrayList();
    private final TableView<EnviosTerceroRowModel> tableView = new TableView<>(rows);
    private final VBox summaryContent = new VBox(12);
    private final Label countLabel = new Label();
    private final AppPaginationBar paginationBar = new AppPaginationBar();

    private AppSearchField searchField;
    private AppComboBox<String> estadoCombo;
    private AppComboBox<String> terceroCombo;
    private AppComboBox<String> sucursalCombo;
    private AppDatePicker fechaPicker;
    private AppCheckBox soloRetrasadosCheck;

    public EnviosTerceroWorkspaceView(ModuleContext context, EnviosTerceroFacade facade) {
        this.context = context;
        this.facade = facade;
        configureTable();
    }

    @Override
    public Node buildContent() {
        BorderPane leftPanel = new BorderPane();
        leftPanel.setTop(buildLeftHeader());
        leftPanel.setCenter(tableView);
        leftPanel.setBottom(paginationBar);
        BorderPane.setMargin(paginationBar, new Insets(12, 0, 0, 0));

        ScrollPane summaryPane = new ScrollPane(summaryContent);
        summaryPane.setFitToWidth(true);
        summaryPane.getStyleClass().add("app-recepcion-summary-scroll");

        SplitPane splitPane = new SplitPane(leftPanel, summaryPane);
        splitPane.setOrientation(Orientation.HORIZONTAL);
        splitPane.setDividerPositions(0.68);
        splitPane.getStyleClass().add("app-recepcion-split-pane");
        return splitPane;
    }

    @Override
    public Node buildFilters() {
        FlowPane filtersPane = new FlowPane(10, 8);
        filtersPane.getStyleClass().add("app-filter-strip");

        searchField = new AppSearchField("Caso, cliente, equipo o tercero");
        searchField.setPrefWidth(260);
        searchField.textProperty().addListener((obs, o, n) -> { filters.setSearchText(n); refreshResults(0); });

        estadoCombo = comboWithItems(facade.estados(), v -> { filters.setEstado(v); refreshResults(0); });
        terceroCombo = comboWithItems(facade.terceros(), v -> { filters.setTercero(v); refreshResults(0); });
        sucursalCombo = comboWithItems(facade.sucursales(), v -> { filters.setSucursal(v); refreshResults(0); });

        fechaPicker = new AppDatePicker();
        fechaPicker.valueProperty().addListener((obs, o, n) -> { filters.setFecha(n); refreshResults(0); });

        soloRetrasadosCheck = new AppCheckBox("Solo retrasados o pendientes");
        soloRetrasadosCheck.selectedProperty().addListener((obs, o, n) -> { filters.setSoloRetrasados(n); refreshResults(0); });

        AppButton clearButton = AppButton.secondary("Limpiar filtros");
        clearButton.setOnAction(e -> clearFilters());

        filtersPane.getChildren().addAll(
                labelledFilter("Buscar", searchField), labelledFilter("Estado", estadoCombo),
                labelledFilter("Tercero", terceroCombo), labelledFilter("Sucursal", sucursalCombo),
                labelledFilter("Fecha", fechaPicker), soloRetrasadosCheck, clearButton
        );
        return filtersPane;
    }

    @Override public Node buildFooter() { return null; }

    @Override
    public void onActivate() { refreshResults(context.state().getPageIndex()); }

    public void refreshResults(int pageIndex) {
        context.state().setPageIndex(pageIndex);
        PageResult<EnviosTerceroRowModel> result = facade.getEnvios(filters, PageRequest.of(pageIndex, PAGE_SIZE));
        rows.setAll(result.getItems());
        paginationBar.setPageResult(result);
        paginationBar.setOnPrev(() -> refreshResults(Math.max(0, context.state().getPageIndex() - 1)));
        paginationBar.setOnNext(() -> refreshResults(context.state().getPageIndex() + 1));
        countLabel.setText(result.getTotalItems() + " envios visibles");
        if (!rows.isEmpty()) selectRememberedOrFirst(); else rebuildSummary(null);
    }

    @SuppressWarnings("unchecked")
    private void configureTable() {
        tableView.getStyleClass().add("app-recepcion-table");
        tableView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        tableView.setPlaceholder(new Label("No hay envios a tercero para los filtros actuales."));

        tableView.getColumns().addAll(
                TableViewFactory.<EnviosTerceroRowModel, String>createColumn("Caso", 90, 100, c -> new ReadOnlyStringWrapper(c.getValue().caso())),
                TableViewFactory.<EnviosTerceroRowModel, String>createColumn("Cliente", 160, 180, c -> new ReadOnlyStringWrapper(c.getValue().cliente())),
                TableViewFactory.<EnviosTerceroRowModel, String>createColumn("Equipo", 150, 170, c -> new ReadOnlyStringWrapper(c.getValue().equipo())),
                TableViewFactory.<EnviosTerceroRowModel, String>createColumn("Tercero", 180, 200, c -> new ReadOnlyStringWrapper(c.getValue().tercero())),
                TableViewFactory.<EnviosTerceroRowModel, String>createColumn("Estado", 140, 150, c -> new ReadOnlyStringWrapper(c.getValue().estado())),
                TableViewFactory.<EnviosTerceroRowModel, String>createColumn("Fecha envio", 120, 130, c -> new ReadOnlyStringWrapper(c.getValue().fechaEnvio())),
                TableViewFactory.<EnviosTerceroRowModel, String>createColumn("Fecha retorno", 120, 130, c -> new ReadOnlyStringWrapper(c.getValue().fechaRetorno())),
                TableViewFactory.<EnviosTerceroRowModel, String>createColumn("Costo", 90, 100, c -> new ReadOnlyStringWrapper(c.getValue().costo()))
        );

        tableView.getSelectionModel().selectedItemProperty().addListener((obs, o, n) -> {
            context.state().setSelectedItemId(n != null ? n.caso() : null);
            rebuildSummary(n != null ? facade.findByCasoId(n.caso()) : null);
        });
    }

    private Node buildLeftHeader() {
        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);
        Label title = new Label("Bandeja de envios a tercero");
        title.getStyleClass().add("section-card-title");
        countLabel.getStyleClass().add("section-card-text");
        Region spacer = new Region(); HBox.setHgrow(spacer, Priority.ALWAYS);
        AppButton openButton = AppButton.secondary("Abrir ficha de envio");
        openButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Ficha de envio", "Selecciona un envio para abrir su detalle"));
        header.getChildren().addAll(title, countLabel, spacer, openButton);
        return header;
    }

    private void rebuildSummary(CasoTecnico caso) {
        summaryContent.getChildren().clear();
        summaryContent.getStyleClass().add("app-recepcion-summary-panel");
        if (caso == null) {
            Label empty = new Label("Seleccione un caso para consultar seguimiento, fechas, costo y retorno.");
            empty.setWrapText(true); empty.getStyleClass().add("section-card-text");
            summaryContent.getChildren().add(empty); return;
        }
        summaryContent.getChildren().addAll(summaryBlockResumen(caso), summaryBlockAcciones(caso));
    }

    private Node summaryBlockResumen(CasoTecnico caso) {
        VBox box = summarySection("Resumen del envio");
        box.getChildren().addAll(
                summaryLabel("Caso", caso.casoId()), summaryLabel("Cliente", caso.cliente()),
                summaryLabel("Equipo", caso.equipo()), summaryLabel("Estado", caso.estado()),
                summaryLabel("Tercero", "Taller Externo OpticaTech"),
                summaryLabel("Fecha promesa", DateTimeFormatters.formatLocalDate(caso.fechaPromesa())),
                summaryLabel("Falla reportada", caso.fallaReportada())
        );
        return box;
    }

    private Node summaryBlockAcciones(CasoTecnico caso) {
        VBox box = summarySection("Acciones rapidas");
        AppButton registrarButton = AppButton.primary("Registrar seguimiento");
        registrarButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Seguimiento registrado", "Accion simulada para " + caso.casoId()));
        AppButton retornoButton = AppButton.secondary("Registrar retorno");
        retornoButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Retorno registrado", caso.casoId() + " volvio al taller"));
        AppButton reparacionesButton = AppButton.secondary("Ir a reparaciones");
        reparacionesButton.setOnAction(e -> context.appContext().navigationService().navigateTo(ModuleId.REPARACIONES));
        box.getChildren().addAll(registrarButton, retornoButton, reparacionesButton);
        return box;
    }

    private VBox summarySection(String title) {
        VBox box = new VBox(8);
        box.getStyleClass().addAll("section-card", "app-summary-section");
        Label titleLabel = new Label(title); titleLabel.getStyleClass().add("section-card-title");
        box.getChildren().add(titleLabel); return box;
    }

    private VBox summaryLabel(String label, String value) {
        VBox box = new VBox(2);
        Label labelNode = new Label(label); labelNode.getStyleClass().add("app-summary-field-label");
        Node valueNode;
        if ("Estado".equals(label)) {
            valueNode = new AppStatusBadge(StatusBadgeModel.info(value));
        } else {
            Label valueLabel = new Label(value); valueLabel.setWrapText(true);
            valueLabel.getStyleClass().add("app-summary-field-value"); valueNode = valueLabel;
        }
        box.getChildren().addAll(labelNode, valueNode); return box;
    }

    private <T> AppComboBox<T> comboWithItems(java.util.List<T> items, java.util.function.Consumer<T> onChange) {
        AppComboBox<T> combo = new AppComboBox<>();
        combo.getItems().addAll(items);
        if (!items.isEmpty()) combo.setValue(items.get(0));
        combo.valueProperty().addListener((obs, o, n) -> onChange.accept(n));
        return combo;
    }

    private VBox labelledFilter(String label, Node node) {
        VBox box = new VBox(4);
        Label caption = new Label(label); caption.getStyleClass().add("app-form-helper");
        box.getChildren().addAll(caption, node); return box;
    }

    private void selectRememberedOrFirst() {
        String selectedItemId = context.state().getSelectedItemId();
        if (selectedItemId != null) {
            for (EnviosTerceroRowModel row : rows) {
                if (row.caso().equals(selectedItemId)) { tableView.getSelectionModel().select(row); return; }
            }
        }
        tableView.getSelectionModel().selectFirst();
    }

    private void clearFilters() {
        filters.clear(); searchField.clear();
        estadoCombo.setValue("Todos"); terceroCombo.setValue("Todos");
        sucursalCombo.setValue("Todas"); fechaPicker.setValue(null);
        soloRetrasadosCheck.setSelected(false);
        refreshResults(0);
    }
}
