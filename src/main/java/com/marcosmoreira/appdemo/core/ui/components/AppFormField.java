package com.marcosmoreira.appdemo.core.ui.components;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class AppFormField extends VBox {

    private final Label label = new Label();
    private final StackPane controlHost = new StackPane();
    private final Label helper = new Label();
    private final Label error = new Label();

    public AppFormField() {
        this("");
    }

    public AppFormField(String labelText) {
        super(4);
        getStyleClass().add("app-form-field");

        label.getStyleClass().add("app-form-label");
        controlHost.getStyleClass().add("app-form-control-host");
        helper.getStyleClass().add("app-form-helper");
        error.getStyleClass().add("app-form-error");

        helper.setManaged(false);
        helper.setVisible(false);
        error.setManaged(false);
        error.setVisible(false);

        getChildren().addAll(label, controlHost, helper, error);
        setLabelText(labelText);
    }

    public void setLabelText(String text) {
        label.setText(text == null ? "" : text);
    }

    public void setContent(Node node) {
        controlHost.getChildren().setAll(node);
    }

    public void setHelperText(String text) {
        boolean visible = text != null && !text.isBlank();
        helper.setText(visible ? text : "");
        helper.setManaged(visible);
        helper.setVisible(visible);
    }

    public void setErrorText(String text) {
        boolean visible = text != null && !text.isBlank();
        error.setText(visible ? text : "");
        error.setManaged(visible);
        error.setVisible(visible);
    }
}
