package com.marcosmoreira.appdemo.core.ui.components;

import javafx.geometry.Pos;
import javafx.scene.layout.HBox;

public class AppSubmoduleStrip extends HBox {

    public AppSubmoduleStrip() {
        super(8);
        setAlignment(Pos.CENTER_LEFT);
        getStyleClass().add("app-submodule-strip");
    }
}
