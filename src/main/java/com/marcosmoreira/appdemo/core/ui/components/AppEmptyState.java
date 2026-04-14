package com.marcosmoreira.appdemo.core.ui.components;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class AppEmptyState extends VBox {

    private final Label titleLabel = new Label();
    private final Label descriptionLabel = new Label();
    private final HBox actionsBox = new HBox(8);

    public AppEmptyState(String title, String description) {
        super(8);
        setAlignment(Pos.CENTER_LEFT);
        getStyleClass().add("app-empty-state");

        titleLabel.getStyleClass().add("app-empty-state-title");
        descriptionLabel.getStyleClass().add("app-empty-state-description");
        descriptionLabel.setWrapText(true);
        actionsBox.getStyleClass().add("app-empty-state-actions");

        titleLabel.setText(title);
        descriptionLabel.setText(description);

        getChildren().addAll(titleLabel, descriptionLabel, actionsBox);
    }

    public void addAction(Node action) {
        actionsBox.getChildren().add(action);
    }
}
