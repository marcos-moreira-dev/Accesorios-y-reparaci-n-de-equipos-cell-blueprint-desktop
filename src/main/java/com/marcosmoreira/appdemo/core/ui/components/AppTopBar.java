package com.marcosmoreira.appdemo.core.ui.components;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class AppTopBar extends HBox {

    private final Label titleLabel = new Label();
    private final Label subtitleLabel = new Label();
    private final HBox rightBox = new HBox(12);

    public AppTopBar() {
        this("", "");
    }

    public AppTopBar(String title, String subtitle) {
        super(16);
        setAlignment(Pos.CENTER_LEFT);
        getStyleClass().add("topbar");

        VBox textBox = new VBox(2);
        HBox.setHgrow(textBox, Priority.ALWAYS);

        titleLabel.getStyleClass().add("topbar-title");
        subtitleLabel.getStyleClass().add("topbar-subtitle");

        textBox.getChildren().addAll(titleLabel, subtitleLabel);
        rightBox.setAlignment(Pos.CENTER_RIGHT);

        setTitle(title);
        setSubtitle(subtitle);
        getChildren().addAll(textBox, rightBox);
    }

    public void setTitle(String title) {
        titleLabel.setText(title == null ? "" : title);
    }

    public void setSubtitle(String subtitle) {
        boolean hasSubtitle = subtitle != null && !subtitle.isBlank();
        subtitleLabel.setText(hasSubtitle ? subtitle : "");
        subtitleLabel.setManaged(hasSubtitle);
        subtitleLabel.setVisible(hasSubtitle);
    }

    public void addRightNode(Node node) {
        rightBox.getChildren().add(node);
    }
}
