package com.marcosmoreira.appdemo.modules.caja;

public record CajaRowModel(
        String movimiento,
        String cliente,
        String referencia,
        String tipo,
        String monto,
        String estado,
        String formaPago,
        String fecha,
        String responsable
) {}
