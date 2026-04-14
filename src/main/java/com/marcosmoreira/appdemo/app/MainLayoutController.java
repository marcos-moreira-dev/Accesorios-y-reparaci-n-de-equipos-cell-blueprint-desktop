package com.marcosmoreira.appdemo.app;

import com.marcosmoreira.appdemo.app.navigation.ModuleDescriptor;
import com.marcosmoreira.appdemo.app.navigation.ModuleGroup;
import com.marcosmoreira.appdemo.app.navigation.ModuleId;
import com.marcosmoreira.appdemo.app.navigation.ModuleNavigator;
import com.marcosmoreira.appdemo.app.navigation.ModuleRegistry;
import com.marcosmoreira.appdemo.core.ui.util.AppIcon;
import com.marcosmoreira.appdemo.core.util.DateTimeFormatters;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class MainLayoutController {

    @FXML
    private VBox sidebarSectionsContainer;

    @FXML
    private Label moduleTitleLabel;

    @FXML
    private Label moduleSubtitleLabel;

    @FXML
    private Label currentSucursalLabel;

    @FXML
    private Label currentUserLabel;

    @FXML
    private Label demoModeLabel;

    @FXML
    private StackPane contentHost;

    @FXML
    private Label statusMessageLabel;

    @FXML
    private Label seededAtLabel;

    private final Map<ModuleId, Button> navButtons = new EnumMap<>(ModuleId.class);

    private AppContext context;
    private ModuleNavigator navigator;

    public void initialize() {
        context = App.getContext();
        navigator = new ModuleNavigator(context, contentHost);
        context.navigationService().bind(navigator);

        bindSession();
        bindShellState();
        buildSidebar();
        refreshSeedStatus();
        context.navigationService().navigateTo(context.shellState().getActiveModuleId());
    }

    /**
     * Inicializa los servicios profesionales después de que la escena esté disponible.
     * Debe llamarse explícitamente desde fuera después de setScene().
     */
    public void initializeProfessionalServices() {
        App.setupProfessionalServices(
                (javafx.stage.Stage) contentHost.getScene().getWindow(),
                contentHost.getScene()
        );
    }

    private void bindSession() {
        currentSucursalLabel.textProperty().bind(context.demoSession().currentSucursalProperty());
        currentUserLabel.textProperty().bind(context.demoSession().currentUserProperty());
        demoModeLabel.textProperty().bind(context.demoSession().modeLabelProperty());
    }

    private void bindShellState() {
        moduleTitleLabel.textProperty().bind(context.shellState().titleProperty());
        moduleSubtitleLabel.textProperty().bind(context.shellState().subtitleProperty());
        statusMessageLabel.textProperty().bind(context.shellState().statusMessageProperty());
        seededAtLabel.textProperty().bind(context.shellState().statusDetailProperty());

        context.shellState().activeModuleIdProperty().addListener((obs, oldValue, newValue) -> refreshActiveButton(newValue));
    }

    private void buildSidebar() {
        sidebarSectionsContainer.getChildren().clear();
        navButtons.clear();

        for (ModuleGroup group : ModuleRegistry.groups()) {
            List<ModuleDescriptor> descriptors = ModuleRegistry.byGroup(group);
            if (descriptors.isEmpty()) {
                continue;
            }

            Label sectionLabel = new Label(group.displayName());
            sectionLabel.getStyleClass().add("sidebar-group-label");

            VBox buttonsBox = new VBox(4);
            buttonsBox.getStyleClass().add("sidebar-group-box");

            for (ModuleDescriptor descriptor : descriptors) {
                Button button = new Button();
                button.setMaxWidth(Double.MAX_VALUE);
                button.getStyleClass().add("sidebar-button");
                button.setAlignment(Pos.CENTER_LEFT);

                Node icon = AppIcon.svg(descriptor.id().name());
                icon.getStyleClass().add("sidebar-icon");

                Label textLabel = new Label(descriptor.displayName());
                textLabel.getStyleClass().add("sidebar-button-text");

                HBox contentBox = new HBox(10, icon, textLabel);
                contentBox.setAlignment(Pos.CENTER_LEFT);
                contentBox.setPadding(new Insets(0, 0, 0, 4));

                button.setGraphic(contentBox);
                button.setOnAction(event -> context.navigationService().navigateTo(descriptor.id()));

                navButtons.put(descriptor.id(), button);
                buttonsBox.getChildren().add(button);
            }

            sidebarSectionsContainer.getChildren().addAll(sectionLabel, buttonsBox);
        }
    }

    private void refreshActiveButton(ModuleId activeModuleId) {
        navButtons.values().forEach(button -> button.getStyleClass().remove("active"));

        Button activeButton = navButtons.get(activeModuleId);
        if (activeButton != null && !activeButton.getStyleClass().contains("active")) {
            activeButton.getStyleClass().add("active");
        }
    }

    private void refreshSeedStatus() {
        context.shellState().setStatusDetail("Seeds cargadas: " + DateTimeFormatters.formatInstant(context.demoStore().getSeededAt()));
        ModuleDescriptor descriptor = ModuleRegistry.get(context.shellState().getActiveModuleId());
        context.shellState().setTitle(descriptor.displayName());
        context.shellState().setSubtitle(descriptor.shortDescription());
    }
}
