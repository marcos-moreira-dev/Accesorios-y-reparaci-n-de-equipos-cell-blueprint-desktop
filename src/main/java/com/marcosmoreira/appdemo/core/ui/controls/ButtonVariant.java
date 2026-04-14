package com.marcosmoreira.appdemo.core.ui.controls;

public enum ButtonVariant {
    PRIMARY("variant-primary"),
    SECONDARY("variant-secondary"),
    GHOST("variant-ghost"),
    DANGER("variant-danger"),
    TOOLBAR("variant-toolbar"),
    ICON("variant-icon");

    private final String cssClass;

    ButtonVariant(String cssClass) {
        this.cssClass = cssClass;
    }

    public String cssClass() {
        return cssClass;
    }
}
