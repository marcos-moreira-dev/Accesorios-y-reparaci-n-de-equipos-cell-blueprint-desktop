package com.marcosmoreira.appdemo.app.login;

import java.util.List;

public record DemoCredentials(String username, String password, String role, String sucursal) {

    public static final List<DemoCredentials> DEMO_USERS = List.of(
            new DemoCredentials("admin", "demo123", "Administrador", "Matriz Centro"),
            new DemoCredentials("tecnico", "demo123", "Tecnico", "Matriz Centro"),
            new DemoCredentials("recepcion", "demo123", "Recepcion", "Norte Mall")
    );

    public static DemoCredentials find(String username, String password) {
        return DEMO_USERS.stream()
                .filter(c -> c.username.equals(username) && c.password.equals(password))
                .findFirst()
                .orElse(null);
    }
}
