package com.marcosmoreira.appdemo.core.ui.components;

import javafx.geometry.Pos;
import javafx.scene.layout.FlowPane;

public class AppFilterStrip extends FlowPane {

    public AppFilterStrip() {
        super(10, 8);
        setAlignment(Pos.CENTER_LEFT);
        getStyleClass().add("app-filter-strip");
    }
}
