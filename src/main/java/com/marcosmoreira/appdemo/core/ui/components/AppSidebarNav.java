package com.marcosmoreira.appdemo.core.ui.components;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class AppSidebarNav extends VBox {

    private final Label brandTitleLabel = new Label();
    private final Label brandSubtitleLabel = new Label();
    private final VBox sectionsBox = new VBox(10);

    public AppSidebarNav(String brandTitle, String brandSubtitle) {
        super(12);
        getStyleClass().add("sidebar");

        VBox brandBox = new VBox(4);
        brandBox.getStyleClass().add("sidebar-brand-box");

        brandTitleLabel.getStyleClass().add("sidebar-brand-title");
        brandSubtitleLabel.getStyleClass().add("sidebar-brand-subtitle");

        brandTitleLabel.setText(brandTitle == null ? "" : brandTitle);
        brandSubtitleLabel.setText(brandSubtitle == null ? "" : brandSubtitle);

        brandBox.getChildren().addAll(brandTitleLabel, brandSubtitleLabel);
        sectionsBox.getStyleClass().add("sidebar-sections");

        getChildren().addAll(brandBox, sectionsBox);
    }

    public void addSection(String title, Node... nodes) {
        Label sectionLabel = new Label(title);
        sectionLabel.getStyleClass().add("sidebar-group-label");

        VBox sectionBox = new VBox(4);
        sectionBox.getStyleClass().add("sidebar-group-box");
        sectionBox.getChildren().addAll(nodes);

        sectionsBox.getChildren().addAll(sectionLabel, sectionBox);
    }
}
