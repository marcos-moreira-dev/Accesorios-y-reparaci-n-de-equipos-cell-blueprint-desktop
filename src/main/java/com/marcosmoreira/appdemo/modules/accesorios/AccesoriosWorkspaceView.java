package com.marcosmoreira.appdemo.modules.accesorios;

import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.module.WorkspaceView;
import com.marcosmoreira.appdemo.core.query.PageRequest;
import com.marcosmoreira.appdemo.core.query.PageResult;
import com.marcosmoreira.appdemo.core.ui.components.AppPaginationBar;
import com.marcosmoreira.appdemo.core.ui.components.AppStatusBadge;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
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

public class AccesoriosWorkspaceView implements WorkspaceView {

    private static final int PAGE_SIZE = 5;

    private final ModuleContext context;
    private final AccesoriosFacade facade;
    private final AccesoriosFilters filters = new AccesoriosFilters();

    private final ObservableList<AccesoriosRowModel> rows = FXCollections.observableArrayList();
    private final TableView<AccesoriosRowModel> tableView = new TableView<>(rows);
    private final VBox summaryContent = new VBox(12);
    private final Label countLabel = new Label();
    private final AppPaginationBar paginationBar = new AppPaginationBar();

    private AppSearchField searchField;
    private AppComboBox<String> categoriaCombo;
    private AppComboBox<String> estadoCombo;
    private AppDatePicker fechaPicker;

    public AccesoriosWorkspaceView(ModuleContext context, AccesoriosFacade facade) {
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

        searchField = new AppSearchField("Accesorio, categoria o compatibilidad");
        searchField.setPrefWidth(260);
        searchField.textProperty().addListener((obs, o, n) -> { filters.setSearchText(n); refreshResults(0); });

        categoriaCombo = comboWithItems(facade.categorias(), v -> { filters.setCategoria(v); refreshResults(0); });
        estadoCombo = comboWithItems(facade.estados(), v -> { filters.setEstado(v); refreshResults(0); });
        fechaPicker = new AppDatePicker();
        fechaPicker.valueProperty().addListener((obs, o, n) -> { filters.setFecha(n); refreshResults(0); });

        AppButton clearButton = AppButton.secondary("Limpiar filtros");
        clearButton.setOnAction(e -> clearFilters());

        filtersPane.getChildren().addAll(
                labelledFilter("Buscar", searchField), labelledFilter("Categoria", categoriaCombo),
                labelledFilter("Estado", estadoCombo), labelledFilter("Fecha", fechaPicker), clearButton
        );
        return filtersPane;
    }

    @Override public Node buildFooter() { return null; }

    @Override
    public void onActivate() { refreshResults(context.state().getPageIndex()); }

    public void refreshResults(int pageIndex) {
        context.state().setPageIndex(pageIndex);
        PageResult<AccesoriosRowModel> result = facade.getAccesorios(filters, PageRequest.of(pageIndex, PAGE_SIZE));
        rows.setAll(result.getItems());
        paginationBar.setPageResult(result);
        paginationBar.setOnPrev(() -> refreshResults(Math.max(0, context.state().getPageIndex() - 1)));
        paginationBar.setOnNext(() -> refreshResults(context.state().getPageIndex() + 1));
        countLabel.setText(result.getTotalItems() + " accesorios visibles");
        if (!rows.isEmpty()) selectRememberedOrFirst(); else rebuildSummary(null);
    }

