package com.marcosmoreira.appdemo.modules.inventario;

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

public class InventarioWorkspaceView implements WorkspaceView {

    private static final int PAGE_SIZE = 5;

    private final ModuleContext context;
    private final InventarioFacade facade;
    private final InventarioFilters filters = new InventarioFilters();

    private final ObservableList<InventarioRowModel> rows = FXCollections.observableArrayList();
    private final TableView<InventarioRowModel> tableView = new TableView<>(rows);
    private final VBox summaryContent = new VBox(12);
    private final Label countLabel = new Label();
    private final AppPaginationBar paginationBar = new AppPaginationBar();

    private AppSearchField searchField;
    private AppComboBox<String> tipoCombo;
    private AppComboBox<String> estadoCombo;
    private AppComboBox<String> ubicacionCombo;
    private AppDatePicker fechaPicker;
    private AppCheckBox soloBajoStockCheck;

    public InventarioWorkspaceView(ModuleContext context, InventarioFacade facade) {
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

        searchField = new AppSearchField("Item, tipo o ubicacion");
        searchField.setPrefWidth(260);
        searchField.textProperty().addListener((obs, o, n) -> { filters.setSearchText(n); refreshResults(0); });

        tipoCombo = comboWithItems(facade.tipos(), v -> { filters.setTipo(v); refreshResults(0); });
        estadoCombo = comboWithItems(facade.estados(), v -> { filters.setEstado(v); refreshResults(0); });
        ubicacionCombo = comboWithItems(facade.ubicaciones(), v -> { filters.setUbicacion(v); refreshResults(0); });
        fechaPicker = new AppDatePicker();
        fechaPicker.valueProperty().addListener((obs, o, n) -> { filters.setFecha(n); refreshResults(0); });

        soloBajoStockCheck = new AppCheckBox("Solo bajo stock o critico");
        soloBajoStockCheck.selectedProperty().addListener((obs, o, n) -> { filters.setSoloBajoStock(n); refreshResults(0); });

        AppButton clearButton = AppButton.secondary("Limpiar filtros");
        clearButton.setOnAction(e -> clearFilters());

        filtersPane.getChildren().addAll(
                labelledFilter("Buscar", searchField), labelledFilter("Tipo", tipoCombo),
                labelledFilter("Estado", estadoCombo), labelledFilter("Ubicacion", ubicacionCombo),
                labelledFilter("Fecha", fechaPicker), soloBajoStockCheck, clearButton
        );
        return filtersPane;
    }

    @Override public Node buildFooter() { return null; }

    @Override
    public void onActivate() { refreshResults(context.state().getPageIndex()); }

    public void refreshResults(int pageIndex) {
        context.state().setPageIndex(pageIndex);
        PageResult<InventarioRowModel> result = facade.getInventario(filters, PageRequest.of(pageIndex, PAGE_SIZE));
        rows.setAll(result.getItems());
        paginationBar.setPageResult(result);
        paginationBar.setOnPrev(() -> refreshResults(Math.max(0, context.state().getPageIndex() - 1)));
        paginationBar.setOnNext(() -> refreshResults(context.state().getPageIndex() + 1));
        countLabel.setText(result.getTotalItems() + " items visibles");
        if (!rows.isEmpty()) selectRememberedOrFirst(); else rebuildSummary(null);
    }

