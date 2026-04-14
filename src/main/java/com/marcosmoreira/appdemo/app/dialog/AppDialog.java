package com.marcosmoreira.appdemo.app.dialog;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.util.Optional;
import java.util.function.Consumer;

/**
 * Diálogo modal profesional que reemplaza los Alert nativos de JavaFX.
 * Se integra con el design system de la aplicación y proporciona
 * una experiencia visual consistente.
 *
 * <p>Ejemplo de uso:</p>
 * <pre>
 * AppDialog.confirm(stage, "¿Eliminar caso?", "Esta acción no se puede deshacer.")
 *     .ifPresent(confirmed -> {
 *         if (confirmed) {
 *             // eliminar caso
 *         }
 *     });
 * </pre>
 */
public class AppDialog {

    private final Stage dialog;
    private final VBox root;
    private boolean result = false;
    private String inputValue = "";

    private AppDialog(Stage owner) {
        this.dialog = new Stage();
        this.dialog.initOwner(owner);
        this.dialog.initModality(Modality.APPLICATION_MODAL);
        this.dialog.initStyle(StageStyle.DECORATED);

        this.root = new VBox(0);
        this.root.getStyleClass().add("app-dialog-root");
    }

    /**
     * Muestra un diálogo de confirmación.
     *
     * @param owner la ventana propietaria
     * @param title el título del diálogo
     * @param message el mensaje a mostrar
     * @return Optional con true si se confirmó, false si se canceló
     */
    public static Optional<Boolean> confirm(Stage owner, String title, String message) {
        AppDialog dialog = new AppDialog(owner);
        dialog.buildConfirm(title, message);
        dialog.dialog.showAndWait();
        return dialog.result ? Optional.of(true) : Optional.empty();
    }

    /**
     * Muestra un diálogo de información.
     *
     * @param owner la ventana propietaria
     * @param title el título del diálogo
     * @param message el mensaje a mostrar
     */
    public static void info(Stage owner, String title, String message) {
        AppDialog dialog = new AppDialog(owner);
        dialog.buildInfo(title, message);
        dialog.dialog.showAndWait();
    }

    /**
     * Muestra un diálogo de advertencia.
     *
     * @param owner la ventana propietaria
     * @param title el título del diálogo
     * @param message el mensaje a mostrar
     */
    public static void warning(Stage owner, String title, String message) {
        AppDialog dialog = new AppDialog(owner);
        dialog.buildWarning(title, message);
        dialog.dialog.showAndWait();
    }

    /**
     * Muestra un diálogo de error.
     *
     * @param owner la ventana propietaria
     * @param title el título del diálogo
     * @param message el mensaje a mostrar
     */
    public static void error(Stage owner, String title, String message) {
        AppDialog dialog = new AppDialog(owner);
        dialog.buildError(title, message);
        dialog.dialog.showAndWait();
    }

    /**
     * Muestra un diálogo de entrada de texto.
     *
     * @param owner la ventana propietaria
     * @param title el título del diálogo
     * @param message el mensaje a mostrar
     * @param defaultValue el valor por defecto del campo
     * @return Optional con el texto ingresado, o vacío si se canceló
     */
    public static Optional<String> input(Stage owner, String title, String message, String defaultValue) {
        AppDialog dialog = new AppDialog(owner);
        dialog.buildInput(title, message, defaultValue);
        dialog.dialog.showAndWait();
        return dialog.result ? Optional.of(dialog.inputValue) : Optional.empty();
    }

    private void buildConfirm(String title, String message) {
        buildHeader(title);
        buildMessage(message);
        buildButtons(
            createButton("Sí", true, "variant-primary"),
            createButton("No", false, "variant-secondary")
        );
    }

    private void buildInfo(String title, String message) {
        buildHeader(title);
        buildMessage(message);
        buildButtons(createButton("Aceptar", true, "variant-primary"));
    }

    private void buildWarning(String title, String message) {
        buildHeader(title);
        buildMessage(message);
        buildButtons(createButton("Entendido", true, "variant-primary"));
    }

    private void buildError(String title, String message) {
        buildHeader(title);
        buildMessage(message);
        buildButtons(createButton("Aceptar", true, "variant-danger"));
    }

    private void buildInput(String title, String message, String defaultValue) {
        buildHeader(title);
        buildMessage(message);

        TextField inputField = new TextField(defaultValue);
        inputField.getStyleClass().add("app-text-field");
        inputField.setPrefWidth(300);
        inputField.setOnAction(e -> {
            inputValue = inputField.getText();
            result = true;
            dialog.close();
        });

        VBox inputBox = new VBox(8, inputField);
        inputBox.setPadding(new Insets(0, 24, 16, 24));
        root.getChildren().add(inputBox);

        buildButtons(
            createButton("Aceptar", true, "variant-primary"),
            createButton("Cancelar", false, "variant-secondary")
        );

        inputField.requestFocus();
    }

    private void buildHeader(String title) {
        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("app-dialog-title");

        HBox headerBox = new HBox(titleLabel);
        headerBox.setPadding(new Insets(20, 24, 16, 24));
        headerBox.getStyleClass().add("app-dialog-header");

        root.getChildren().add(headerBox);
    }

    private void buildMessage(String message) {
        Label messageLabel = new Label(message);
        messageLabel.getStyleClass().add("app-dialog-message");
        messageLabel.setWrapText(true);
        messageLabel.setPrefWidth(360);

        VBox messageBox = new VBox(messageLabel);
        messageBox.setPadding(new Insets(0, 24, 16, 24));

        root.getChildren().add(messageBox);
    }

    private void buildButtons(Button... buttons) {
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        buttonBox.setPadding(new Insets(16, 24, 20, 24));
        buttonBox.getStyleClass().add("app-dialog-footer");

        for (Button button : buttons) {
            buttonBox.getChildren().add(button);
        }

        root.getChildren().add(buttonBox);
    }

    private Button createButton(String text, boolean isConfirm, String variant) {
        Button button = new Button(text);
        button.getStyleClass().addAll("app-button", variant);
        button.setOnAction(e -> {
            result = isConfirm;
            dialog.close();
        });
        return button;
    }

    /**
     * Muestra un diálogo con contenido personalizado.
     *
     * @param owner la ventana propietaria
     * @param title el título del diálogo
     * @param content el nodo de contenido personalizado
     * @param onConfirm acción a ejecutar al confirmar
     */
    public static void custom(Stage owner, String title, Node content, Runnable onConfirm) {
        AppDialog dialog = new AppDialog(owner);
        dialog.buildHeader(title);

        VBox contentBox = new VBox(content);
        contentBox.setPadding(new Insets(0, 24, 16, 24));
        dialog.root.getChildren().add(contentBox);

        dialog.buildButtons(
            dialog.createButton("Aceptar", true, "variant-primary"),
            dialog.createButton("Cancelar", false, "variant-secondary")
        );

        dialog.dialog.setScene(new javafx.scene.Scene(dialog.root));
        dialog.dialog.showAndWait();
    }
}
