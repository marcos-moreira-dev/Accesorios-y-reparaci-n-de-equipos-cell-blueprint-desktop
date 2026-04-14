package com.marcosmoreira.appdemo.core.ui.components;

import javafx.animation.RotateTransition;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Arc;
import javafx.util.Duration;

/**
 * Indicador de carga animado (spinner) que se muestra durante operaciones asíncronas.
 * Reemplaza la sensación de "app congelada" con feedback visual claro.
 *
 * <p>Ejemplo de uso:</p>
 * <pre>
 * AppLoadingSpinner spinner = new AppLoadingSpinner("Cargando casos...");
 * contentHost.getChildren().setAll(spinner);
 * // después de cargar:
 * contentHost.getChildren().setAll(mainContent);
 * </pre>
 */
public class AppLoadingSpinner extends VBox {

    private static final double SIZE = 40;
    private static final Duration ROTATION_DURATION = Duration.seconds(1.2);

    private final StackPane spinnerContainer;
    private final Label messageLabel;
    private final RotateTransition rotation;

    /**
     * Crea un spinner de carga sin mensaje.
     */
    public AppLoadingSpinner() {
        this(null);
    }

    /**
     * Crea un spinner de carga con mensaje opcional.
     *
     * @param message el mensaje a mostrar debajo del spinner, o null
     */
    public AppLoadingSpinner(String message) {
        super(16);
        setAlignment(Pos.CENTER);
        getStyleClass().add("app-loading-spinner");

        spinnerContainer = new StackPane();
        spinnerContainer.setPrefSize(SIZE, SIZE);

        Circle bgCircle = new Circle(SIZE / 2 - 4);
        bgCircle.getStyleClass().add("spinner-bg");

        Arc arc = new Arc(SIZE / 2, SIZE / 2, SIZE / 2 - 4, SIZE / 2 - 4, 0, 270);
        arc.getStyleClass().add("spinner-arc");

        spinnerContainer.getChildren().addAll(bgCircle, arc);

        rotation = new RotateTransition(ROTATION_DURATION, spinnerContainer);
        rotation.setByAngle(360);
        rotation.setCycleCount(RotateTransition.INDEFINITE);
        rotation.play();

        messageLabel = new Label(message != null ? message : "Cargando...");
        messageLabel.getStyleClass().add("spinner-message");

        getChildren().addAll(spinnerContainer, messageLabel);
    }

    /**
     * Actualiza el mensaje del spinner.
     *
     * @param message el nuevo mensaje
     */
    public void setMessage(String message) {
        messageLabel.setText(message != null ? message : "Cargando...");
    }

    /**
     * Detiene la animación del spinner.
     */
    public void stop() {
        rotation.stop();
    }

    /**
     * Inicia la animación del spinner.
     */
    public void start() {
        rotation.play();
    }
}
