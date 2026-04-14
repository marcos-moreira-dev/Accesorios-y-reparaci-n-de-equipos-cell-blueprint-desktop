package com.marcosmoreira.appdemo.modules.usuariosroles;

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

public class UsuariosRolesModule implements AppModule {

    private final ModuleContext context;
    private final ModuleDescriptor descriptor;
    private final Node root;

    public UsuariosRolesModule(ModuleContext context, ModuleDescriptor descriptor) {
        this.context = context;
        this.descriptor = descriptor;
        this.root = buildRoot();
    }

    @Override public ModuleDescriptor descriptor() { return descriptor; }
    @Override public Node root() { return root; }

    @Override
    public void onEnter() {
        context.appContext().statusBarService().showMessage("Usuarios y roles", "Accesos y permisos de operacion");
    }

    private Node buildRoot() {
        BorderPane rootPane = new BorderPane();
        rootPane.setPadding(new Insets(24));
        rootPane.getStyleClass().add("app-module-scaffold");

        VBox content = new VBox(16);
        content.getChildren().addAll(usuariosCard(), rolesCard());
        rootPane.setCenter(content);
        return rootPane;
    }

    private Node usuariosCard() {
        AppSectionCard card = new AppSectionCard("Usuarios del sistema demo");
        card.add(new Label("Ana Ruiz - Administrador - Activo"));
        card.add(new Label("Tecnico Rivera - Tecnico - Activo"));
        card.add(new Label("Laura Gomez - Recepcion - Activo"));
        card.add(new Label("Carlos Mendoza - Tecnico - Activo"));
        card.getChildren().forEach(n -> { if (n instanceof Label l) { l.setWrapText(true); l.getStyleClass().add("section-card-text"); }});
        return card;
    }

    private Node rolesCard() {
        AppSectionCard card = new AppSectionCard("Roles configurados");
        card.add(new Label("Administrador: acceso total"));
        card.add(new Label("Tecnico: recepcion, diagnostico, reparaciones, repuestos"));
        card.add(new Label("Recepcion: recepcion, clientes, notificaciones"));
        card.getChildren().forEach(n -> { if (n instanceof Label l) { l.setWrapText(true); l.getStyleClass().add("section-card-text"); }});
        AppButton editButton = AppButton.secondary("Editar permisos (simulado)");
        editButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Permisos", "Edicion de permisos pendiente"));
        card.add(editButton);
        return card;
    }
}
