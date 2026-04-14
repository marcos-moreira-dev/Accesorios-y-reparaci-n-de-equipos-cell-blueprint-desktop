package com.marcosmoreira.appdemo.modules.recepcion;

public record RecepcionTecnicaRowModel(
        String caso,
        String cliente,
        String equipo,
        String identificacion,
        String estado,
        String prioridad,
        String fechaIngreso,
        String recibidoPor
) {
}
