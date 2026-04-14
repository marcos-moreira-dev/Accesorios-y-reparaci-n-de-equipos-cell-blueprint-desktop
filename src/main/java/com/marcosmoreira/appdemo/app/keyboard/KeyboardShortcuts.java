package com.marcosmoreira.appdemo.app.keyboard;

import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;

import java.util.HashMap;
import java.util.Map;

/**
 * Gestor centralizado de atajos de teclado globales para la aplicación.
 * Permite registrar combinaciones de teclas y asociarlas a acciones.
 *
 * <p>Atajos disponibles:</p>
 * <ul>
 *   <li><b>Ctrl+S</b> - Guardar</li>
 *   <li><b>Ctrl+F</b> - Buscar</li>
 *   <li><b>Ctrl+N</b> - Nuevo</li>
 *   <li><b>Ctrl+R</b> - Refrescar</li>
 *   <li><b>Escape</b> - Cancelar/Cerrar</li>
 *   <li><b>Enter</b> - Confirmar</li>
 * </ul>
 */
public class KeyboardShortcuts {

    private final Map<KeyCombination, Runnable> shortcuts = new HashMap<>();

    /**
     * Registra un atajo de teclado.
     *
     * @param combination la combinación de teclas
     * @param action la acción a ejecutar
     */
    public void register(KeyCombination combination, Runnable action) {
        shortcuts.put(combination, action);
    }

    /**
     * Registra un atajo con código de tecla simple.
     *
     * @param keyCode el código de tecla
     * @param action la acción a ejecutar
     */
    public void register(KeyCode keyCode, Runnable action) {
        shortcuts.put(new KeyCodeCombination(keyCode), action);
    }

    /**
     * Registra un atajo con Ctrl + tecla.
     *
     * @param keyCode el código de tecla
     * @param action la acción a ejecutar
     */
    public void registerCtrl(KeyCode keyCode, Runnable action) {
        shortcuts.put(new KeyCodeCombination(keyCode, KeyCombination.CONTROL_DOWN), action);
    }

    /**
     * Instala los atajos en una escena.
     *
     * @param scene la escena donde instalar los atajos
     */
    public void install(Scene scene) {
        scene.setOnKeyPressed(event -> {
            for (Map.Entry<KeyCombination, Runnable> entry : shortcuts.entrySet()) {
                if (entry.getKey().match(event)) {
                    event.consume();
                    entry.getValue().run();
                    break;
                }
            }
        });
    }

    /**
     * Crea un gestor con los atajos por defecto de la aplicación.
     *
     * @param onSave acción de guardar
     * @param onSearch acción de búsqueda
     * @param onNew acción de nuevo
     * @param onRefresh acción de refrescar
     * @param onCancel acción de cancelar
     * @return gestor configurado con atajos por defecto
     */
    public static KeyboardShortcuts defaults(
            Runnable onSave,
            Runnable onSearch,
            Runnable onNew,
            Runnable onRefresh,
            Runnable onCancel
    ) {
        KeyboardShortcuts ks = new KeyboardShortcuts();
        ks.registerCtrl(KeyCode.S, onSave);
        ks.registerCtrl(KeyCode.F, onSearch);
        ks.registerCtrl(KeyCode.N, onNew);
        ks.registerCtrl(KeyCode.R, onRefresh);
        ks.register(KeyCode.ESCAPE, onCancel);
        return ks;
    }
}
