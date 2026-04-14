package com.marcosmoreira.appdemo.app;

import com.marcosmoreira.appdemo.app.keyboard.KeyboardShortcuts;
import com.marcosmoreira.appdemo.app.login.LoginScreen;
import com.marcosmoreira.appdemo.app.theme.ThemeManager;
import com.marcosmoreira.appdemo.app.theme.ThemeMode;
import com.marcosmoreira.appdemo.app.toast.ToastService;
import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

/**
 * Punto de entrada principal de la aplicación AppDemo.
 * Inicializa el contexto global, configura los servicios y muestra la pantalla de login.
 */
public class App extends Application {

    private static AppContext context;
    private static ThemeManager themeManager;

    public static void main(String[] args) {
        launch(args);
    }

    public static AppContext getContext() {
        if (context == null) {
            throw new IllegalStateException("AppContext aun no fue inicializado");
        }
        return context;
    }

    /**
     * Obtiene el gestor de temas si está disponible.
     *
     * @return el gestor de temas, o null si no se ha inicializado
     */
    public static ThemeManager getThemeManager() {
        return themeManager;
    }

    @Override
    public void start(Stage stage) throws IOException {
        context = AppContext.bootstrap();

        // Configurar icono de la aplicación
        Image appIcon = new Image(Objects.requireNonNull(
                App.class.getResourceAsStream("/icons/app-icon.png")));
        stage.getIcons().add(appIcon);

        LoginScreen loginScreen = new LoginScreen(stage, context);
        loginScreen.show();
    }

    /**
     * Configura los servicios profesionales después de que se cargue el layout principal.
     * Este método debe llamarse desde MainLayoutController.initialize().
     *
     * @param stage la ventana principal
     * @param scene la escena principal
     */
    public static void setupProfessionalServices(Stage stage, javafx.scene.Scene scene) {
        ToastService toastService = new ToastService(stage);
        context.setToastService(toastService);
        context.statusBarService().setToastService(toastService);

        KeyboardShortcuts shortcuts = KeyboardShortcuts.defaults(
                () -> context.statusBarService().showMessage("Guardado (simulado)"),
                () -> context.statusBarService().showMessage("Búsqueda global (pendiente)"),
                () -> context.statusBarService().showMessage("Nuevo (pendiente)"),
                () -> context.navigationService().refreshCurrent(),
                () -> context.statusBarService().showMessage("Cancelado")
        );
        shortcuts.install(scene);

        themeManager = new ThemeManager(scene);
        themeManager.setStylesheets(
                App.class.getResource("/css/theme-light.css").toExternalForm(),
                App.class.getResource("/css/theme-dark.css").toExternalForm()
        );
    }

    /**
     * Alterna entre tema claro y oscuro.
     */
    public static void toggleTheme() {
        if (themeManager != null) {
            themeManager.toggle();
        }
    }

    /**
     * Obtiene el modo de tema actual.
     *
     * @return el modo de tema actual
     */
    public static ThemeMode getCurrentTheme() {
        return themeManager != null ? themeManager.getMode() : ThemeMode.LIGHT;
    }
}
