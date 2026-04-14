package com.marcosmoreira.appdemo.core.ui.model;

public enum StatusTone {
    NEUTRAL("tone-neutral"),
    INFO("tone-info"),
    SUCCESS("tone-success"),
    WARNING("tone-warning"),
    DANGER("tone-danger");

    private final String cssClass;

    StatusTone(String cssClass) {
        this.cssClass = cssClass;
    }

    public String cssClass() {
        return cssClass;
    }
}
