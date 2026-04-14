package com.marcosmoreira.appdemo.modules.reparaciones;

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

public class ReparacionesWorkspaceView implements WorkspaceView {

    private static final int PAGE_SIZE = 5;

    private final ModuleContext context;
    private final ReparacionesFacade facade;
    private final ReparacionesFilters filters = new ReparacionesFilters();

    private final ObservableList<ReparacionesRowModel> rows = FXCollections.observableArrayList();
    private final TableView<ReparacionesRowModel> tableView = new TableView<>(rows);
    private final VBox summaryContent = new VBox(12);
    private final Label countLabel = new Label();
    private final AppPaginationBar paginationBar = new AppPaginationBar();

    private AppSearchField searchField;
    private AppComboBox<String> estadoCombo;
    private AppComboBox<String> prioridadCombo;
    private AppComboBox<String> tecnicoCombo;
    private AppComboBox<String> sucursalCombo;
    private AppDatePicker fechaPicker;
    private AppCheckBox soloBloqueadosCheck;

    public ReparacionesWorkspaceView(ModuleContext context, ReparacionesFacade facade) {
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

        restoreFiltersFromState();

        searchField = new AppSearchField("Caso, cliente, equipo, tecnico o intervencion");
        searchField.setPrefWidth(260);
        searchField.setText(filters.getSearchText());
        searchField.textProperty().addListener((obs, oldValue, newValue) -> {
            filters.setSearchText(newValue);
            syncFiltersToState();
            refreshResults(0);
        });

        estadoCombo = comboWithItems(facade.estados(), value -> {
            filters.setEstado(value);
            syncFiltersToState();
            refreshResults(0);
        });
        prioridadCombo = comboWithItems(facade.prioridades(), value -> {
            filters.setPrioridad(value);
            syncFiltersToState();
            refreshResults(0);
        });
        tecnicoCombo = comboWithItems(facade.tecnicos(), value -> {
            filters.setTecnico(value);
            syncFiltersToState();
            refreshResults(0);
        });
        sucursalCombo = comboWithItems(facade.sucursales(), value -> {
            filters.setSucursal(value);
            syncFiltersToState();
            refreshResults(0);
        });

        fechaPicker = new AppDatePicker();
        fechaPicker.setValue(filters.getFecha());
        fechaPicker.valueProperty().addListener((obs, oldValue, newValue) -> {
            filters.setFecha(newValue);
            syncFiltersToState();
            refreshResults(0);
        });

        soloBloqueadosCheck = new AppCheckBox("Solo bloqueados o con retraso");
        soloBloqueadosCheck.setSelected(filters.isSoloBloqueadosOConRetraso());
        soloBloqueadosCheck.selectedProperty().addListener((obs, oldValue, newValue) -> {
            filters.setSoloBloqueadosOConRetraso(newValue);
            syncFiltersToState();
            refreshResults(0);
        });

        AppButton clearButton = AppButton.secondary("Limpiar filtros");
        clearButton.setOnAction(event -> clearFilters());

        filtersPane.getChildren().addAll(
                labelledFilter("Buscar", searchField),
                labelledFilter("Estado", estadoCombo),
                labelledFilter("Prioridad", prioridadCombo),
                labelledFilter("Tecnico", tecnicoCombo),
                labelledFilter("Sucursal", sucursalCombo),
                labelledFilter("Fecha", fechaPicker),
                soloBloqueadosCheck,
                clearButton
        );

        return filtersPane;
    }

    @Override
    public Node buildFooter() {
        return null;
    }

    @Override
    public void onActivate() {
        refreshResults(context.state().getPageIndex());
    }

    public void refreshResults(int pageIndex) {
        context.state().setPageIndex(pageIndex);

        PageResult<ReparacionesRowModel> result = facade.getReparaciones(filters, PageRequest.of(pageIndex, PAGE_SIZE));
        rows.setAll(result.getItems());
        paginationBar.setPageResult(result);

        paginationBar.setOnPrev(() -> refreshResults(Math.max(0, context.state().getPageIndex() - 1)));
        paginationBar.setOnNext(() -> refreshResults(context.state().getPageIndex() + 1));

        countLabel.setText(result.getTotalItems() + " trabajos visibles");
        if (!rows.isEmpty()) {
            selectRememberedOrFirst();
        } else {
            rebuildSummary(null);
        }
    }

