package com.marcosmoreira.appdemo.core.ui.model;

public record KpiCardModel(String title, String value, String subtitle, StatusTone tone) {

    public KpiCardModel {
        if (tone == null) {
            tone = StatusTone.NEUTRAL;
        }
    }
}
