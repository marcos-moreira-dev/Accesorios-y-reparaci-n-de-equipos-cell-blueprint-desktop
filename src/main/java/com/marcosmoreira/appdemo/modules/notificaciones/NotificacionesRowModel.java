package com.marcosmoreira.appdemo.modules.notificaciones;

public record NotificacionesRowModel(
        String caso,
        String cliente,
        String canal,
        String estado,
        String fechaEnvio,
        String respuesta,
        String intento,
        String observacion
) {}
