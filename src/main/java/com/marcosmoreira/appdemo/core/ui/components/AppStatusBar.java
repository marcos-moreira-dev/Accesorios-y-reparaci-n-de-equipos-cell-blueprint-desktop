package com.marcosmoreira.appdemo.core.ui.components;

import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public class AppStatusBar extends HBox {

    private final Label primaryLabel = new Label();
    private final Label secondaryLabel = new Label();

    public AppStatusBar() {
        super(12);
        getStyleClass().add("app-status-bar");

        primaryLabel.getStyleClass().add("app-status-bar-text");
        secondaryLabel.getStyleClass().add("app-status-bar-text");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        getChildren().addAll(primaryLabel, spacer, secondaryLabel);
    }

    public void setPrimaryText(String text) {
        primaryLabel.setText(text == null ? "" : text);
    }

    public void setSecondaryText(String text) {
        secondaryLabel.setText(text == null ? "" : text);
    }
}
