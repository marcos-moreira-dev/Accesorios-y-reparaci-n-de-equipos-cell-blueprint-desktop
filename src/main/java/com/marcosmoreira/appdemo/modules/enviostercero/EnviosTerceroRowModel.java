package com.marcosmoreira.appdemo.modules.enviostercero;

public record EnviosTerceroRowModel(
        String caso,
        String cliente,
        String equipo,
        String tercero,
        String estado,
        String fechaEnvio,
        String fechaRetorno,
        String costo
) {}
