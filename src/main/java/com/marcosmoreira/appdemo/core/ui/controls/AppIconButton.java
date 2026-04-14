package com.marcosmoreira.appdemo.core.ui.controls;

public class AppIconButton extends AppButton {

    public AppIconButton() {
        this("");
    }

    public AppIconButton(String text) {
        super(text);
        setVariant(ButtonVariant.ICON);
        getStyleClass().add("app-icon-button");
    }
}
