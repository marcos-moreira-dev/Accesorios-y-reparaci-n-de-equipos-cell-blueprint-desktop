package com.marcosmoreira.appdemo.modules.recepcion;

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
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.SplitPane;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class RecepcionTecnicaWorkspaceView implements WorkspaceView {

    private static final int PAGE_SIZE = 5;

    private final ModuleContext context;
    private final RecepcionTecnicaFacade facade;
    private final RecepcionTecnicaFilters filters = new RecepcionTecnicaFilters();

    private final ObservableList<RecepcionTecnicaRowModel> rows = FXCollections.observableArrayList();
    private final TableView<RecepcionTecnicaRowModel> tableView = new TableView<>(rows);
    private final VBox summaryContent = new VBox(12);
    private final Label countLabel = new Label();
    private final AppPaginationBar paginationBar = new AppPaginationBar();

    private AppSearchField searchField;
    private AppComboBox<String> estadoCombo;
    private AppComboBox<String> prioridadCombo;
    private AppComboBox<String> recibidoPorCombo;
    private AppComboBox<String> sucursalCombo;
    private AppDatePicker fechaPicker;
    private AppCheckBox soloPendientesCheck;

    public RecepcionTecnicaWorkspaceView(ModuleContext context, RecepcionTecnicaFacade facade) {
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
        BorderPane.setMargin(paginationBar, new javafx.geometry.Insets(12, 0, 0, 0));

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

        searchField = new AppSearchField("Caso, cliente, equipo, IMEI o serial");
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
        recibidoPorCombo = comboWithItems(facade.recibidoPorOptions(), value -> {
            filters.setRecibidoPor(value);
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

        soloPendientesCheck = new AppCheckBox("Solo pendientes de revision");
        soloPendientesCheck.setSelected(filters.isSoloPendientesRevision());
        soloPendientesCheck.selectedProperty().addListener((obs, oldValue, newValue) -> {
            filters.setSoloPendientesRevision(newValue);
            syncFiltersToState();
            refreshResults(0);
        });

        AppButton clearButton = AppButton.secondary("Limpiar filtros");
        clearButton.setOnAction(event -> clearFilters());

        filtersPane.getChildren().addAll(
                labelledFilter("Buscar", searchField),
                labelledFilter("Estado", estadoCombo),
                labelledFilter("Prioridad", prioridadCombo),
                labelledFilter("Recibido por", recibidoPorCombo),
                labelledFilter("Sucursal", sucursalCombo),
                labelledFilter("Fecha", fechaPicker),
                soloPendientesCheck,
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

    public void openNuevoIngresoDialog() {
        javafx.stage.Stage owner = (javafx.stage.Stage) tableView.getScene().getWindow();
        RecepcionTecnicaFormDialog dialog = new RecepcionTecnicaFormDialog(owner, facade);
        CasoTecnico caso = dialog.getResult();
        if (caso != null) {
            facade.guardarIngreso(caso);
            context.appContext().statusBarService().showMessage(
                    "Ingreso tecnico guardado",
                    caso.casoId() + " | " + caso.cliente() + " | " + caso.equipo()
            );
            refreshResults(0);
        }
    }

    public void refreshResults(int pageIndex) {
        context.state().setPageIndex(pageIndex);

        PageResult<RecepcionTecnicaRowModel> result = facade.getIngresos(filters, PageRequest.of(pageIndex, PAGE_SIZE));
        rows.setAll(result.getItems());
        paginationBar.setPageResult(result);

        paginationBar.setOnPrev(() -> refreshResults(Math.max(0, context.state().getPageIndex() - 1)));
        paginationBar.setOnNext(() -> refreshResults(context.state().getPageIndex() + 1));

        countLabel.setText(result.getTotalItems() + " ingresos visibles");
        if (!rows.isEmpty()) {
            selectRememberedOrFirst();
        } else {
            rebuildSummary(null);
        }
    }

    public void pasarADiagnostico() {
        RecepcionTecnicaRowModel selected = tableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            context.appContext().statusBarService().showMessage("Sin seleccion", "Seleccione un caso para pasarlo a diagnostico");
            return;
        }
        context.appContext().statusBarService().showMessage(
                "Caso listo para diagnostico",
                selected.caso() + " pasaria a la siguiente etapa"
        );
    }

    @SuppressWarnings("unchecked")
    private void configureTable() {
        tableView.getStyleClass().add("app-recepcion-table");
        tableView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        tableView.setPlaceholder(new Label("No hay ingresos tecnicos para los filtros actuales."));

        TableColumn<RecepcionTecnicaRowModel, String> casoColumn = TableViewFactory.createColumn(
                "Caso", 90, 100, cell -> new ReadOnlyStringWrapper(cell.getValue().caso()));
        TableColumn<RecepcionTecnicaRowModel, String> clienteColumn = TableViewFactory.createColumn(
                "Cliente", 160, 180, cell -> new ReadOnlyStringWrapper(cell.getValue().cliente()));
        TableColumn<RecepcionTecnicaRowModel, String> equipoColumn = TableViewFactory.createColumn(
                "Equipo", 150, 170, cell -> new ReadOnlyStringWrapper(cell.getValue().equipo()));
        TableColumn<RecepcionTecnicaRowModel, String> identificacionColumn = TableViewFactory.createColumn(
                "IMEI / Serial", 150, 170, cell -> new ReadOnlyStringWrapper(cell.getValue().identificacion()));
        TableColumn<RecepcionTecnicaRowModel, String> estadoColumn = TableViewFactory.createColumn(
                "Estado", 150, 170, cell -> new ReadOnlyStringWrapper(cell.getValue().estado()));
        TableColumn<RecepcionTecnicaRowModel, String> prioridadColumn = TableViewFactory.createColumn(
                "Prioridad", 90, 100, cell -> new ReadOnlyStringWrapper(cell.getValue().prioridad()));
        TableColumn<RecepcionTecnicaRowModel, String> fechaColumn = TableViewFactory.createColumn(
                "Fecha ingreso", 120, 130, cell -> new ReadOnlyStringWrapper(cell.getValue().fechaIngreso()));
        TableColumn<RecepcionTecnicaRowModel, String> recibidoColumn = TableViewFactory.createColumn(
                "Recibido por", 140, 150, cell -> new ReadOnlyStringWrapper(cell.getValue().recibidoPor()));

        tableView.getColumns().addAll(casoColumn, clienteColumn, equipoColumn, identificacionColumn,
                estadoColumn, prioridadColumn, fechaColumn, recibidoColumn);

        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
            context.state().setSelectedItemId(newValue != null ? newValue.caso() : null);
            rebuildSummary(newValue != null ? facade.findByCasoId(newValue.caso()) : null);
        });
    }

    private void restoreFiltersFromState() {
        filters.setSearchText(context.state().getFilters().get("searchText"));
        filters.setEstado(context.state().getFilters().getOrDefault("estado", "Todos"));
        filters.setPrioridad(context.state().getFilters().getOrDefault("prioridad", "Todas"));
        filters.setRecibidoPor(context.state().getFilters().getOrDefault("recibidoPor", "Todos"));
        filters.setSucursal(context.state().getFilters().getOrDefault("sucursal", "Todas"));
        filters.setSoloPendientesRevision(Boolean.parseBoolean(context.state().getFilters().getOrDefault("soloPendientesRevision", "false")));

        String fecha = context.state().getFilters().get("fecha");
        filters.setFecha(fecha != null && !fecha.isBlank() ? java.time.LocalDate.parse(fecha) : null);
    }

    private void syncFiltersToState() {
        context.state().getFilters().put("searchText", filters.getSearchText() == null ? "" : filters.getSearchText());
        context.state().getFilters().put("estado", filters.getEstado());
        context.state().getFilters().put("prioridad", filters.getPrioridad());
        context.state().getFilters().put("recibidoPor", filters.getRecibidoPor());
        context.state().getFilters().put("sucursal", filters.getSucursal());
        context.state().getFilters().put("soloPendientesRevision", Boolean.toString(filters.isSoloPendientesRevision()));
        context.state().getFilters().put("fecha", filters.getFecha() != null ? filters.getFecha().toString() : "");
    }

    private void selectRememberedOrFirst() {
        String selectedItemId = context.state().getSelectedItemId();
        if (selectedItemId != null) {
            for (RecepcionTecnicaRowModel row : rows) {
                if (row.caso().equals(selectedItemId)) {
                    tableView.getSelectionModel().select(row);
                    return;
                }
            }
        }
        tableView.getSelectionModel().selectFirst();
    }

    private Node buildLeftHeader() {
        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("Bandeja de ingresos");
        title.getStyleClass().add("section-card-title");
        countLabel.getStyleClass().add("section-card-text");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        AppButton openFormButton = AppButton.secondary("Abrir formulario");
        openFormButton.setOnAction(event -> openNuevoIngresoDialog());

        header.getChildren().addAll(title, countLabel, spacer, openFormButton);
        return header;
    }

    private void rebuildSummary(CasoTecnico caso) {
        summaryContent.getChildren().clear();
        summaryContent.getStyleClass().add("app-recepcion-summary-panel");

        if (caso == null) {
            Label empty = new Label("Seleccione un caso para consultar el resumen lateral, checklist, observaciones y siguiente paso.");
            empty.setWrapText(true);
            empty.getStyleClass().add("section-card-text");
            summaryContent.getChildren().add(empty);
            return;
        }

        summaryContent.getChildren().addAll(
                summaryBlockResumen(caso),
                summaryBlockChecklist(caso),
                summaryBlockAccesorios(caso),
                summaryBlockProximoPaso(caso),
                summaryBlockAcciones(caso)
        );
    }

    private Node summaryBlockResumen(CasoTecnico caso) {
        VBox box = summarySection("Resumen del caso");
        box.getChildren().addAll(
                summaryLabel("Caso", caso.casoId()),
                summaryLabel("Cliente", caso.cliente()),
                summaryLabel("Equipo", caso.equipo()),
                summaryLabel("Estado", caso.estado()),
                summaryLabel("Prioridad", caso.prioridad()),
                summaryLabel("Recibido por", caso.recibidoPor())
        );
        return box;
    }

    private Node summaryBlockChecklist(CasoTecnico caso) {
        VBox box = summarySection("Estado inicial del equipo");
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

    private Node summaryBlockAccesorios(CasoTecnico caso) {
        VBox box = summarySection("Accesorios recibidos");
        Label text = new Label(caso.accesoriosRecibidos());
        text.setWrapText(true);
        text.getStyleClass().add("section-card-text");
        box.getChildren().add(text);
        return box;
    }

    private Node summaryBlockProximoPaso(CasoTecnico caso) {
        VBox box = summarySection("Proximo paso");
        box.getChildren().addAll(
                summaryLabel("Siguiente etapa", caso.siguienteEtapa()),
                summaryLabel("Tecnico sugerido", caso.tecnicoSugerido()),
                summaryLabel("Fecha promesa", DateTimeFormatters.formatLocalDate(caso.fechaPromesa())),
                summaryLabel("Observacion operativa", caso.fallaReportada())
        );
        return box;
    }

    private Node summaryBlockAcciones(CasoTecnico caso) {
        VBox box = summarySection("Acciones rapidas");
        AppButton openButton = AppButton.secondary("Abrir ficha");
        openButton.setOnAction(event -> context.appContext().statusBarService().showMessage("Ficha simulada", caso.casoId() + " | detalle completo pendiente"));

        AppButton editButton = AppButton.secondary("Editar ingreso");
        editButton.setOnAction(event -> context.appContext().statusBarService().showMessage("Edicion pendiente", caso.casoId() + " listo para futura edicion"));

        AppButton checklistButton = AppButton.secondary("Registrar checklist");
        checklistButton.setOnAction(event -> context.appContext().statusBarService().showMessage("Checklist operativo", "Accion simulada para " + caso.casoId()));

        AppButton diagnosticoButton = AppButton.primary("Pasar a diagnostico");
        diagnosticoButton.setOnAction(event -> pasarADiagnostico());

        AppButton cancelButton = AppButton.secondary("Cancelar caso");
        cancelButton.setOnAction(event -> context.appContext().statusBarService().showMessage("Cancelacion pendiente", caso.casoId() + " no se cancela aun en esta version"));

        box.getChildren().addAll(openButton, editButton, checklistButton, diagnosticoButton, cancelButton);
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

    private void clearFilters() {
        filters.clear();
        searchField.clear();
        estadoCombo.setValue("Todos");
        prioridadCombo.setValue("Todas");
        recibidoPorCombo.setValue("Todos");
        sucursalCombo.setValue("Todas");
        fechaPicker.setValue(null);
        soloPendientesCheck.setSelected(false);
        syncFiltersToState();
        refreshResults(0);
    }
}
