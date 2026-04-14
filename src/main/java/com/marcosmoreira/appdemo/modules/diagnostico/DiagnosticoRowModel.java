package com.marcosmoreira.appdemo.modules.diagnostico;

public record DiagnosticoRowModel(
        String caso,
        String cliente,
        String equipo,
        String hallazgo,
        String estado,
        String prioridad,
        String tecnico,
        String fechaDiagnostico
) {
}
