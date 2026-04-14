package com.marcosmoreira.appdemo.modules.ventarapida;

import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.module.WorkspaceView;
import com.marcosmoreira.appdemo.core.ui.components.AppEmptyState;
import com.marcosmoreira.appdemo.core.ui.components.AppSectionCard;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import com.marcosmoreira.appdemo.core.ui.controls.AppSearchField;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class VentaRapidaWorkspaceView implements WorkspaceView {

    private final ModuleContext context;

    public VentaRapidaWorkspaceView(ModuleContext context) { this.context = context; }

    @Override
    public Node buildContent() {
        BorderPane rootPane = new BorderPane();
        rootPane.setPadding(new Insets(24));

        VBox content = new VBox(16);
        content.getChildren().addAll(productosCard(), carritoCard());
        VBox.setVgrow(productosCard(), Priority.ALWAYS);

        rootPane.setCenter(content);
        return rootPane;
    }

    @Override public Node buildFilters() {
        HBox filters = new HBox(12);
        filters.setAlignment(Pos.CENTER_LEFT);
        AppSearchField searchField = new AppSearchField("Buscar accesorio...");
        searchField.setPrefWidth(260);
        filters.getChildren().addAll(searchField, AppButton.secondary("Filtros"));
        return filters;
    }

    @Override public Node buildFooter() { return null; }

    @Override
    public void onActivate() {
        context.appContext().statusBarService().showMessage("Venta rapida", "Venta agil con carrito y cobro");
    }

    private Node productosCard() {
        AppSectionCard card = new AppSectionCard("Productos disponibles");
        card.add(new Label("Cargador USB-C generico - $12.00"));
        card.add(new Label("Funda silicona iPhone 11 - $8.00"));
        card.add(new Label("Protector pantalla Samsung A54 - $6.00"));
        card.add(new Label("Cable Lightning 1m - $5.00"));
        card.add(new Label("Audifonos basicos - $4.00"));
        card.getChildren().forEach(n -> {
            if (n instanceof Label l) { l.setWrapText(true); l.getStyleClass().add("section-card-text"); }
        });
        return card;
    }

    private Node carritoCard() {
        AppEmptyState emptyState = new AppEmptyState(
                "Carrito vacio",
                "Selecciona productos para agregar al carrito y proceder al cobro"
        );
        emptyState.addAction(AppButton.primary("Agregar al carrito (simulado)"));
        return emptyState;
    }
}