    @SuppressWarnings("unchecked")
    private void configureTable() {
        tableView.getStyleClass().add("app-recepcion-table");
        tableView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        tableView.setPlaceholder(new Label("No hay trabajos de reparacion para los filtros actuales."));

        TableColumn<ReparacionesRowModel, String> casoColumn = TableViewFactory.createColumn(
                "Caso", 90, 100, cell -> new ReadOnlyStringWrapper(cell.getValue().caso()));
        TableColumn<ReparacionesRowModel, String> clienteColumn = TableViewFactory.createColumn(
                "Cliente", 160, 180, cell -> new ReadOnlyStringWrapper(cell.getValue().cliente()));
        TableColumn<ReparacionesRowModel, String> equipoColumn = TableViewFactory.createColumn(
                "Equipo", 150, 170, cell -> new ReadOnlyStringWrapper(cell.getValue().equipo()));
        TableColumn<ReparacionesRowModel, String> intervencionColumn = TableViewFactory.createColumn(
                "Intervencion", 200, 220, cell -> new ReadOnlyStringWrapper(cell.getValue().intervencion()));
        TableColumn<ReparacionesRowModel, String> estadoColumn = TableViewFactory.createColumn(
                "Estado", 150, 170, cell -> new ReadOnlyStringWrapper(cell.getValue().estado()));
        TableColumn<ReparacionesRowModel, String> prioridadColumn = TableViewFactory.createColumn(
                "Prioridad", 90, 100, cell -> new ReadOnlyStringWrapper(cell.getValue().prioridad()));
        TableColumn<ReparacionesRowModel, String> tecnicoColumn = TableViewFactory.createColumn(
                "Tecnico", 140, 150, cell -> new ReadOnlyStringWrapper(cell.getValue().tecnico()));
        TableColumn<ReparacionesRowModel, String> fechaColumn = TableViewFactory.createColumn(
                "Fecha ingreso", 120, 130, cell -> new ReadOnlyStringWrapper(cell.getValue().fechaIngreso()));

        tableView.getColumns().addAll(casoColumn, clienteColumn, equipoColumn, intervencionColumn,
                estadoColumn, prioridadColumn, tecnicoColumn, fechaColumn);

        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
            context.state().setSelectedItemId(newValue != null ? newValue.caso() : null);
            rebuildSummary(newValue != null ? facade.findByCasoId(newValue.caso()) : null);
        });
    }

    private Node buildLeftHeader() {
        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("Bandeja de reparaciones activas");
        title.getStyleClass().add("section-card-title");
        countLabel.getStyleClass().add("section-card-text");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        AppButton openButton = AppButton.secondary("Abrir ficha tecnica");
        openButton.setOnAction(event -> context.appContext().statusBarService().showMessage(
                "Ficha tecnica",
                "Selecciona un trabajo para abrir su detalle"
        ));

        header.getChildren().addAll(title, countLabel, spacer, openButton);
        return header;
    }

    private void rebuildSummary(CasoTecnico caso) {
        summaryContent.getChildren().clear();
        summaryContent.getStyleClass().add("app-recepcion-summary-panel");

        if (caso == null) {
            Label empty = new Label("Seleccione un caso para consultar intervencion, piezas, pruebas y cierre tecnico.");
            empty.setWrapText(true);
            empty.getStyleClass().add("section-card-text");
            summaryContent.getChildren().add(empty);
            return;
        }

        summaryContent.getChildren().addAll(
                summaryBlockResumen(caso),
                summaryBlockChecklist(caso),
                summaryBlockProximoPaso(caso),
                summaryBlockAcciones(caso)
        );
    }

    private Node summaryBlockResumen(CasoTecnico caso) {
        VBox box = summarySection("Resumen de la reparacion");
        box.getChildren().addAll(
                summaryLabel("Caso", caso.casoId()),
                summaryLabel("Cliente", caso.cliente()),
                summaryLabel("Equipo", caso.equipo()),
                summaryLabel("Estado", caso.estado()),
                summaryLabel("Prioridad", caso.prioridad()),
                summaryLabel("Tecnico", caso.tecnicoSugerido())
        );
        return box;
    }

    private Node summaryBlockChecklist(CasoTecnico caso) {
        VBox box = summarySection("Estado fisico del equipo");
        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(8);
        grid.add(summaryLabel("Enciende", caso.enciende()), 0, 0);
        grid.add(summaryLabel("Carga", caso.carga()), 1, 0);
        grid.add(summaryLabel("Pantalla rota", caso.pantallaRota() ? "Si" : "No"), 0, 1);
        grid.add(summaryLabel("Golpes visibles", caso.golpesVisibles() ? "Si" : "No"), 1, 1);
        grid.add(summaryLabel("Humedad visible", caso.humedadVisible() ? "Si" : "No"), 0, 2);
        grid.add(summaryLabel("Bloqueado", caso.bloqueado() ? "Si" : "No"), 1, 2);
        box.getChildren().add(grid);
        return box;
    }

    private Node summaryBlockProximoPaso(CasoTecnico caso) {
        VBox box = summarySection("Proximo paso");
        box.getChildren().addAll(
                summaryLabel("Siguiente etapa", caso.siguienteEtapa()),
                summaryLabel("Fecha promesa", DateTimeFormatters.formatLocalDate(caso.fechaPromesa())),
                summaryLabel("Falla reportada", caso.fallaReportada()),
                summaryLabel("Observacion", caso.observacionInicial())
        );
        return box;
    }

    private Node summaryBlockAcciones(CasoTecnico caso) {
        VBox box = summarySection("Acciones rapidas");
        AppButton registrarButton = AppButton.primary("Registrar intervencion");
        registrarButton.setOnAction(event -> context.appContext().statusBarService().showMessage(
                "Intervencion registrada",
                "Accion simulada para " + caso.casoId()
        ));

        AppButton pruebasButton = AppButton.secondary("Iniciar pruebas");
        pruebasButton.setOnAction(event -> context.appContext().statusBarService().showMessage(
                "Pruebas iniciadas",
                "Accion simulada para " + caso.casoId()
        ));

        AppButton listoButton = AppButton.secondary("Marcar listo para entrega");
        listoButton.setOnAction(event -> context.appContext().statusBarService().showMessage(
                "Listo para entrega",
                caso.casoId() + " pasaria a entrega"
        ));

        AppButton terceroButton = AppButton.secondary("Enviar a tercero");
        terceroButton.setOnAction(event -> context.appContext().navigationService().navigateTo(ModuleId.ENVIOS_A_TERCERO));

        box.getChildren().addAll(registrarButton, pruebasButton, listoButton, terceroButton);
        return box;
    }

    private VBox summarySection(String title) {
        VBox box = new VBox(8);
        box.getStyleClass().addAll("section-card", "app-summary-section");
        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("section-card-title");
        box.getChildren().add(titleLabel);
        return box;
    }

    private VBox summaryLabel(String label, String value) {
        VBox box = new VBox(2);
        Label labelNode = new Label(label);
        labelNode.getStyleClass().add("app-summary-field-label");
        Node valueNode;
        if ("Estado".equals(label)) {
            valueNode = new AppStatusBadge(StatusBadgeModel.info(value));
        } else if ("Prioridad".equals(label)) {
            String tone = switch (value) {
                case "Alta" -> "warning";
                case "Baja" -> "neutral";
                default -> "info";
            };
            valueNode = new AppStatusBadge(
                    switch (tone) {
                        case "warning" -> StatusBadgeModel.warning(value);
                        case "neutral" -> StatusBadgeModel.neutral(value);
                        default -> StatusBadgeModel.info(value);
                    }
            );
        } else {
            Label valueLabel = new Label(value);
            valueLabel.setWrapText(true);
            valueLabel.getStyleClass().add("app-summary-field-value");
            valueNode = valueLabel;
        }
        box.getChildren().addAll(labelNode, valueNode);
        return box;
    }

    private <T> AppComboBox<T> comboWithItems(java.util.List<T> items, java.util.function.Consumer<T> onChange) {
        AppComboBox<T> combo = new AppComboBox<>();
        combo.getItems().addAll(items);
        if (!items.isEmpty()) {
            combo.setValue(items.get(0));
        }
        combo.valueProperty().addListener((obs, oldValue, newValue) -> onChange.accept(newValue));
        return combo;
    }

    private VBox labelledFilter(String label, Node node) {
        VBox box = new VBox(4);
        Label caption = new Label(label);
        caption.getStyleClass().add("app-form-helper");
        box.getChildren().addAll(caption, node);
        return box;
    }

    private void restoreFiltersFromState() {
        filters.setSearchText(context.state().getFilters().get("searchText"));
        filters.setEstado(context.state().getFilters().getOrDefault("estado", "Todos"));
        filters.setPrioridad(context.state().getFilters().getOrDefault("prioridad", "Todas"));
        filters.setTecnico(context.state().getFilters().getOrDefault("tecnico", "Todos"));
        filters.setSucursal(context.state().getFilters().getOrDefault("sucursal", "Todas"));
        filters.setSoloBloqueadosOConRetraso(Boolean.parseBoolean(context.state().getFilters().getOrDefault("soloBloqueadosOConRetraso", "false")));

        String fecha = context.state().getFilters().get("fecha");
        filters.setFecha(fecha != null && !fecha.isBlank() ? java.time.LocalDate.parse(fecha) : null);
    }

    private void syncFiltersToState() {
        context.state().getFilters().put("searchText", filters.getSearchText() == null ? "" : filters.getSearchText());
        context.state().getFilters().put("estado", filters.getEstado());
        context.state().getFilters().put("prioridad", filters.getPrioridad());
        context.state().getFilters().put("tecnico", filters.getTecnico());
        context.state().getFilters().put("sucursal", filters.getSucursal());
        context.state().getFilters().put("soloBloqueadosOConRetraso", Boolean.toString(filters.isSoloBloqueadosOConRetraso()));
        context.state().getFilters().put("fecha", filters.getFecha() != null ? filters.getFecha().toString() : "");
    }

    private void selectRememberedOrFirst() {
        String selectedItemId = context.state().getSelectedItemId();
        if (selectedItemId != null) {
            for (ReparacionesRowModel row : rows) {
                if (row.caso().equals(selectedItemId)) {
                    tableView.getSelectionModel().select(row);
                    return;
                }
            }
        }
        tableView.getSelectionModel().selectFirst();
    }

    private void clearFilters() {
        filters.clear();
        searchField.clear();
        estadoCombo.setValue("Todos");
        prioridadCombo.setValue("Todas");
        tecnicoCombo.setValue("Todos");
        sucursalCombo.setValue("Todas");
        fechaPicker.setValue(null);
        soloBloqueadosCheck.setSelected(false);
        syncFiltersToState();
        refreshResults(0);
    }
}
