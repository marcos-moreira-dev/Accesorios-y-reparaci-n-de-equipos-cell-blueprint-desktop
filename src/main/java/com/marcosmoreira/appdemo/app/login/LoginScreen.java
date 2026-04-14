package com.marcosmoreira.appdemo.app.login;

import com.marcosmoreira.appdemo.app.AppContext;
import com.marcosmoreira.appdemo.app.session.DemoSession;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import com.marcosmoreira.appdemo.core.ui.controls.AppComboBox;
import com.marcosmoreira.appdemo.core.ui.controls.AppPasswordField;
import com.marcosmoreira.appdemo.core.ui.controls.AppTextField;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Objects;

public class LoginScreen {

    private final Stage stage;
    private final AppContext context;

    public LoginScreen(Stage stage, AppContext context) {
        this.stage = stage;
        this.context = context;
    }

    public void show() {
        stage.setTitle("AppDemo - Inicio de sesion demo");
        stage.setMinWidth(480);
        stage.setMinHeight(580);
        stage.setResizable(false);

        // Configurar icono de la aplicación
        Image appIcon = new Image(Objects.requireNonNull(
                getClass().getResourceAsStream("/icons/app-icon.png")));
        stage.getIcons().add(appIcon);

        stage.setScene(buildScene());
        stage.show();
    }

    private Scene buildScene() {
        VBox root = new VBox(0);
        root.setAlignment(Pos.CENTER);
        root.getStyleClass().add("login-root");

        VBox headerBox = new VBox(8);
        headerBox.setAlignment(Pos.CENTER);
        headerBox.setPadding(new Insets(40, 40, 20, 40));

        Label brandLabel = new Label("AppDemo");
        brandLabel.getStyleClass().add("login-brand");

        Label subtitleLabel = new Label("Demo Desktop JavaFX");
        subtitleLabel.getStyleClass().add("login-subtitle");

        headerBox.getChildren().addAll(brandLabel, subtitleLabel);

        VBox formBox = new VBox(14);
        formBox.setAlignment(Pos.CENTER);
        formBox.setPadding(new Insets(10, 40, 20, 40));
        formBox.setMinWidth(340);

        Label credentialsLabel = new Label("Credenciales demo: admin / demo123");
        credentialsLabel.getStyleClass().add("login-credentials");

        HBox userRow = new HBox(10);
        userRow.setAlignment(Pos.CENTER_LEFT);
        Label userLabel = new Label("Usuario:");
        userLabel.getStyleClass().add("login-field-label");
        AppTextField usernameField = new AppTextField();
        usernameField.setPromptText("Usuario");
        usernameField.setText("admin");
        usernameField.getStyleClass().add("login-field");
        HBox.setHgrow(usernameField, javafx.scene.layout.Priority.ALWAYS);
        userRow.getChildren().addAll(userLabel, usernameField);

        HBox passRow = new HBox(10);
        passRow.setAlignment(Pos.CENTER_LEFT);
        Label passLabel = new Label("Clave:");
        passLabel.getStyleClass().add("login-field-label");
        AppPasswordField passwordField = new AppPasswordField();
        passwordField.setPromptText("Contrasena");
        passwordField.setText("demo123");
        passwordField.getStyleClass().add("login-field");
        HBox.setHgrow(passwordField, javafx.scene.layout.Priority.ALWAYS);
        passRow.getChildren().addAll(passLabel, passwordField);

        AppComboBox<String> sucursalCombo = new AppComboBox<>();
        sucursalCombo.getItems().addAll("Matriz Centro", "Norte Mall", "Sur Express");
        sucursalCombo.setValue("Matriz Centro");
        sucursalCombo.getStyleClass().add("login-field");
        sucursalCombo.setMinWidth(340);

        formBox.getChildren().addAll(credentialsLabel, userRow, passRow, sucursalCombo);

        VBox buttonsBox = new VBox(10);
        buttonsBox.setAlignment(Pos.CENTER);
        buttonsBox.setPadding(new Insets(0, 40, 10, 40));

        javafx.scene.control.Button loginButton = new javafx.scene.control.Button("Ingresar al demo");
        loginButton.getStyleClass().add("login-button");
        loginButton.setMinWidth(340);
        loginButton.setOnAction(e -> handleLogin(usernameField.getText(), passwordField.getText(), sucursalCombo.getValue()));

        buttonsBox.getChildren().addAll(loginButton);

        Label footerLabel = new Label("Modo demostracion - datos en memoria, sin persistencia externa");
        footerLabel.getStyleClass().add("login-footer");
        footerLabel.setPadding(new Insets(10, 40, 30, 40));

        root.getChildren().addAll(headerBox, formBox, buttonsBox, footerLabel);

        Scene scene = new Scene(root, 480, 580);
        scene.getStylesheets().addAll(
                getClass().getResource("/css/tokens.css").toExternalForm(),
                getClass().getResource("/css/theme-light.css").toExternalForm(),
                getClass().getResource("/css/base.css").toExternalForm(),
                getClass().getResource("/css/controls.css").toExternalForm(),
                getClass().getResource("/css/shell.css").toExternalForm()
        );
        return scene;
    }

    private void handleLogin(String username, String password, String sucursal) {
        DemoCredentials creds = DemoCredentials.find(username, password);
        if (creds == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Credenciales invalidas");
            alert.setHeaderText("Usuario o contrasena incorrectos");
            alert.setContentText("Use las credenciales demo o entre sin login.");
            alert.showAndWait();
            return;
        }

        DemoSession session = context.demoSession();
        session.setCurrentUser(creds.username());
        session.setCurrentSucursal(creds.sucursal());
        session.setModeLabel("DEMO ACTIVA");

        context.shellState().setStatusDetail("Usuario: " + creds.username() + " | Rol: " + creds.role());

        transitionToMainLayout();
    }

    private void transitionToMainLayout() {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                    getClass().getResource("/fxml/app/MainLayout.fxml"));
            javafx.scene.Parent root = loader.load();

            Scene scene = new Scene(root, 1440, 900);
            scene.getStylesheets().addAll(
                    getClass().getResource("/css/tokens.css").toExternalForm(),
                    getClass().getResource("/css/theme-light.css").toExternalForm(),
                    getClass().getResource("/css/base.css").toExternalForm(),
                    getClass().getResource("/css/controls.css").toExternalForm(),
                    getClass().getResource("/css/shell.css").toExternalForm(),
                    getClass().getResource("/css/components.css").toExternalForm(),
                    getClass().getResource("/css/tables.css").toExternalForm()
            );

            stage.setTitle("AppDemo Demo Desktop");
            stage.setMinWidth(1180);
            stage.setMinHeight(760);
            stage.setResizable(true);
            stage.setScene(scene);
            stage.setMaximized(true);

            com.marcosmoreira.appdemo.app.MainLayoutController controller = loader.getController();
            controller.initializeProfessionalServices();
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("No se pudo cargar el layout principal");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }
}
