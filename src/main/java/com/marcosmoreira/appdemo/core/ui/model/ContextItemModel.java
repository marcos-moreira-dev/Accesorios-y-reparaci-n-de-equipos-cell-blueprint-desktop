package com.marcosmoreira.appdemo.core.ui.model;

public record ContextItemModel(String label, String value, StatusTone tone) {

    public static ContextItemModel neutral(String label, String value) {
        return new ContextItemModel(label, value, StatusTone.NEUTRAL);
    }

    public static ContextItemModel info(String label, String value) {
        return new ContextItemModel(label, value, StatusTone.INFO);
    }

    public static ContextItemModel warning(String label, String value) {
        return new ContextItemModel(label, value, StatusTone.WARNING);
    }
}
