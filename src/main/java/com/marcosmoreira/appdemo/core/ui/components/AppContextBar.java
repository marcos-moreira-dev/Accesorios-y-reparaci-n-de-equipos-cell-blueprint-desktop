package com.marcosmoreira.appdemo.core.ui.components;

import com.marcosmoreira.appdemo.core.ui.model.ContextItemModel;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class AppContextBar extends HBox {

    public AppContextBar() {
        super(16);
        setAlignment(Pos.CENTER_LEFT);
        getStyleClass().add("app-context-bar");
    }

    public void addItem(ContextItemModel item) {
        VBox box = new VBox(2);
        box.getStyleClass().add("app-context-item");

        Label label = new Label(item.label());
        label.getStyleClass().add("app-context-label");

        Label value = new Label(item.value());
        value.getStyleClass().addAll("app-context-value", item.tone().cssClass());

        box.getChildren().addAll(label, value);
        getChildren().add(box);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final java.util.List<ContextItemModel> items = new java.util.ArrayList<>();

        public Builder item(String label, String value) {
            items.add(ContextItemModel.neutral(label, value));
            return this;
        }

        public Builder item(ContextItemModel item) {
            items.add(item);
            return this;
        }

        public AppContextBar build() {
            AppContextBar bar = new AppContextBar();
            items.forEach(bar::addItem);
            return bar;
        }
    }
}
