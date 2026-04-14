package com.marcosmoreira.appdemo.modules.accesorios;

public record AccesoriosRowModel(
        String accesorio,
        String categoria,
        String variante,
        String precio,
        String stock,
        String estado,
        String compatibilidad,
        String ultimaVenta
) {}
