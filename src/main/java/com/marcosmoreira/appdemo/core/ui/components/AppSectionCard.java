package com.marcosmoreira.appdemo.core.ui.components;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class AppSectionCard extends VBox {

    private final Label titleLabel = new Label();
    private final VBox body = new VBox(8);

    public AppSectionCard(String title) {
        super(10);
        getStyleClass().addAll("section-card", "app-section-card");
        titleLabel.setText(title == null ? "" : title);
        titleLabel.getStyleClass().add("section-card-title");
        body.getStyleClass().add("app-section-card-body");
        getChildren().addAll(titleLabel, body);
    }

    public void add(Node... nodes) {
        body.getChildren().addAll(nodes);
    }
}
