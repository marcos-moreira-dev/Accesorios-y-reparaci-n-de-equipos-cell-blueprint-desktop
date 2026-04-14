package com.marcosmoreira.appdemo.app.toast;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * Servicio centralizado para mostrar notificaciones toast flotantes.
 * Reemplaza el sistema básico de statusBarService con notificaciones visuales
 * que aparecen en la esquina superior derecha de la ventana.
 *
 * <p>Uso típico:</p>
 * <pre>
 * ToastService toast = new ToastService(primaryStage);
 * toast.show("Caso guardado exitosamente", ToastType.SUCCESS);
 * </pre>
 */
public class ToastService {

    private static final int MAX_TOASTS = 3;
    private static final Duration SHOW_DURATION = Duration.seconds(3);
    private static final Duration FADE_DURATION = Duration.millis(300);

    private final Stage ownerStage;
    private final VBox toastContainer;

    /**
     * Crea un nuevo servicio de toast asociado a la ventana principal.
     *
     * @param ownerStage la ventana propietaria donde se mostrarán los toasts
     */
    public ToastService(Stage ownerStage) {
        this.ownerStage = ownerStage;
        this.toastContainer = new VBox(8);
        this.toastContainer.setAlignment(Pos.TOP_RIGHT);
        this.toastContainer.setTranslateX(-16);
        this.toastContainer.setTranslateY(16);
        this.toastContainer.setPickOnBounds(false);
    }

    /**
     * Muestra una notificación toast con el mensaje y tipo especificados.
     *
     * @param message el mensaje a mostrar
     * @param type el tipo de notificación (INFO, SUCCESS, WARNING, ERROR)
     */
    public void show(String message, ToastType type) {
        show(message, type, SHOW_DURATION);
    }

    /**
     * Muestra una notificación toast con duración personalizada.
     *
     * @param message el mensaje a mostrar
     * @param type el tipo de notificación
     * @param duration duración de visualización
     */
    public void show(String message, ToastType type, Duration duration) {
        HBox toast = createToast(message, type);

        if (toastContainer.getChildren().size() >= MAX_TOASTS) {
            toastContainer.getChildren().remove(0);
        }

        toastContainer.getChildren().add(toast);

        if (toastContainer.getParent() == null && ownerStage.getScene() != null) {
            ownerStage.getScene().getRoot().lookup(".toast-overlay");
            addToScene();
        }

        FadeTransition fadeIn = new FadeTransition(FADE_DURATION, toast);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);

        PauseTransition show = new PauseTransition(duration);

        FadeTransition fadeOut = new FadeTransition(FADE_DURATION, toast);
        fadeOut.setFromValue(1);
        fadeOut.setToValue(0);
        fadeOut.setOnFinished(e -> toastContainer.getChildren().remove(toast));

        SequentialTransition sequence = new SequentialTransition(fadeIn, show, fadeOut);
        sequence.play();
    }

    /**
     * Muestra una notificación informativa.
     *
     * @param message el mensaje a mostrar
     */
    public void info(String message) {
        show(message, ToastType.INFO);
    }

    /**
     * Muestra una notificación de éxito.
     *
     * @param message el mensaje a mostrar
     */
    public void success(String message) {
        show(message, ToastType.SUCCESS);
    }

    /**
     * Muestra una notificación de advertencia.
     *
     * @param message el mensaje a mostrar
     */
    public void warning(String message) {
        show(message, ToastType.WARNING);
    }

    /**
     * Muestra una notificación de error.
     *
     * @param message el mensaje a mostrar
     */
    public void error(String message) {
        show(message, ToastType.ERROR);
    }

    private HBox createToast(String message, ToastType type) {
        HBox toast = new HBox(10);
        toast.getStyleClass().addAll("app-toast", "toast-" + type.name().toLowerCase());
        toast.setAlignment(Pos.CENTER_LEFT);
        toast.setPrefWidth(320);
        toast.setPadding(new javafx.geometry.Insets(12, 16, 12, 16));

        Label icon = new Label(getIcon(type));
        icon.getStyleClass().add("toast-icon");

        Label text = new Label(message);
        text.getStyleClass().add("toast-text");
        text.setWrapText(true);
        HBox.setHgrow(text, Priority.ALWAYS);

        toast.getChildren().addAll(icon, text);
        return toast;
    }

    private String getIcon(ToastType type) {
        return switch (type) {
            case INFO -> "ℹ";
            case SUCCESS -> "✓";
            case WARNING -> "⚠";
            case ERROR -> "✕";
        };
    }

    private void addToScene() {
        if (ownerStage.getScene() != null) {
            javafx.scene.Parent root = ownerStage.getScene().getRoot();
            if (root instanceof javafx.scene.layout.Pane pane) {
                if (!pane.getChildren().contains(toastContainer)) {
                    toastContainer.getStyleClass().add("toast-overlay");
                    pane.getChildren().add(toastContainer);
                    if (pane instanceof javafx.scene.layout.StackPane stackPane) {
                        stackPane.setAlignment(toastContainer, Pos.TOP_RIGHT);
                    }
                }
            }
        }
    }
}
