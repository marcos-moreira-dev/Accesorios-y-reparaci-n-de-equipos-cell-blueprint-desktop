package com.marcosmoreira.appdemo.core.ui.model;

public record StatusBadgeModel(String text, StatusTone tone) {

    public static StatusBadgeModel neutral(String text) {
        return new StatusBadgeModel(text, StatusTone.NEUTRAL);
    }

    public static StatusBadgeModel info(String text) {
        return new StatusBadgeModel(text, StatusTone.INFO);
    }

    public static StatusBadgeModel success(String text) {
        return new StatusBadgeModel(text, StatusTone.SUCCESS);
    }

    public static StatusBadgeModel warning(String text) {
        return new StatusBadgeModel(text, StatusTone.WARNING);
    }

    public static StatusBadgeModel danger(String text) {
        return new StatusBadgeModel(text, StatusTone.DANGER);
    }
}
