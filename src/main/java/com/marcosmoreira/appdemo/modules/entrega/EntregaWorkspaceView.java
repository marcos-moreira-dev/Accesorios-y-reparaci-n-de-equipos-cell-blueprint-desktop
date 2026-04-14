package com.marcosmoreira.appdemo.modules.entrega;

import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.module.WorkspaceView;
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

public class EntregaWorkspaceView implements WorkspaceView {

    private static final int PAGE_SIZE = 5;

    private final ModuleContext context;
    private final EntregaFacade facade;
    private final EntregaFilters filters = new EntregaFilters();

    private final ObservableList<EntregaRowModel> rows = FXCollections.observableArrayList();
    private final TableView<EntregaRowModel> tableView = new TableView<>(rows);
    private final VBox summaryContent = new VBox(12);
    private final Label countLabel = new Label();
    private final AppPaginationBar paginationBar = new AppPaginationBar();

    private AppSearchField searchField;
    private AppComboBox<String> estadoCombo;
    private AppComboBox<String> tecnicoCombo;
    private AppComboBox<String> sucursalCombo;
    private AppDatePicker fechaPicker;
    private AppCheckBox soloListosCheck;

    public EntregaWorkspaceView(ModuleContext context, EntregaFacade facade) {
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

        searchField = new AppSearchField("Caso, cliente, equipo o tecnico");
        searchField.setPrefWidth(260);
        searchField.textProperty().addListener((obs, o, n) -> { filters.setSearchText(n); refreshResults(0); });

        estadoCombo = comboWithItems(facade.estados(), v -> { filters.setEstado(v); refreshResults(0); });
        tecnicoCombo = comboWithItems(facade.tecnicos(), v -> { filters.setTecnico(v); refreshResults(0); });
        sucursalCombo = comboWithItems(facade.sucursales(), v -> { filters.setSucursal(v); refreshResults(0); });

        fechaPicker = new AppDatePicker();
        fechaPicker.valueProperty().addListener((obs, o, n) -> { filters.setFecha(n); refreshResults(0); });

        soloListosCheck = new AppCheckBox("Solo listos para entrega");
        soloListosCheck.selectedProperty().addListener((obs, o, n) -> { filters.setSoloListosParaEntrega(n); refreshResults(0); });

        AppButton clearButton = AppButton.secondary("Limpiar filtros");
        clearButton.setOnAction(e -> clearFilters());

        filtersPane.getChildren().addAll(
                labelledFilter("Buscar", searchField), labelledFilter("Estado", estadoCombo),
                labelledFilter("Tecnico", tecnicoCombo), labelledFilter("Sucursal", sucursalCombo),
                labelledFilter("Fecha", fechaPicker), soloListosCheck, clearButton
        );
        return filtersPane;
    }

    @Override public Node buildFooter() { return null; }

    @Override
    public void onActivate() { refreshResults(context.state().getPageIndex()); }

    public void refreshResults(int pageIndex) {
        context.state().setPageIndex(pageIndex);
        PageResult<EntregaRowModel> result = facade.getEntregas(filters, PageRequest.of(pageIndex, PAGE_SIZE));
        rows.setAll(result.getItems());
        paginationBar.setPageResult(result);
        paginationBar.setOnPrev(() -> refreshResults(Math.max(0, context.state().getPageIndex() - 1)));
        paginationBar.setOnNext(() -> refreshResults(context.state().getPageIndex() + 1));
        countLabel.setText(result.getTotalItems() + " entregas visibles");
        if (!rows.isEmpty()) selectRememberedOrFirst(); else rebuildSummary(null);
    }

    @SuppressWarnings("unchecked")
    private void configureTable() {
        tableView.getStyleClass().add("app-recepcion-table");
        tableView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        tableView.setPlaceholder(new Label("No hay entregas para los filtros actuales."));

        tableView.getColumns().addAll(
                TableViewFactory.<EntregaRowModel, String>createColumn("Caso", 90, 100, c -> new ReadOnlyStringWrapper(c.getValue().caso())),
                TableViewFactory.<EntregaRowModel, String>createColumn("Cliente", 160, 180, c -> new ReadOnlyStringWrapper(c.getValue().cliente())),
                TableViewFactory.<EntregaRowModel, String>createColumn("Equipo", 150, 170, c -> new ReadOnlyStringWrapper(c.getValue().equipo())),
                TableViewFactory.<EntregaRowModel, String>createColumn("Estado", 140, 150, c -> new ReadOnlyStringWrapper(c.getValue().estado())),
                TableViewFactory.<EntregaRowModel, String>createColumn("Saldo", 100, 110, c -> new ReadOnlyStringWrapper(c.getValue().saldo())),
                TableViewFactory.<EntregaRowModel, String>createColumn("Fecha promesa", 120, 130, c -> new ReadOnlyStringWrapper(c.getValue().fechaPromesa())),
                TableViewFactory.<EntregaRowModel, String>createColumn("Tecnico", 140, 150, c -> new ReadOnlyStringWrapper(c.getValue().tecnico())),
                TableViewFactory.<EntregaRowModel, String>createColumn("Fecha entrega", 120, 130, c -> new ReadOnlyStringWrapper(c.getValue().fechaEntrega()))
        );

        tableView.getSelectionModel().selectedItemProperty().addListener((obs, o, n) -> {
            context.state().setSelectedItemId(n != null ? n.caso() : null);
            rebuildSummary(n != null ? facade.findByCasoId(n.caso()) : null);
        });
    }

