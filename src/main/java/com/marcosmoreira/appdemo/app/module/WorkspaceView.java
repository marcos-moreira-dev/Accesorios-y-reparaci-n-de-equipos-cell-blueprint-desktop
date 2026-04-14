package com.marcosmoreira.appdemo.app.module;

import javafx.scene.Node;

public interface WorkspaceView {

    Node buildContent();

    default Node buildFilters() {
        return null;
    }

    default Node buildSummary() {
        return null;
    }

    default Node buildFooter() {
        return null;
    }

    default Node buildSubmoduleStrip() {
        return null;
    }

    default void onActivate() {
    }

    default void onDeactivate() {
    }
}
