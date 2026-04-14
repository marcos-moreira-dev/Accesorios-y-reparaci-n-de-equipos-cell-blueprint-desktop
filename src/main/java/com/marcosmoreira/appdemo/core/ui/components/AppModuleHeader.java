package com.marcosmoreira.appdemo.core.ui.components;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class AppModuleHeader extends HBox {

    private final Label titleLabel = new Label();
    private final Label subtitleLabel = new Label();
    private final HBox actionsBox = new HBox(8);

    public AppModuleHeader(String title, String subtitle) {
        super(16);
        setAlignment(Pos.CENTER_LEFT);
        getStyleClass().add("app-module-header");

        VBox titleBox = new VBox(2);
        HBox.setHgrow(titleBox, Priority.ALWAYS);

        titleLabel.getStyleClass().add("app-module-title");
        subtitleLabel.getStyleClass().add("app-module-subtitle");

        titleLabel.setText(title == null ? "" : title);
        boolean hasSubtitle = subtitle != null && !subtitle.isBlank();
        subtitleLabel.setText(hasSubtitle ? subtitle : "");
        subtitleLabel.setManaged(hasSubtitle);
        subtitleLabel.setVisible(hasSubtitle);

        titleBox.getChildren().addAll(titleLabel, subtitleLabel);
        actionsBox.getStyleClass().add("app-module-actions");

        getChildren().addAll(titleBox, actionsBox);
    }

    public void addAction(Node action) {
        actionsBox.getChildren().add(action);
    }
}
