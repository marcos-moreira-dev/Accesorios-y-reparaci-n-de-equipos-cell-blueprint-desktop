package com.marcosmoreira.appdemo.core.ui.components;

import com.marcosmoreira.appdemo.core.ui.model.KpiCardModel;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class AppKpiCard extends VBox {

    private final Label titleLabel = new Label();
    private final Label valueLabel = new Label();
    private final Label subtitleLabel = new Label();

    public AppKpiCard(KpiCardModel model) {
        super(4);
        getStyleClass().add("app-kpi-card");

        titleLabel.getStyleClass().add("app-kpi-title");
        valueLabel.getStyleClass().add("app-kpi-value");
        subtitleLabel.getStyleClass().add("app-kpi-subtitle");

        getChildren().addAll(titleLabel, valueLabel, subtitleLabel);
        setModel(model);
    }

    public void setModel(KpiCardModel model) {
        titleLabel.setText(model.title());
        valueLabel.setText(model.value());

        boolean hasSubtitle = model.subtitle() != null && !model.subtitle().isBlank();
        subtitleLabel.setText(hasSubtitle ? model.subtitle() : "");
        subtitleLabel.setManaged(hasSubtitle);
        subtitleLabel.setVisible(hasSubtitle);

        getStyleClass().removeIf(cssClass -> cssClass.startsWith("tone-"));
        getStyleClass().add(model.tone().cssClass());
    }
}
