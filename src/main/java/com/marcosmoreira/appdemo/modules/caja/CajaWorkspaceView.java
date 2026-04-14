package com.marcosmoreira.appdemo.modules.caja;

import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.module.WorkspaceView;
import com.marcosmoreira.appdemo.core.query.PageRequest;
import com.marcosmoreira.appdemo.core.query.PageResult;
import com.marcosmoreira.appdemo.core.ui.components.AppKpiCard;
import com.marcosmoreira.appdemo.core.ui.components.AppPaginationBar;
import com.marcosmoreira.appdemo.core.ui.components.AppStatusBadge;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import com.marcosmoreira.appdemo.core.ui.controls.AppCheckBox;
import com.marcosmoreira.appdemo.core.ui.controls.AppComboBox;
import com.marcosmoreira.appdemo.core.ui.controls.AppDatePicker;
import com.marcosmoreira.appdemo.core.ui.controls.AppSearchField;
import com.marcosmoreira.appdemo.core.ui.model.KpiCardModel;
import com.marcosmoreira.appdemo.core.ui.model.StatusBadgeModel;
import com.marcosmoreira.appdemo.core.ui.model.StatusTone;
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

public class CajaWorkspaceView implements WorkspaceView {

    private static final int PAGE_SIZE = 5;

    private final ModuleContext context;
    private final CajaFacade facade;
    private final CajaFilters filters = new CajaFilters();

    private final ObservableList<CajaRowModel> rows = FXCollections.observableArrayList();
    private final TableView<CajaRowModel> tableView = new TableView<>(rows);
    private final VBox summaryContent = new VBox(12);
    private final Label countLabel = new Label();
    private final AppPaginationBar paginationBar = new AppPaginationBar();

    private AppSearchField searchField;
    private AppComboBox<String> estadoCombo;
    private AppComboBox<String> tipoCombo;
    private AppComboBox<String> formaPagoCombo;
    private AppComboBox<String> sucursalCombo;
    private AppDatePicker fechaPicker;
    private AppCheckBox soloSaldoCheck;

    public CajaWorkspaceView(ModuleContext context, CajaFacade facade) {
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

        searchField = new AppSearchField("Movimiento, cliente, caso, venta o responsable");
        searchField.setPrefWidth(260);
        searchField.textProperty().addListener((obs, o, n) -> { filters.setSearchText(n); refreshResults(0); });

        estadoCombo = comboWithItems(facade.estados(), v -> { filters.setEstado(v); refreshResults(0); });
        tipoCombo = comboWithItems(facade.tipos(), v -> { filters.setTipo(v); refreshResults(0); });
        formaPagoCombo = comboWithItems(facade.formasPago(), v -> { filters.setFormaPago(v); refreshResults(0); });
        sucursalCombo = comboWithItems(facade.sucursales(), v -> { filters.setSucursal(v); refreshResults(0); });

        fechaPicker = new AppDatePicker();
        fechaPicker.valueProperty().addListener((obs, o, n) -> { filters.setFecha(n); refreshResults(0); });

        soloSaldoCheck = new AppCheckBox("Solo con saldo o bloqueo");
        soloSaldoCheck.selectedProperty().addListener((obs, o, n) -> { filters.setSoloConSaldoOBloqueo(n); refreshResults(0); });

        AppButton clearButton = AppButton.secondary("Limpiar filtros");
        clearButton.setOnAction(e -> clearFilters());

        filtersPane.getChildren().addAll(
                labelledFilter("Buscar", searchField), labelledFilter("Estado", estadoCombo),
                labelledFilter("Tipo", tipoCombo), labelledFilter("Forma de pago", formaPagoCombo),
                labelledFilter("Sucursal", sucursalCombo), labelledFilter("Fecha", fechaPicker),
                soloSaldoCheck, clearButton
        );
        return filtersPane;
    }

    @Override public Node buildFooter() { return null; }

    @Override
    public void onActivate() { refreshResults(context.state().getPageIndex()); }

    public void refreshResults(int pageIndex) {
        context.state().setPageIndex(pageIndex);
        PageResult<CajaRowModel> result = facade.getMovimientos(filters, PageRequest.of(pageIndex, PAGE_SIZE));
        rows.setAll(result.getItems());
        paginationBar.setPageResult(result);
        paginationBar.setOnPrev(() -> refreshResults(Math.max(0, context.state().getPageIndex() - 1)));
        paginationBar.setOnNext(() -> refreshResults(context.state().getPageIndex() + 1));
        countLabel.setText(result.getTotalItems() + " movimientos visibles");
        if (!rows.isEmpty()) selectRememberedOrFirst(); else rebuildSummary(null);
    }