    private Node buildLeftHeader() {
        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);
        Label title = new Label("Bandeja de entregas");
        title.getStyleClass().add("section-card-title");
        countLabel.getStyleClass().add("section-card-text");
        Region spacer = new Region(); HBox.setHgrow(spacer, Priority.ALWAYS);
        AppButton openButton = AppButton.secondary("Abrir ficha de entrega");
        openButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Ficha de entrega", "Selecciona una entrega para abrir su detalle"));
        header.getChildren().addAll(title, countLabel, spacer, openButton);
        return header;
    }

    private void rebuildSummary(CasoTecnico caso) {
        summaryContent.getChildren().clear();
        summaryContent.getStyleClass().add("app-recepcion-summary-panel");
        if (caso == null) {
            Label empty = new Label("Seleccione un caso para consultar validacion final, accesorios, saldo y notificacion.");
            empty.setWrapText(true); empty.getStyleClass().add("section-card-text");
            summaryContent.getChildren().add(empty); return;
        }
        summaryContent.getChildren().addAll(summaryBlockResumen(caso), summaryBlockChecklist(caso), summaryBlockAcciones(caso));
    }

    private Node summaryBlockResumen(CasoTecnico caso) {
        VBox box = summarySection("Resumen de la entrega");
        box.getChildren().addAll(
                summaryLabel("Caso", caso.casoId()), summaryLabel("Cliente", caso.cliente()),
                summaryLabel("Equipo", caso.equipo()), summaryLabel("Estado", caso.estado()),
                summaryLabel("Tecnico", caso.tecnicoSugerido()),
                summaryLabel("Fecha promesa", DateTimeFormatters.formatLocalDate(caso.fechaPromesa()))
        );
        return box;
    }

    private Node summaryBlockChecklist(CasoTecnico caso) {
        VBox box = summarySection("Checklist de liberacion");
        GridPane grid = new GridPane();
        grid.setHgap(12); grid.setVgap(8);
        grid.add(summaryLabel("Enciende", caso.enciende()), 0, 0);
        grid.add(summaryLabel("Carga", caso.carga()), 1, 0);
        grid.add(summaryLabel("Accesorios", caso.accesoriosRecibidos()), 0, 1, 2, 1);
        box.getChildren().add(grid);
        return box;
    }

    private Node summaryBlockAcciones(CasoTecnico caso) {
        VBox box = summarySection("Acciones rapidas");
        AppButton confirmarButton = AppButton.primary("Confirmar entrega");
        confirmarButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Entrega confirmada", caso.casoId() + " entregado al cliente"));
        AppButton notificarButton = AppButton.secondary("Notificar al cliente");
        notificarButton.setOnAction(e -> context.appContext().navigationService().navigateTo(com.marcosmoreira.appdemo.app.navigation.ModuleId.NOTIFICACIONES));
        AppButton cajaButton = AppButton.secondary("Ir a caja");
        cajaButton.setOnAction(e -> context.appContext().navigationService().navigateTo(com.marcosmoreira.appdemo.app.navigation.ModuleId.CAJA));
        box.getChildren().addAll(confirmarButton, notificarButton, cajaButton);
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
            for (EntregaRowModel row : rows) {
                if (row.caso().equals(selectedItemId)) { tableView.getSelectionModel().select(row); return; }
            }
        }
        tableView.getSelectionModel().selectFirst();
    }

    private void clearFilters() {
        filters.clear(); searchField.clear();
        estadoCombo.setValue("Todos"); tecnicoCombo.setValue("Todos");
        sucursalCombo.setValue("Todas"); fechaPicker.setValue(null);
        soloListosCheck.setSelected(false);
        refreshResults(0);
    }
}
