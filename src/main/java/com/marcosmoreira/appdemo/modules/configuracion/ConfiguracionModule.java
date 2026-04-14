package com.marcosmoreira.appdemo.modules.configuracion;

import com.marcosmoreira.appdemo.app.module.AppModule;
import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.navigation.ModuleDescriptor;
import com.marcosmoreira.appdemo.core.ui.components.AppSectionCard;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class ConfiguracionModule implements AppModule {

    private final ModuleContext context;
    private final ModuleDescriptor descriptor;
    private final Node root;

    public ConfiguracionModule(ModuleContext context, ModuleDescriptor descriptor) {
        this.context = context;
        this.descriptor = descriptor;
        this.root = buildRoot();
    }

    @Override public ModuleDescriptor descriptor() { return descriptor; }
    @Override public Node root() { return root; }

    @Override
    public void onEnter() {
        context.appContext().statusBarService().showMessage("Configuracion", "Parametros generales del sistema demo");
    }

    private Node buildRoot() {
        BorderPane rootPane = new BorderPane();
        rootPane.setPadding(new Insets(24));
        rootPane.getStyleClass().add("app-module-scaffold");

        VBox content = new VBox(16);
        content.getChildren().addAll(generalCard(), sucursalesCard(), demoCard());
        rootPane.setCenter(content);
        return rootPane;
    }

    private Node generalCard() {
        AppSectionCard card = new AppSectionCard("Parametros generales");
        card.add(new Label("Moneda: USD"));
        card.add(new Label("Formato fecha: dd/MM/yyyy"));
        card.add(new Label("Zona horaria: America/Guayaquil"));
        card.getChildren().forEach(n -> { if (n instanceof Label l) { l.setWrapText(true); l.getStyleClass().add("section-card-text"); }});
        return card;
    }

    private Node sucursalesCard() {
        AppSectionCard card = new AppSectionCard("Sucursales configuradas");
        card.add(new Label("Matriz Centro"));
        card.add(new Label("Norte Mall"));
        card.add(new Label("Sur Express"));
        card.getChildren().forEach(n -> { if (n instanceof Label l) { l.setWrapText(true); l.getStyleClass().add("section-card-text"); }});
        return card;
    }

    private Node demoCard() {
        AppSectionCard card = new AppSectionCard("Modo demo");
        card.add(new Label("Datos en memoria, sin persistencia externa"));
        card.add(new Label("Reiniciar demo para volver al estado inicial"));
        AppButton resetButton = AppButton.primary("Reiniciar demo");
        resetButton.setOnAction(e -> context.appContext().demoResetOrchestrator().reset());
        card.add(resetButton);
        card.getChildren().forEach(n -> { if (n instanceof Label l) { l.setWrapText(true); l.getStyleClass().add("section-card-text"); }});
        return card;
    }
}
