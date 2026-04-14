package com.marcosmoreira.appdemo.modules.repuestos;

public record RepuestosRowModel(
        String repuesto,
        String categoria,
        String casoRelacionado,
        String estado,
        String cantidad,
        String sucursal,
        String compatibilidad,
        String fechaMovimiento
) {
}
