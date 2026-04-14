package com.marcosmoreira.appdemo.modules.notificaciones;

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

public class NotificacionesWorkspaceView implements WorkspaceView {

    private static final int PAGE_SIZE = 5;

    private final ModuleContext context;
    private final NotificacionesFacade facade;
    private final NotificacionesFilters filters = new NotificacionesFilters();

    private final ObservableList<NotificacionesRowModel> rows = FXCollections.observableArrayList();
    private final TableView<NotificacionesRowModel> tableView = new TableView<>(rows);
    private final VBox summaryContent = new VBox(12);
    private final Label countLabel = new Label();
    private final AppPaginationBar paginationBar = new AppPaginationBar();

    private AppSearchField searchField;
    private AppComboBox<String> estadoCombo;
    private AppComboBox<String> canalCombo;
    private AppComboBox<String> casoCombo;
    private AppDatePicker fechaPicker;
    private AppCheckBox soloPendientesCheck;

    public NotificacionesWorkspaceView(ModuleContext context, NotificacionesFacade facade) {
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

        searchField = new AppSearchField("Caso, cliente u observacion");
        searchField.setPrefWidth(260);
        searchField.textProperty().addListener((obs, o, n) -> { filters.setSearchText(n); refreshResults(0); });

        estadoCombo = comboWithItems(facade.estados(), v -> { filters.setEstado(v); refreshResults(0); });
        canalCombo = comboWithItems(facade.canales(), v -> { filters.setCanal(v); refreshResults(0); });
        casoCombo = comboWithItems(facade.casos(), v -> { filters.setCaso(v); refreshResults(0); });

        fechaPicker = new AppDatePicker();
        fechaPicker.valueProperty().addListener((obs, o, n) -> { filters.setFecha(n); refreshResults(0); });

        soloPendientesCheck = new AppCheckBox("Solo pendientes o sin respuesta");
        soloPendientesCheck.selectedProperty().addListener((obs, o, n) -> { filters.setSoloPendientes(n); refreshResults(0); });

        AppButton clearButton = AppButton.secondary("Limpiar filtros");
        clearButton.setOnAction(e -> clearFilters());

        filtersPane.getChildren().addAll(
                labelledFilter("Buscar", searchField), labelledFilter("Estado", estadoCombo),
                labelledFilter("Canal", canalCombo), labelledFilter("Caso", casoCombo),
                labelledFilter("Fecha", fechaPicker), soloPendientesCheck, clearButton
        );
        return filtersPane;
    }

    @Override public Node buildFooter() { return null; }

    @Override
    public void onActivate() { refreshResults(context.state().getPageIndex()); }

    public void refreshResults(int pageIndex) {
        context.state().setPageIndex(pageIndex);
        PageResult<NotificacionesRowModel> result = facade.getNotificaciones(filters, PageRequest.of(pageIndex, PAGE_SIZE));
        rows.setAll(result.getItems());
        paginationBar.setPageResult(result);
        paginationBar.setOnPrev(() -> refreshResults(Math.max(0, context.state().getPageIndex() - 1)));
        paginationBar.setOnNext(() -> refreshResults(context.state().getPageIndex() + 1));
        countLabel.setText(result.getTotalItems() + " notificaciones visibles");
        if (!rows.isEmpty()) selectRememberedOrFirst(); else rebuildSummary(null);
    }

