package com.marcosmoreira.appdemo.modules.repuestos;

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
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class RepuestosWorkspaceView implements WorkspaceView {

    private static final int PAGE_SIZE = 5;

    private final ModuleContext context;
    private final RepuestosFacade facade;
    private final RepuestosFilters filters = new RepuestosFilters();

    private final ObservableList<RepuestosRowModel> rows = FXCollections.observableArrayList();
    private final TableView<RepuestosRowModel> tableView = new TableView<>(rows);
    private final VBox summaryContent = new VBox(12);
    private final Label countLabel = new Label();
    private final AppPaginationBar paginationBar = new AppPaginationBar();

    private AppSearchField searchField;
    private AppComboBox<String> estadoCombo;
    private AppComboBox<String> categoriaCombo;
    private AppComboBox<String> casoCombo;
    private AppComboBox<String> sucursalCombo;
    private AppDatePicker fechaPicker;
    private AppCheckBox soloFaltantesCheck;

    public RepuestosWorkspaceView(ModuleContext context, RepuestosFacade facade) {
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

        searchField = new AppSearchField("Repuesto, caso, equipo, categoria o compatibilidad");
        searchField.setPrefWidth(260);
        searchField.textProperty().addListener((obs, oldValue, newValue) -> {
            filters.setSearchText(newValue);
            refreshResults(0);
        });

        estadoCombo = comboWithItems(facade.estados(), value -> {
            filters.setEstado(value);
            refreshResults(0);
        });
        categoriaCombo = comboWithItems(facade.categorias(), value -> {
            filters.setCategoria(value);
            refreshResults(0);
        });
        casoCombo = comboWithItems(facade.casosRelacionados(), value -> {
            filters.setCasoRelacionado(value);
            refreshResults(0);
        });
        sucursalCombo = comboWithItems(facade.sucursales(), value -> {
            filters.setSucursal(value);
            refreshResults(0);
        });

        fechaPicker = new AppDatePicker();
        fechaPicker.valueProperty().addListener((obs, oldValue, newValue) -> {
            filters.setFecha(newValue);
            refreshResults(0);
        });

        soloFaltantesCheck = new AppCheckBox("Solo faltantes o bloqueantes");
        soloFaltantesCheck.selectedProperty().addListener((obs, oldValue, newValue) -> {
            filters.setSoloFaltantesOBloqueantes(newValue);
            refreshResults(0);
        });

        AppButton clearButton = AppButton.secondary("Limpiar filtros");
        clearButton.setOnAction(event -> clearFilters());

        filtersPane.getChildren().addAll(
                labelledFilter("Buscar", searchField),
                labelledFilter("Estado", estadoCombo),
                labelledFilter("Categoria", categoriaCombo),
                labelledFilter("Caso", casoCombo),
                labelledFilter("Sucursal", sucursalCombo),
                labelledFilter("Fecha", fechaPicker),
                soloFaltantesCheck,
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

        PageResult<RepuestosRowModel> result = facade.getRepuestos(filters, PageRequest.of(pageIndex, PAGE_SIZE));
        rows.setAll(result.getItems());
        paginationBar.setPageResult(result);

        paginationBar.setOnPrev(() -> refreshResults(Math.max(0, context.state().getPageIndex() - 1)));
        paginationBar.setOnNext(() -> refreshResults(context.state().getPageIndex() + 1));

        countLabel.setText(result.getTotalItems() + " piezas visibles");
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
        tableView.setPlaceholder(new Label("No hay repuestos para los filtros actuales."));

        TableColumn<RepuestosRowModel, String> repuestoColumn = TableViewFactory.createColumn(
                "Repuesto", 180, 200, cell -> new ReadOnlyStringWrapper(cell.getValue().repuesto()));
        TableColumn<RepuestosRowModel, String> categoriaColumn = TableViewFactory.createColumn(
                "Categoria", 120, 130, cell -> new ReadOnlyStringWrapper(cell.getValue().categoria()));
        TableColumn<RepuestosRowModel, String> casoColumn = TableViewFactory.createColumn(
                "Caso", 90, 100, cell -> new ReadOnlyStringWrapper(cell.getValue().casoRelacionado()));
        TableColumn<RepuestosRowModel, String> estadoColumn = TableViewFactory.createColumn(
                "Estado", 130, 140, cell -> new ReadOnlyStringWrapper(cell.getValue().estado()));
        TableColumn<RepuestosRowModel, String> cantidadColumn = TableViewFactory.createColumn(
                "Cantidad", 80, 90, cell -> new ReadOnlyStringWrapper(cell.getValue().cantidad()));
        TableColumn<RepuestosRowModel, String> sucursalColumn = TableViewFactory.createColumn(
                "Sucursal", 130, 140, cell -> new ReadOnlyStringWrapper(cell.getValue().sucursal()));
        TableColumn<RepuestosRowModel, String> compatColumn = TableViewFactory.createColumn(
                "Compatibilidad", 140, 150, cell -> new ReadOnlyStringWrapper(cell.getValue().compatibilidad()));
        TableColumn<RepuestosRowModel, String> fechaColumn = TableViewFactory.createColumn(
                "Fecha", 110, 120, cell -> new ReadOnlyStringWrapper(cell.getValue().fechaMovimiento()));

        tableView.getColumns().addAll(repuestoColumn, categoriaColumn, casoColumn, estadoColumn,
                cantidadColumn, sucursalColumn, compatColumn, fechaColumn);

        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
            context.state().setSelectedItemId(newValue != null ? newValue.repuesto() : null);
            rebuildSummary(newValue);
        });
    }

    private Node buildLeftHeader() {
        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("Bandeja de repuestos activos");
        title.getStyleClass().add("section-card-title");
        countLabel.getStyleClass().add("section-card-text");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        AppButton openButton = AppButton.secondary("Abrir ficha de repuesto");
        openButton.setOnAction(event -> context.appContext().statusBarService().showMessage(
                "Ficha de repuesto",
                "Selecciona una pieza para abrir su detalle"
        ));

        header.getChildren().addAll(title, countLabel, spacer, openButton);
        return header;
    }

    private void rebuildSummary(RepuestosRowModel row) {
        summaryContent.getChildren().clear();
        summaryContent.getStyleClass().add("app-recepcion-summary-panel");

        if (row == null) {
            Label empty = new Label("Seleccione un repuesto para consultar disponibilidad, reservas, caso relacionado y acciones.");
            empty.setWrapText(true);
            empty.getStyleClass().add("section-card-text");
            summaryContent.getChildren().add(empty);
            return;
        }

        summaryContent.getChildren().addAll(
                summaryBlockResumen(row),
                summaryBlockAcciones(row)
        );
    }

    private Node summaryBlockResumen(RepuestosRowModel row) {
        VBox box = summarySection("Resumen del repuesto");
        box.getChildren().addAll(
                summaryLabel("Repuesto", row.repuesto()),
                summaryLabel("Categoria", row.categoria()),
                summaryLabel("Estado", row.estado()),
                summaryLabel("Cantidad", row.cantidad()),
                summaryLabel("Caso relacionado", row.casoRelacionado()),
                summaryLabel("Sucursal", row.sucursal()),
                summaryLabel("Compatibilidad", row.compatibilidad())
        );
        return box;
    }

    private Node summaryBlockAcciones(RepuestosRowModel row) {
        VBox box = summarySection("Acciones rapidas");
        AppButton reservarButton = AppButton.primary("Reservar para caso");
        reservarButton.setOnAction(event -> context.appContext().statusBarService().showMessage(
                "Reserva registrada",
                row.repuesto() + " reservado para " + row.casoRelacionado()
        ));

        AppButton solicitarButton = AppButton.secondary("Solicitar repuesto");
        solicitarButton.setOnAction(event -> context.appContext().statusBarService().showMessage(
                "Solicitud emitida",
                "Se solicitaria " + row.repuesto()
        ));

        AppButton liberarButton = AppButton.secondary("Liberar reserva");
        liberarButton.setOnAction(event -> context.appContext().statusBarService().showMessage(
                "Reserva liberada",
                row.repuesto() + " liberado"
        ));

        AppButton comprasButton = AppButton.secondary("Ir a compras");
        comprasButton.setOnAction(event -> context.appContext().navigationService().navigateTo(
                com.marcosmoreira.appdemo.app.navigation.ModuleId.COMPRAS
        ));

        box.getChildren().addAll(reservarButton, solicitarButton, liberarButton, comprasButton);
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
            StatusBadgeModel badgeModel = switch (value) {
                case "Disponible" -> StatusBadgeModel.success(value);
                case "Reservado" -> StatusBadgeModel.info(value);
                case "Usado" -> StatusBadgeModel.neutral(value);
                case "Pendiente", "Solicitado" -> StatusBadgeModel.warning(value);
                case "Sin stock" -> StatusBadgeModel.danger(value);
                default -> StatusBadgeModel.neutral(value);
            };
            valueNode = new AppStatusBadge(badgeModel);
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

    private void selectRememberedOrFirst() {
        String selectedItemId = context.state().getSelectedItemId();
        if (selectedItemId != null) {
            for (RepuestosRowModel row : rows) {
                if (row.repuesto().equals(selectedItemId)) {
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
        categoriaCombo.setValue("Todas");
        casoCombo.setValue("Todos");
        sucursalCombo.setValue("Todas");
        fechaPicker.setValue(null);
        soloFaltantesCheck.setSelected(false);
        refreshResults(0);
    }
}
