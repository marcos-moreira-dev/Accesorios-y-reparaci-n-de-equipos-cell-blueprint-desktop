package com.marcosmoreira.appdemo.core.ui.controls;

import javafx.scene.control.Button;

import java.util.Objects;

public class AppButton extends Button {

    private ButtonVariant variant = ButtonVariant.SECONDARY;

    public AppButton() {
        this("");
    }

    public AppButton(String text) {
        super(text);
        initialize();
    }

    public static AppButton primary(String text) {
        AppButton button = new AppButton(text);
        button.setVariant(ButtonVariant.PRIMARY);
        return button;
    }

    public static AppButton secondary(String text) {
        AppButton button = new AppButton(text);
        button.setVariant(ButtonVariant.SECONDARY);
        return button;
    }

    public ButtonVariant getVariant() {
        return variant;
    }

    public void setVariant(ButtonVariant variant) {
        Objects.requireNonNull(variant, "variant");
        getStyleClass().remove(this.variant.cssClass());
        this.variant = variant;
        if (!getStyleClass().contains(variant.cssClass())) {
            getStyleClass().add(variant.cssClass());
        }
    }

    private void initialize() {
        getStyleClass().add("app-button");
        setVariant(ButtonVariant.SECONDARY);
    }
}
