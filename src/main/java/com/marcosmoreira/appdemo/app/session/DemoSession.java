package com.marcosmoreira.appdemo.app.session;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * Sesión de demostración que mantiene el usuario actual, sucursal y modo de operación.
 * Todos los datos son observables vía JavaFX Properties para binding directo con la UI.
 *
 * <p>Esta clase representa una sesión simplificada para el modo demo,
 * sin autenticación real ni persistencia.</p>
 *
 * @author AppDemo Team
 * @since 1.0.0
 */
public class DemoSession {

    private final StringProperty currentUser = new SimpleStringProperty();
    private final StringProperty currentSucursal = new SimpleStringProperty();
    private final StringProperty modeLabel = new SimpleStringProperty();

    /**
     * Crea una sesión de demo con los valores especificados.
     *
     * @param currentUser nombre del usuario actual
     * @param currentSucursal nombre de la sucursal activa
     * @param modeLabel etiqueta del modo de operación (ej: "DEMO ACTIVA")
     */
    public DemoSession(String currentUser, String currentSucursal, String modeLabel) {
        this.currentUser.set(currentUser);
        this.currentSucursal.set(currentSucursal);
        this.modeLabel.set(modeLabel);
    }

    /**
     * Crea una sesión de demo con valores por defecto.
     *
     * @return sesión preconfigurada con usuario "Ana Ruiz" y sucursal "Centro"
     */
    public static DemoSession defaultSession() {
        return new DemoSession("Ana Ruiz", "Centro", "DEMO ACTIVA");
    }

    /**
     * Obtiene el nombre del usuario actual.
     *
     * @return nombre del usuario
     */
    public String getCurrentUser() {
        return currentUser.get();
    }

    /**
     * Obtiene la propiedad observable del usuario actual.
     *
     * @return propiedad del usuario
     */
    public StringProperty currentUserProperty() {
        return currentUser;
    }

    /**
     * Obtiene el nombre de la sucursal activa.
     *
     * @return nombre de la sucursal
     */
    public String getCurrentSucursal() {
        return currentSucursal.get();
    }

    /**
     * Obtiene la propiedad observable de la sucursal activa.
     *
     * @return propiedad de la sucursal
     */
    public StringProperty currentSucursalProperty() {
        return currentSucursal;
    }

    /**
     * Obtiene la etiqueta del modo de operación.
     *
     * @return etiqueta del modo (ej: "DEMO ACTIVA")
     */
    public String getModeLabel() {
        return modeLabel.get();
    }

    /**
     * Obtiene la propiedad observable de la etiqueta del modo.
     *
     * @return propiedad del modo
     */
    public StringProperty modeLabelProperty() {
        return modeLabel;
    }

    /**
     * Establece el usuario actual.
     *
     * @param value nombre del usuario
     */
    public void setCurrentUser(String value) {
        currentUser.set(value);
    }

    /**
     * Establece la sucursal activa.
     *
     * @param value nombre de la sucursal
     */
    public void setCurrentSucursal(String value) {
        currentSucursal.set(value);
    }

    /**
     * Establece la etiqueta del modo de operación.
     *
     * @param value etiqueta del modo
     */
    public void setModeLabel(String value) {
        modeLabel.set(value);
    }
}
