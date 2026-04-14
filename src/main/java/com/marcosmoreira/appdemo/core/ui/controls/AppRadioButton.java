package com.marcosmoreira.appdemo.core.ui.controls;

import javafx.scene.control.RadioButton;

public class AppRadioButton extends RadioButton {

    public AppRadioButton() {
        this("");
    }

    public AppRadioButton(String text) {
        super(text);
        getStyleClass().add("app-radio-button");
    }
}
