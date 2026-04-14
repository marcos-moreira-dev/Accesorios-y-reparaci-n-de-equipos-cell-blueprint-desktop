package com.marcosmoreira.appdemo.modules.proveedores;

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

public class ProveedoresModule implements AppModule {

    private final ModuleContext context;
    private final ModuleDescriptor descriptor;
    private final Node root;

    public ProveedoresModule(ModuleContext context, ModuleDescriptor descriptor) {
        this.context = context;
        this.descriptor = descriptor;
        this.root = buildRoot();
    }

    @Override public ModuleDescriptor descriptor() { return descriptor; }
    @Override public Node root() { return root; }

    @Override
    public void onEnter() {
        context.appContext().statusBarService().showMessage("Proveedores", "Relacion operativa con terceros y abastecimiento");
    }

    private Node buildRoot() {
        BorderPane rootPane = new BorderPane();
        rootPane.setPadding(new Insets(24));
        rootPane.getStyleClass().add("app-module-scaffold");

        VBox content = new VBox(16);
        content.getChildren().addAll(proveedoresCard(), pedidosCard());
        rootPane.setCenter(content);
        return rootPane;
    }

    private Node proveedoresCard() {
        AppSectionCard card = new AppSectionCard("Proveedores registrados");
        card.add(new Label("Taller Externo OpticaTech - Soldaduras - Confiabilidad: Alta"));
        card.add(new Label("Servicio Tecnico Central - Diagnostico avanzado - Confiabilidad: Media"));
        card.add(new Label("Distribuidora MovilParts - Repuestos genericos - Confiabilidad: Alta"));
        card.getChildren().forEach(n -> { if (n instanceof Label l) { l.setWrapText(true); l.getStyleClass().add("section-card-text"); }});
        return card;
    }

    private Node pedidosCard() {
        AppSectionCard card = new AppSectionCard("Pedidos abiertos");
        card.add(new Label("Bateria Redmi Note 12 - Solicitada - Esperando entrega"));
        card.add(new Label("Audifonos basicos x10 - En pedido - Proveedor: MovilParts"));
        AppButton comprasButton = AppButton.primary("Ir a compras");
        comprasButton.setOnAction(e -> context.appContext().navigationService().navigateTo(com.marcosmoreira.appdemo.app.navigation.ModuleId.COMPRAS));
        card.add(comprasButton);
        card.getChildren().forEach(n -> { if (n instanceof Label l) { l.setWrapText(true); l.getStyleClass().add("section-card-text"); }});
        return card;
    }
}
