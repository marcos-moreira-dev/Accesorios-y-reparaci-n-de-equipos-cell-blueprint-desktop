package com.marcosmoreira.appdemo.modules.compras;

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

public class ComprasModule implements AppModule {

    private final ModuleContext context;
    private final ModuleDescriptor descriptor;
    private final Node root;

    public ComprasModule(ModuleContext context, ModuleDescriptor descriptor) {
        this.context = context;
        this.descriptor = descriptor;
        this.root = buildRoot();
    }

    @Override public ModuleDescriptor descriptor() { return descriptor; }
    @Override public Node root() { return root; }

    @Override
    public void onEnter() {
        context.appContext().statusBarService().showMessage("Compras", "Pedidos, recepciones y reposicion");
    }

    private Node buildRoot() {
        BorderPane rootPane = new BorderPane();
        rootPane.setPadding(new Insets(24));
        rootPane.getStyleClass().add("app-module-scaffold");

        VBox content = new VBox(16);
        content.getChildren().addAll(pedidosCard(), recepcionesCard());
        rootPane.setCenter(content);
        return rootPane;
    }

    private Node pedidosCard() {
        AppSectionCard card = new AppSectionCard("Pedidos activos");
        card.add(new Label("ORD-001: Bateria Redmi Note 12 x2 - MovilParts - Pendiente"));
        card.add(new Label("ORD-002: Audifonos basicos x10 - MovilParts - En transito"));
        card.add(new Label("ORD-003: Alcohol isopropilico x5 - InsumosTec - Solicitado"));
        card.getChildren().forEach(n -> { if (n instanceof Label l) { l.setWrapText(true); l.getStyleClass().add("section-card-text"); }});
        AppButton nuevoButton = AppButton.primary("Nuevo pedido (simulado)");
        nuevoButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Nuevo pedido", "Formulario de pedido pendiente"));
        card.add(nuevoButton);
        return card;
    }

    private Node recepcionesCard() {
        AppSectionCard card = new AppSectionCard("Recepciones recientes");
        card.add(new Label("REC-001: Cargadores USB-C x12 - 16/04/2026 - Completo"));
        card.add(new Label("REC-002: Protectores pantalla x20 - 14/04/2026 - Parcial"));
        card.getChildren().forEach(n -> { if (n instanceof Label l) { l.setWrapText(true); l.getStyleClass().add("section-card-text"); }});
        return card;
    }
}
