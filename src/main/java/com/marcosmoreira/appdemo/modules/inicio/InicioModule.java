package com.marcosmoreira.appdemo.modules.inicio;

import com.marcosmoreira.appdemo.app.module.AppModule;
import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.navigation.ModuleDescriptor;
import com.marcosmoreira.appdemo.app.navigation.ModuleId;
import com.marcosmoreira.appdemo.core.ui.components.AppKpiCard;
import com.marcosmoreira.appdemo.core.ui.components.AppSectionCard;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import com.marcosmoreira.appdemo.core.ui.model.KpiCardModel;
import com.marcosmoreira.appdemo.core.ui.model.StatusBadgeModel;
import com.marcosmoreira.appdemo.core.ui.model.StatusTone;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class InicioModule implements AppModule {

    private final ModuleContext context;
    private final ModuleDescriptor descriptor;
    private final Node root;

    public InicioModule(ModuleContext context, ModuleDescriptor descriptor) {
        this.context = context;
        this.descriptor = descriptor;
        this.root = buildRoot();
    }

    @Override public ModuleDescriptor descriptor() { return descriptor; }
    @Override public Node root() { return root; }

    @Override
    public void onEnter() {
        context.appContext().statusBarService().showMessage(
                "Inicio operativo",
                "Resumen del negocio y del dia"
        );
    }

    private Node buildRoot() {
        BorderPane rootPane = new BorderPane();
        rootPane.setPadding(new Insets(24));
        rootPane.getStyleClass().add("app-module-scaffold");

        VBox content = new VBox(16);
        content.getChildren().addAll(kpiRow(), alertasCard(), colaOperativaCard(), actividadRecienteCard());
        VBox.setVgrow(colaOperativaCard(), Priority.ALWAYS);

        rootPane.setCenter(content);
        return rootPane;
    }

    private Node kpiRow() {
        HBox row = new HBox(12);
        row.getStyleClass().add("app-kpi-row");
        int casos = context.appContext().demoStore().getCasosTecnicos().size();
        row.getChildren().addAll(
                new AppKpiCard(new KpiCardModel("Casos activos", String.valueOf(casos), "En memoria", StatusTone.INFO)),
                new AppKpiCard(new KpiCardModel("Clientes", "48", "Seed base", StatusTone.SUCCESS)),
                new AppKpiCard(new KpiCardModel("Ventas", "13", "Demo", StatusTone.WARNING)),
                new AppKpiCard(new KpiCardModel("Repuestos", "64", "Disponibles", StatusTone.NEUTRAL))
        );
        return row;
    }

    private Node alertasCard() {
        AppSectionCard card = new AppSectionCard("Alertas y atencion");
        card.getChildren().add(new Label("3 casos pendientes de revision"));
        card.getChildren().add(new Label("1 repuesto sin stock: Bateria Redmi Note 12"));
        card.getChildren().add(new Label("2 entregas listas no retiradas"));
        card.getChildren().forEach(n -> {
            if (n instanceof Label l) { l.setWrapText(true); l.getStyleClass().add("section-card-text"); }
        });
        return card;
    }

    private Node colaOperativaCard() {
        AppSectionCard card = new AppSectionCard("Cola operativa del dia");
        VBox links = new VBox(8);
        links.getChildren().addAll(
                linkButton("Ir a Recepcion tecnica", ModuleId.RECEPCION_TECNICA),
                linkButton("Ir a Diagnostico", ModuleId.DIAGNOSTICO),
                linkButton("Ir a Reparaciones", ModuleId.REPARACIONES),
                linkButton("Ir a Repuestos", ModuleId.REPUESTOS),
                linkButton("Ir a Entrega", ModuleId.ENTREGA)
        );
        card.add(links);
        return card;
    }

    private Node actividadRecienteCard() {
        AppSectionCard card = new AppSectionCard("Actividad reciente");
        card.getChildren().add(new Label("CT-001: Ingresado - iPhone 11"));
        card.getChildren().add(new Label("CT-002: Pendiente de revision - Samsung A54"));
        card.getChildren().add(new Label("CT-003: En diagnostico - Redmi Note 12"));
        card.getChildren().forEach(n -> {
            if (n instanceof Label l) { l.setWrapText(true); l.getStyleClass().add("section-card-text"); }
        });
        return card;
    }

    private Node linkButton(String text, ModuleId moduleId) {
        AppButton button = AppButton.secondary(text);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setOnAction(e -> context.appContext().navigationService().navigateTo(moduleId));
        return button;
    }
}
