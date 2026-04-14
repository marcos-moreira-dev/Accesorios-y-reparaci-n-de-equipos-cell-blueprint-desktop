package com.marcosmoreira.appdemo.core.ui.controls;

import javafx.scene.control.ComboBox;

public class AppComboBox<T> extends ComboBox<T> {

    public AppComboBox() {
        getStyleClass().add("app-combo-box");
    }
}