    @SuppressWarnings("unchecked")
    private void configureTable() {
        tableView.getStyleClass().add("app-recepcion-table");
        tableView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        tableView.setPlaceholder(new Label("No hay items de inventario para los filtros actuales."));

        tableView.getColumns().addAll(
                TableViewFactory.<InventarioRowModel, String>createColumn("Item", 200, 220, c -> new ReadOnlyStringWrapper(c.getValue().item())),
                TableViewFactory.<InventarioRowModel, String>createColumn("Tipo", 100, 110, c -> new ReadOnlyStringWrapper(c.getValue().tipo())),
                TableViewFactory.<InventarioRowModel, String>createColumn("Stock actual", 100, 110, c -> new ReadOnlyStringWrapper(c.getValue().stockActual())),
                TableViewFactory.<InventarioRowModel, String>createColumn("Stock minimo", 100, 110, c -> new ReadOnlyStringWrapper(c.getValue().stockMinimo())),
                TableViewFactory.<InventarioRowModel, String>createColumn("Estado", 110, 120, c -> new ReadOnlyStringWrapper(c.getValue().estado())),
                TableViewFactory.<InventarioRowModel, String>createColumn("Ubicacion", 130, 140, c -> new ReadOnlyStringWrapper(c.getValue().ubicacion())),
                TableViewFactory.<InventarioRowModel, String>createColumn("Ultima actividad", 130, 140, c -> new ReadOnlyStringWrapper(c.getValue().ultimaActividad()))
        );

        tableView.getSelectionModel().selectedItemProperty().addListener((obs, o, n) -> {
            context.state().setSelectedItemId(n != null ? n.item() : null);
            rebuildSummary(n);
        });
    }

    private Node buildLeftHeader() {
        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);
        Label title = new Label("Bandeja de inventario");
        title.getStyleClass().add("section-card-title");
        countLabel.getStyleClass().add("section-card-text");
        Region spacer = new Region(); HBox.setHgrow(spacer, Priority.ALWAYS);
        AppButton openButton = AppButton.secondary("Abrir ficha de item");
        openButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Ficha de item", "Selecciona un item para abrir su detalle"));
        header.getChildren().addAll(title, countLabel, spacer, openButton);
        return header;
    }

    private void rebuildSummary(InventarioRowModel row) {
        summaryContent.getChildren().clear();
        summaryContent.getStyleClass().add("app-recepcion-summary-panel");
        if (row == null) {
            Label empty = new Label("Seleccione un item para consultar stock, ubicacion y ultima actividad.");
            empty.setWrapText(true); empty.getStyleClass().add("section-card-text");
            summaryContent.getChildren().add(empty); return;
        }
        summaryContent.getChildren().addAll(summaryBlockResumen(row), summaryBlockAcciones(row));
    }

    private Node summaryBlockResumen(InventarioRowModel row) {
        VBox box = summarySection("Resumen del item");
        box.getChildren().addAll(
                summaryLabel("Item", row.item()), summaryLabel("Tipo", row.tipo()),
                summaryLabel("Stock actual", row.stockActual()), summaryLabel("Stock minimo", row.stockMinimo()),
                summaryLabel("Ubicacion", row.ubicacion()), summaryLabel("Observacion", row.observacion())
        );
        return box;
    }

    private Node summaryBlockAcciones(InventarioRowModel row) {
        VBox box = summarySection("Acciones rapidas");
        AppButton ajustarButton = AppButton.primary("Ajustar stock");
        ajustarButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Ajuste de stock", "Accion simulada para " + row.item()));
        AppButton reservarButton = AppButton.secondary("Reservar para caso");
        reservarButton.setOnAction(e -> context.appContext().navigationService().navigateTo(com.marcosmoreira.appdemo.app.navigation.ModuleId.REPUESTOS));
        AppButton comprasButton = AppButton.secondary("Ir a compras");
        comprasButton.setOnAction(e -> context.appContext().navigationService().navigateTo(com.marcosmoreira.appdemo.app.navigation.ModuleId.COMPRAS));
        box.getChildren().addAll(ajustarButton, reservarButton, comprasButton);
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
        Label valueLabel = new Label(value); valueLabel.setWrapText(true);
        valueLabel.getStyleClass().add("app-summary-field-value");
        box.getChildren().addAll(labelNode, valueLabel); return box;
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
            for (InventarioRowModel row : rows) {
                if (row.item().equals(selectedItemId)) { tableView.getSelectionModel().select(row); return; }
            }
        }
        tableView.getSelectionModel().selectFirst();
    }

    private void clearFilters() {
        filters.clear(); searchField.clear();
        tipoCombo.setValue("Todos"); estadoCombo.setValue("Todos");
        ubicacionCombo.setValue("Todas"); fechaPicker.setValue(null);
        soloBajoStockCheck.setSelected(false);
        refreshResults(0);
    }
}
