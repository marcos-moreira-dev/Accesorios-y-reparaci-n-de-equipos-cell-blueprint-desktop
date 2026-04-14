package com.marcosmoreira.appdemo.core.ui.controls;

import javafx.scene.control.ToggleButton;

public class AppToggleButton extends ToggleButton {

    public AppToggleButton() {
        this("");
    }

    public AppToggleButton(String text) {
        super(text);
        getStyleClass().add("app-toggle-button");
    }
}
