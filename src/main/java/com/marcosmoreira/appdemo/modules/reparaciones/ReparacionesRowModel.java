package com.marcosmoreira.appdemo.modules.reparaciones;

public record ReparacionesRowModel(
        String caso,
        String cliente,
        String equipo,
        String intervencion,
        String estado,
        String prioridad,
        String tecnico,
        String fechaIngreso
) {
}
