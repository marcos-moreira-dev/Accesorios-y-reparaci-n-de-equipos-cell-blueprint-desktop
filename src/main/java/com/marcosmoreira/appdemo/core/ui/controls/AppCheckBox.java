package com.marcosmoreira.appdemo.core.ui.controls;

import javafx.scene.control.CheckBox;

public class AppCheckBox extends CheckBox {

    public AppCheckBox() {
        this("");
    }

    public AppCheckBox(String text) {
        super(text);
        getStyleClass().add("app-check-box");
    }
}
