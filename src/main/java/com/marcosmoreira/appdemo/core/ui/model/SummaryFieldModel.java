package com.marcosmoreira.appdemo.core.ui.model;

public record SummaryFieldModel(String label, String value, boolean highlighted) {

    public static SummaryFieldModel of(String label, String value) {
        return new SummaryFieldModel(label, value, false);
    }

    public static SummaryFieldModel highlighted(String label, String value) {
        return new SummaryFieldModel(label, value, true);
    }
}