    @SuppressWarnings("unchecked")
    private void configureTable() {
        tableView.getStyleClass().add("app-recepcion-table");
        tableView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        tableView.setPlaceholder(new Label("No hay notificaciones para los filtros actuales."));

        tableView.getColumns().addAll(
                TableViewFactory.<NotificacionesRowModel, String>createColumn("Caso", 90, 100, c -> new ReadOnlyStringWrapper(c.getValue().caso())),
                TableViewFactory.<NotificacionesRowModel, String>createColumn("Cliente", 160, 180, c -> new ReadOnlyStringWrapper(c.getValue().cliente())),
                TableViewFactory.<NotificacionesRowModel, String>createColumn("Canal", 100, 110, c -> new ReadOnlyStringWrapper(c.getValue().canal())),
                TableViewFactory.<NotificacionesRowModel, String>createColumn("Estado", 130, 140, c -> new ReadOnlyStringWrapper(c.getValue().estado())),
                TableViewFactory.<NotificacionesRowModel, String>createColumn("Fecha envio", 120, 130, c -> new ReadOnlyStringWrapper(c.getValue().fechaEnvio())),
                TableViewFactory.<NotificacionesRowModel, String>createColumn("Respuesta", 100, 110, c -> new ReadOnlyStringWrapper(c.getValue().respuesta())),
                TableViewFactory.<NotificacionesRowModel, String>createColumn("Intento", 80, 90, c -> new ReadOnlyStringWrapper(c.getValue().intento())),
                TableViewFactory.<NotificacionesRowModel, String>createColumn("Observacion", 200, 220, c -> new ReadOnlyStringWrapper(c.getValue().observacion()))
        );

        tableView.getSelectionModel().selectedItemProperty().addListener((obs, o, n) -> {
            context.state().setSelectedItemId(n != null ? n.caso() : null);
            rebuildSummary(n != null ? facade.findByCasoId(n.caso()) : null);
        });
    }

    private Node buildLeftHeader() {
        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);
        Label title = new Label("Bandeja de notificaciones");
        title.getStyleClass().add("section-card-title");
        countLabel.getStyleClass().add("section-card-text");
        Region spacer = new Region(); HBox.setHgrow(spacer, Priority.ALWAYS);
        AppButton openButton = AppButton.secondary("Abrir ficha de notificacion");
        openButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Ficha de notificacion", "Selecciona una notificacion para abrir su detalle"));
        header.getChildren().addAll(title, countLabel, spacer, openButton);
        return header;
    }

    private void rebuildSummary(CasoTecnico caso) {
        summaryContent.getChildren().clear();
        summaryContent.getStyleClass().add("app-recepcion-summary-panel");
        if (caso == null) {
            Label empty = new Label("Seleccione un caso para consultar canal, intento, estado de envio y respuesta.");
            empty.setWrapText(true); empty.getStyleClass().add("section-card-text");
            summaryContent.getChildren().add(empty); return;
        }
        summaryContent.getChildren().addAll(summaryBlockResumen(caso), summaryBlockAcciones(caso));
    }

    private Node summaryBlockResumen(CasoTecnico caso) {
        VBox box = summarySection("Resumen de notificaciones");
        box.getChildren().addAll(
                summaryLabel("Caso", caso.casoId()), summaryLabel("Cliente", caso.cliente()),
                summaryLabel("Equipo", caso.equipo()), summaryLabel("Estado", caso.estado()),
                summaryLabel("Falla reportada", caso.fallaReportada()),
                summaryLabel("Fecha promesa", DateTimeFormatters.formatLocalDate(caso.fechaPromesa()))
        );
        return box;
    }

    private Node summaryBlockAcciones(CasoTecnico caso) {
        VBox box = summarySection("Acciones rapidas");
        AppButton enviarButton = AppButton.primary("Enviar notificacion");
        enviarButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Notificacion enviada", "Aviso simulado para " + caso.casoId()));
        AppButton reintentarButton = AppButton.secondary("Reintentar envio");
        reintentarButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Reintento registrado", caso.casoId()));
        AppButton historialButton = AppButton.secondary("Ver historial");
        historialButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Historial", "Historial de notificaciones para " + caso.casoId()));
        box.getChildren().addAll(enviarButton, reintentarButton, historialButton);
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
            for (NotificacionesRowModel row : rows) {
                if (row.caso().equals(selectedItemId)) { tableView.getSelectionModel().select(row); return; }
            }
        }
        tableView.getSelectionModel().selectFirst();
    }

    private void clearFilters() {
        filters.clear(); searchField.clear();
        estadoCombo.setValue("Todos"); canalCombo.setValue("Todos");
        casoCombo.setValue("Todos"); fechaPicker.setValue(null);
        soloPendientesCheck.setSelected(false);
        refreshResults(0);
    }
}
