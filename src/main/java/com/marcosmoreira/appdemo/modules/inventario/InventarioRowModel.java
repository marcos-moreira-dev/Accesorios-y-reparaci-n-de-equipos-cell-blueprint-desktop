package com.marcosmoreira.appdemo.modules.inventario;

public record InventarioRowModel(
        String item,
        String tipo,
        String stockActual,
        String stockMinimo,
        String estado,
        String ubicacion,
        String ultimaActividad,
        String observacion
) {}