    @SuppressWarnings("unchecked")
    private void configureTable() {
        tableView.getStyleClass().add("app-recepcion-table");
        tableView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        tableView.setPlaceholder(new Label("No hay accesorios para los filtros actuales."));

        tableView.getColumns().addAll(
                TableViewFactory.<AccesoriosRowModel, String>createColumn("Accesorio", 200, 220, c -> new ReadOnlyStringWrapper(c.getValue().accesorio())),
                TableViewFactory.<AccesoriosRowModel, String>createColumn("Categoria", 120, 130, c -> new ReadOnlyStringWrapper(c.getValue().categoria())),
                TableViewFactory.<AccesoriosRowModel, String>createColumn("Precio", 90, 100, c -> new ReadOnlyStringWrapper(c.getValue().precio())),
                TableViewFactory.<AccesoriosRowModel, String>createColumn("Stock", 80, 90, c -> new ReadOnlyStringWrapper(c.getValue().stock())),
                TableViewFactory.<AccesoriosRowModel, String>createColumn("Estado", 110, 120, c -> new ReadOnlyStringWrapper(c.getValue().estado())),
                TableViewFactory.<AccesoriosRowModel, String>createColumn("Compatibilidad", 140, 150, c -> new ReadOnlyStringWrapper(c.getValue().compatibilidad())),
                TableViewFactory.<AccesoriosRowModel, String>createColumn("Ultima venta", 120, 130, c -> new ReadOnlyStringWrapper(c.getValue().ultimaVenta()))
        );

        tableView.getSelectionModel().selectedItemProperty().addListener((obs, o, n) -> {
            context.state().setSelectedItemId(n != null ? n.accesorio() : null);
            rebuildSummary(n);
        });
    }

    private Node buildLeftHeader() {
        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);
        Label title = new Label("Bandeja de accesorios");
        title.getStyleClass().add("section-card-title");
        countLabel.getStyleClass().add("section-card-text");
        Region spacer = new Region(); HBox.setHgrow(spacer, Priority.ALWAYS);
        AppButton openButton = AppButton.secondary("Abrir ficha de accesorio");
        openButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Ficha de accesorio", "Selecciona un accesorio para abrir su detalle"));
        header.getChildren().addAll(title, countLabel, spacer, openButton);
        return header;
    }

    private void rebuildSummary(AccesoriosRowModel row) {
        summaryContent.getChildren().clear();
        summaryContent.getStyleClass().add("app-recepcion-summary-panel");
        if (row == null) {
            Label empty = new Label("Seleccione un accesorio para consultar stock, variante, precio y compatibilidad.");
            empty.setWrapText(true); empty.getStyleClass().add("section-card-text");
            summaryContent.getChildren().add(empty); return;
        }
        summaryContent.getChildren().addAll(summaryBlockResumen(row), summaryBlockAcciones(row));
    }

    private Node summaryBlockResumen(AccesoriosRowModel row) {
        VBox box = summarySection("Resumen del accesorio");
        box.getChildren().addAll(
                summaryLabel("Accesorio", row.accesorio()), summaryLabel("Categoria", row.categoria()),
                summaryLabel("Variante", row.variante()), summaryLabel("Precio", row.precio()),
                summaryLabel("Stock", row.stock()), summaryLabel("Compatibilidad", row.compatibilidad())
        );
        return box;
    }

    private Node summaryBlockAcciones(AccesoriosRowModel row) {
        VBox box = summarySection("Acciones rapidas");
        AppButton venderButton = AppButton.primary("Vender ahora");
        venderButton.setOnAction(e -> context.appContext().navigationService().navigateTo(com.marcosmoreira.appdemo.app.navigation.ModuleId.VENTA_RAPIDA));
        AppButton reponerButton = AppButton.secondary("Reponer stock");
        reponerButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Reposicion", "Accion simulada para " + row.accesorio()));
        box.getChildren().addAll(venderButton, reponerButton);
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
            for (AccesoriosRowModel row : rows) {
                if (row.accesorio().equals(selectedItemId)) { tableView.getSelectionModel().select(row); return; }
            }
        }
        tableView.getSelectionModel().selectFirst();
    }

    private void clearFilters() {
        filters.clear(); searchField.clear();
        categoriaCombo.setValue("Todas"); estadoCombo.setValue("Todos");
        fechaPicker.setValue(null);
        refreshResults(0);
    }
}
