package com.marcosmoreira.appdemo.app.theme;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.Scene;

import java.util.Objects;

/**
 * Gestor de temas visuales para la aplicación.
 * Permite cambiar entre modo claro y oscuro en tiempo real.
 *
 * <p>Uso típico:</p>
 * <pre>
 * ThemeManager theme = new ThemeManager(scene);
 * theme.setMode(ThemeMode.DARK);
 * </pre>
 */
public class ThemeManager {

    private final Scene scene;
    private final ObjectProperty<ThemeMode> currentMode = new SimpleObjectProperty<>(ThemeMode.LIGHT);

    private String lightStylesheet;
    private String darkStylesheet;

    /**
     * Crea un gestor de temas para la escena especificada.
     *
     * @param scene la escena a gestionar
     */
    public ThemeManager(Scene scene) {
        this.scene = Objects.requireNonNull(scene, "scene");
    }

    /**
     * Establece las hojas de estilo para cada tema.
     *
     * @param lightStylesheet ruta del stylesheet claro
     * @param darkStylesheet ruta del stylesheet oscuro
     */
    public void setStylesheets(String lightStylesheet, String darkStylesheet) {
        this.lightStylesheet = lightStylesheet;
        this.darkStylesheet = darkStylesheet;
    }

    /**
     * Cambia el modo de tema.
     *
     * @param mode el modo a activar
     */
    public void setMode(ThemeMode mode) {
        currentMode.set(mode);
        applyTheme();
    }

    /**
     * Obtiene el modo actual.
     *
     * @return el modo de tema actual
     */
    public ThemeMode getMode() {
        return currentMode.get();
    }

    /**
     * Propiedad observable del modo de tema.
     *
     * @return la propiedad del modo
     */
    public ObjectProperty<ThemeMode> modeProperty() {
        return currentMode;
    }

    /**
     * Alterna entre modo claro y oscuro.
     */
    public void toggle() {
        setMode(currentMode.get() == ThemeMode.LIGHT ? ThemeMode.DARK : ThemeMode.LIGHT);
    }

    private void applyTheme() {
        String stylesheet = currentMode.get() == ThemeMode.LIGHT ? lightStylesheet : darkStylesheet;
        if (stylesheet != null && scene.getStylesheets().contains(stylesheet)) {
            return;
        }

        if (lightStylesheet != null) {
            scene.getStylesheets().remove(lightStylesheet);
        }
        if (darkStylesheet != null) {
            scene.getStylesheets().remove(darkStylesheet);
        }

        if (stylesheet != null) {
            scene.getStylesheets().add(stylesheet);
        }
    }
}
