package com.marcosmoreira.appdemo.app.navigation;

public enum ModuleGroup {
    PRINCIPAL("Principal"),
    SERVICIO_TECNICO("Servicio tecnico"),
    COMERCIAL("Operacion comercial"),
    GESTION("Gestion");

    private final String displayName;

    ModuleGroup(String displayName) {
        this.displayName = displayName;
    }

    public String displayName() {
        return displayName;
    }
}
