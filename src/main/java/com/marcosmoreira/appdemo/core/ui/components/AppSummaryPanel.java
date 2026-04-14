package com.marcosmoreira.appdemo.core.ui.components;

import com.marcosmoreira.appdemo.core.ui.model.SummaryFieldModel;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class AppSummaryPanel extends VBox {

    private final Label titleLabel = new Label();
    private final VBox fieldsBox = new VBox(8);
    private final HBox actionsBox = new HBox(8);

    public AppSummaryPanel(String title) {
        super(12);
        getStyleClass().add("app-summary-panel");
        setPrefWidth(320);
        setMinWidth(280);

        titleLabel.getStyleClass().add("app-summary-title");
        fieldsBox.getStyleClass().add("app-summary-fields");
        actionsBox.getStyleClass().add("app-summary-actions");

        titleLabel.setText(title == null ? "Resumen" : title);
        getChildren().addAll(titleLabel, fieldsBox, actionsBox);
    }

    public void addField(SummaryFieldModel field) {
        VBox fieldBox = new VBox(2);
        fieldBox.getStyleClass().add("app-summary-field-box");

        Label label = new Label(field.label());
        label.getStyleClass().add("app-summary-field-label");

        Label value = new Label(field.value());
        value.getStyleClass().add("app-summary-field-value");
        if (field.highlighted()) {
            value.getStyleClass().add("is-highlighted");
        }

        fieldBox.getChildren().addAll(label, value);
        fieldsBox.getChildren().add(fieldBox);
    }

    public void addAction(Node action) {
        actionsBox.getChildren().add(action);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String title = "Resumen";
        private final java.util.List<SummaryFieldModel> fields = new java.util.ArrayList<>();
        private final java.util.List<Node> actions = new java.util.ArrayList<>();

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder field(String label, String value) {
            fields.add(SummaryFieldModel.of(label, value));
            return this;
        }

        public Builder highlightedField(String label, String value) {
            fields.add(SummaryFieldModel.highlighted(label, value));
            return this;
        }

        public Builder action(Node action) {
            actions.add(action);
            return this;
        }

        public AppSummaryPanel build() {
            AppSummaryPanel panel = new AppSummaryPanel(title);
            fields.forEach(panel::addField);
            actions.forEach(panel::addAction);
            return panel;
        }
    }
}
