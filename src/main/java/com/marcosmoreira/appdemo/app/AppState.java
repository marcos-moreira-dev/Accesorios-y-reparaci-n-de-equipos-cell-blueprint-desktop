package com.marcosmoreira.appdemo.app;

import com.marcosmoreira.appdemo.app.navigation.ModuleId;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

/**
 * Estado global básico de la aplicación.
 * Mantiene el módulo actualmente activo como propiedad observable.
 *
 * <p>Nota: Esta clase ha sido reemplazada por {@link com.marcosmoreira.appdemo.app.state.ShellState}
 * en la arquitectura profesional, pero se mantiene por compatibilidad.</p>
 *
 * @author AppDemo Team
 * @since 1.0.0
 * @deprecated Use {@link com.marcosmoreira.appdemo.app.state.ShellState} instead
 */
@Deprecated
public class AppState {

    private final ObjectProperty<ModuleId> activeModuleId = new SimpleObjectProperty<>();

    /**
     * Crea un estado de aplicación con el módulo inicial especificado.
     *
     * @param initialModuleId el módulo activo al iniciar
     */
    public AppState(ModuleId initialModuleId) {
        setActiveModuleId(initialModuleId);
    }

    /**
     * Obtiene el módulo actualmente activo.
     *
     * @return el ID del módulo activo
     */
    public ModuleId getActiveModuleId() {
        return activeModuleId.get();
    }

    /**
     * Establece el módulo activo.
     *
     * @param moduleId el ID del módulo a activar
     */
    public void setActiveModuleId(ModuleId moduleId) {
        activeModuleId.set(moduleId);
    }

    /**
     * Obtiene la propiedad observable del módulo activo.
     *
     * @return la propiedad del módulo activo
     */
    public ObjectProperty<ModuleId> activeModuleIdProperty() {
        return activeModuleId;
    }
}
