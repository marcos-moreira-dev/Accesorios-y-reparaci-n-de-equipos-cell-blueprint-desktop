package com.marcosmoreira.appdemo.core.ui.controls;

import javafx.scene.control.TextField;

public class AppTextField extends TextField {

    public AppTextField() {
        this(null);
    }

    public AppTextField(String text) {
        super(text);
        getStyleClass().add("app-text-field");
    }
}
