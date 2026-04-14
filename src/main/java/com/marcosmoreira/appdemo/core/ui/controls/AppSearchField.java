package com.marcosmoreira.appdemo.core.ui.controls;

public class AppSearchField extends AppTextField {

    public AppSearchField() {
        this("Buscar...");
    }

    public AppSearchField(String promptText) {
        super();
        setPromptText(promptText);
        getStyleClass().add("app-search-field");
    }
}
