package com.marcosmoreira.appdemo.core.ui.components;

import com.marcosmoreira.appdemo.core.ui.model.StatusBadgeModel;
import com.marcosmoreira.appdemo.core.ui.model.StatusTone;
import javafx.scene.control.Label;

public class AppStatusBadge extends Label {

    private StatusTone tone = StatusTone.NEUTRAL;

    public AppStatusBadge() {
        this(StatusBadgeModel.neutral("Estado"));
    }

    public AppStatusBadge(StatusBadgeModel model) {
        getStyleClass().add("app-status-badge");
        setModel(model);
    }

    public void setModel(StatusBadgeModel model) {
        setText(model.text());
        setTone(model.tone());
    }

    public void setTone(StatusTone tone) {
        getStyleClass().remove(this.tone.cssClass());
        this.tone = tone == null ? StatusTone.NEUTRAL : tone;
        if (!getStyleClass().contains(this.tone.cssClass())) {
            getStyleClass().add(this.tone.cssClass());
        }
    }
}
