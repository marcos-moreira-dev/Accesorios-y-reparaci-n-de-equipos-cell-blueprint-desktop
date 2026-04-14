package com.marcosmoreira.appdemo.core.ui.components;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class AppModuleScaffold extends BorderPane {

    private final VBox topBox = new VBox(12);
    private final AppWorkspaceHost workspaceHost = new AppWorkspaceHost();
    private final HBox centerRow = new HBox(16);
    private Node summaryNode;

    private AppModuleScaffold() {
        getStyleClass().add("app-module-scaffold");
        setPadding(new Insets(24));

        centerRow.getStyleClass().add("app-module-center-row");
        HBox.setHgrow(workspaceHost, Priority.ALWAYS);
        centerRow.getChildren().add(workspaceHost);

        setTop(topBox);
        setCenter(centerRow);
    }

    public void setHeader(Node node) {
        topBox.getChildren().add(0, node);
    }

    public void setContextBar(Node node) {
        topBox.getChildren().add(node);
    }

    public void setFilters(Node node) {
        topBox.getChildren().add(node);
    }

    public void setSubmoduleStrip(Node node) {
        topBox.getChildren().add(node);
    }

    public void setContent(Node node) {
        workspaceHost.getChildren().setAll(node);
    }

    public void setSummary(Node node) {
        if (summaryNode != null) {
            centerRow.getChildren().remove(summaryNode);
        }
        summaryNode = node;
        if (node != null) {
            centerRow.getChildren().add(node);
        }
    }

    public void setFooter(Node node) {
        setBottom(node);
        BorderPane.setMargin(node, new Insets(16, 0, 0, 0));
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Node header;
        private Node contextBar;
        private Node filters;
        private Node submoduleStrip;
        private Node content;
        private Node summary;
        private Node footer;

        public Builder header(Node header) {
            this.header = header;
            return this;
        }

        public Builder contextBar(Node contextBar) {
            this.contextBar = contextBar;
            return this;
        }

        public Builder filters(Node filters) {
            this.filters = filters;
            return this;
        }

        public Builder submoduleStrip(Node submoduleStrip) {
            this.submoduleStrip = submoduleStrip;
            return this;
        }

        public Builder content(Node content) {
            this.content = content;
            return this;
        }

        public Builder summary(Node summary) {
            this.summary = summary;
            return this;
        }

        public Builder footer(Node footer) {
            this.footer = footer;
            return this;
        }

        public AppModuleScaffold build() {
            AppModuleScaffold scaffold = new AppModuleScaffold();
            if (header != null) scaffold.setHeader(header);
            if (contextBar != null) scaffold.setContextBar(contextBar);
            if (filters != null) scaffold.setFilters(filters);
            if (submoduleStrip != null) scaffold.setSubmoduleStrip(submoduleStrip);
            if (content != null) scaffold.setContent(content);
            if (summary != null) scaffold.setSummary(summary);
            if (footer != null) scaffold.setFooter(footer);
            return scaffold;
        }
    }
}
