package com.marcosmoreira.appdemo.app;

/**
 * Punto de entrada mínimo para lanzar la aplicación AppDemo.
 * Delega en {@link App} la lógica real de inicialización.
 *
 * <p>Esta clase existe para separar el launcher del ciclo de vida de JavaFX,
 * facilitando pruebas y empaquetado.</p>
 *
 * @author AppDemo Team
 * @since 1.0.0
 */
public final class AppLauncher {

    private AppLauncher() {
    }

    /**
     * Método principal que inicia la aplicación JavaFX.
     *
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        App.main(args);
    }
}
