package com.marcosmoreira.appdemo.modules.entrega;

public record EntregaRowModel(
        String caso,
        String cliente,
        String equipo,
        String estado,
        String saldo,
        String fechaPromesa,
        String tecnico,
        String fechaEntrega
) {}