    @SuppressWarnings("unchecked")
    private void configureTable() {
        tableView.getStyleClass().add("app-recepcion-table");
        tableView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        tableView.setPlaceholder(new Label("No hay movimientos de caja para los filtros actuales."));

        tableView.getColumns().addAll(
                TableViewFactory.<CajaRowModel, String>createColumn("Movimiento", 140, 150, c -> new ReadOnlyStringWrapper(c.getValue().movimiento())),
                TableViewFactory.<CajaRowModel, String>createColumn("Cliente", 150, 170, c -> new ReadOnlyStringWrapper(c.getValue().cliente())),
                TableViewFactory.<CajaRowModel, String>createColumn("Ref.", 100, 110, c -> new ReadOnlyStringWrapper(c.getValue().referencia())),
                TableViewFactory.<CajaRowModel, String>createColumn("Monto", 90, 100, c -> new ReadOnlyStringWrapper(c.getValue().monto())),
                TableViewFactory.<CajaRowModel, String>createColumn("Estado", 130, 140, c -> new ReadOnlyStringWrapper(c.getValue().estado())),
                TableViewFactory.<CajaRowModel, String>createColumn("Forma pago", 110, 120, c -> new ReadOnlyStringWrapper(c.getValue().formaPago())),
                TableViewFactory.<CajaRowModel, String>createColumn("Fecha", 110, 120, c -> new ReadOnlyStringWrapper(c.getValue().fecha())),
                TableViewFactory.<CajaRowModel, String>createColumn("Responsable", 120, 130, c -> new ReadOnlyStringWrapper(c.getValue().responsable()))
        );

        tableView.getSelectionModel().selectedItemProperty().addListener((obs, o, n) -> {
            context.state().setSelectedItemId(n != null ? n.movimiento() : null);
            rebuildSummary(n);
        });
    }

    private Node buildLeftHeader() {
        HBox row = new HBox(12);
        row.getStyleClass().add("app-kpi-row");
        row.getChildren().addAll(
                new AppKpiCard(new KpiCardModel("Cobrado hoy", String.format("$%.2f", facade.totalCobradoHoy()), "Movimientos pagados", StatusTone.SUCCESS)),
                new AppKpiCard(new KpiCardModel("Pendiente hoy", String.format("$%.2f", facade.totalPendienteHoy()), "Requiere atencion", StatusTone.WARNING))
        );

        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);
        Label title = new Label("Bandeja de cobros del dia");
        title.getStyleClass().add("section-card-title");
        countLabel.getStyleClass().add("section-card-text");
        Region spacer = new Region(); HBox.setHgrow(spacer, Priority.ALWAYS);
        AppButton openButton = AppButton.secondary("Abrir ficha de caja");
        openButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Ficha de caja", "Selecciona un movimiento para abrir su detalle"));
        header.getChildren().addAll(title, countLabel, spacer, openButton);

        VBox topBox = new VBox(12, row, header);
        return topBox;
    }

    private void rebuildSummary(CajaRowModel row) {
        summaryContent.getChildren().clear();
        summaryContent.getStyleClass().add("app-recepcion-summary-panel");
        if (row == null) {
            Label empty = new Label("Seleccione un movimiento para consultar detalle, saldo, bloqueo de entrega y acciones.");
            empty.setWrapText(true); empty.getStyleClass().add("section-card-text");
            summaryContent.getChildren().add(empty); return;
        }
        summaryContent.getChildren().addAll(summaryBlockResumen(row), summaryBlockAcciones(row));
    }

    private Node summaryBlockResumen(CajaRowModel row) {
        VBox box = summarySection("Resumen del movimiento");
        box.getChildren().addAll(
                summaryLabel("Movimiento", row.movimiento()),
                summaryLabel("Cliente", row.cliente()),
                summaryLabel("Referencia", row.referencia()),
                summaryLabel("Tipo", row.tipo()),
                summaryLabel("Monto", row.monto()),
                summaryLabel("Estado", row.estado()),
                summaryLabel("Forma de pago", row.formaPago())
        );
        return box;
    }

    private Node summaryBlockAcciones(CajaRowModel row) {
        VBox box = summarySection("Acciones rapidas");
        AppButton cobrarButton = AppButton.primary("Registrar cobro");
        cobrarButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Cobro registrado", row.movimiento() + " cobrado"));
        AppButton abonarButton = AppButton.secondary("Abonar");
        abonarButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Abono registrado", "Abono aplicado a " + row.movimiento()));
        AppButton entregaButton = AppButton.secondary("Ir a entrega");
        entregaButton.setOnAction(e -> context.appContext().navigationService().navigateTo(com.marcosmoreira.appdemo.app.navigation.ModuleId.ENTREGA));
        AppButton cierreButton = AppButton.secondary("Cierre de caja");
        cierreButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Cierre de caja", "Cierre diario simulado"));
        box.getChildren().addAll(cobrarButton, abonarButton, entregaButton, cierreButton);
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
            StatusBadgeModel badgeModel = switch (value) {
                case "Pagado", "Cerrado" -> StatusBadgeModel.success(value);
                case "Abonado" -> StatusBadgeModel.info(value);
                case "Pendiente" -> StatusBadgeModel.warning(value);
                case "Bloquea entrega" -> StatusBadgeModel.danger(value);
                default -> StatusBadgeModel.neutral(value);
            };
            valueNode = new AppStatusBadge(badgeModel);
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
            for (CajaRowModel row : rows) {
                if (row.movimiento().equals(selectedItemId)) { tableView.getSelectionModel().select(row); return; }
            }
        }
        tableView.getSelectionModel().selectFirst();
    }

    private void clearFilters() {
        filters.clear(); searchField.clear();
        estadoCombo.setValue("Todos"); tipoCombo.setValue("Todos");
        formaPagoCombo.setValue("Todas"); sucursalCombo.setValue("Todas");
        fechaPicker.setValue(null); soloSaldoCheck.setSelected(false);
        refreshResults(0);
    }
}
