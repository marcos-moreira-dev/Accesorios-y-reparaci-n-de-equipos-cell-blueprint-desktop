package com.marcosmoreira.appdemo.core.ui.animation;

import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.Node;
import javafx.util.Duration;

/**
 * Utilidad para animaciones y transiciones suaves en la interfaz.
 * Proporciona efectos visuales profesionales para cambios de estado y navegación.
 */
public final class AppAnimations {

    private static final Duration FADE_DURATION = Duration.millis(200);
    private static final Duration SLIDE_DURATION = Duration.millis(250);

    private AppAnimations() {}

    /**
     * Aplica una transición de fade-in a un nodo.
     *
     * @param node el nodo a animar
     * @return FadeTransition configurada
     */
    public static FadeTransition fadeIn(Node node) {
        node.setOpacity(0);
        FadeTransition fade = new FadeTransition(FADE_DURATION, node);
        fade.setFromValue(0);
        fade.setToValue(1);
        return fade;
    }

    /**
     * Aplica una transición de fade-out a un nodo.
     *
     * @param node el nodo a animar
     * @return FadeTransition configurada
     */
    public static FadeTransition fadeOut(Node node) {
        FadeTransition fade = new FadeTransition(FADE_DURATION, node);
        fade.setFromValue(1);
        fade.setToValue(0);
        return fade;
    }

    /**
     * Aplica una transición de slide-in desde la derecha.
     *
     * @param node el nodo a animar
     * @return TranslateTransition configurada
     */
    public static TranslateTransition slideInRight(Node node) {
        node.setTranslateX(50);
        node.setOpacity(0);
        TranslateTransition slide = new TranslateTransition(SLIDE_DURATION, node);
        slide.setFromX(50);
        slide.setToX(0);
        slide.setOnFinished(e -> node.setOpacity(1));
        return slide;
    }

    /**
     * Aplica una transición de slide-in desde abajo.
     *
     * @param node el nodo a animar
     * @return TranslateTransition configurada
     */
    public static TranslateTransition slideInUp(Node node) {
        node.setTranslateY(30);
        node.setOpacity(0);
        TranslateTransition slide = new TranslateTransition(SLIDE_DURATION, node);
        slide.setFromY(30);
        slide.setToY(0);
        slide.setOnFinished(e -> node.setOpacity(1));
        return slide;
    }

    /**
     * Aplica una animación de pulso suave a un nodo.
     *
     * @param node el nodo a animar
     * @return FadeTransition configurada para pulso
     */
    public static FadeTransition pulse(Node node) {
        FadeTransition pulse = new FadeTransition(Duration.millis(400), node);
        pulse.setFromValue(1);
        pulse.setToValue(0.7);
        pulse.setAutoReverse(true);
        pulse.setCycleCount(2);
        return pulse;
    }

    /**
     * Aplica una transición de cambio de módulo con fade y slide.
     *
     * @param oldNode el nodo saliente
     * @param newNode el nodo entrante
     * @param onComplete acción a ejecutar al completar la transición
     */
    public static void transitionModule(Node oldNode, Node newNode, Runnable onComplete) {
        FadeTransition fadeOut = fadeOut(oldNode);
        fadeOut.setOnFinished(e -> {
            oldNode.setVisible(false);
            newNode.setOpacity(0);
            if (newNode.getParent() instanceof javafx.scene.layout.StackPane parent) {
                parent.getChildren().add(newNode);
            }
            FadeTransition fadeIn = fadeIn(newNode);
            fadeIn.setOnFinished(ev -> {
                if (onComplete != null) {
                    onComplete.run();
                }
            });
            fadeIn.play();
        });
        fadeOut.play();
    }
}
