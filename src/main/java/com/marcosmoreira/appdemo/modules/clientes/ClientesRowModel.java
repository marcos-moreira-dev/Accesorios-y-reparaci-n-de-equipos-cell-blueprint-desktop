package com.marcosmoreira.appdemo.modules.clientes;

public record ClientesRowModel(
        String cliente,
        String telefono,
        String whatsapp,
        String canalPreferido,
        String casosActivos,
        String saldoPendiente,
        String ultimaActividad,
        String sucursal
) {}
