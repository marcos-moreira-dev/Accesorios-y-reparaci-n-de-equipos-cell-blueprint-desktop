package com.marcosmoreira.appdemo.domain.serviciotecnico;

import java.time.LocalDate;
import java.util.Objects;

public record CasoTecnico(
        String casoId,
        String cliente,
        String telefono,
        String equipo,
        String marca,
        String modelo,
        String identificacion,
        String estado,
        String prioridad,
        LocalDate fechaIngreso,
        String recibidoPor,
        String sucursal,
        String enciende,
        String carga,
        boolean pantallaRota,
        boolean golpesVisibles,
        boolean humedadVisible,
        boolean bloqueado,
        String accesoriosRecibidos,
        String siguienteEtapa,
        String tecnicoSugerido,
        LocalDate fechaPromesa,
        String fallaReportada,
        String observacionInicial,
        boolean consentimientoRecepcion
) {

    public CasoTecnico {
        Objects.requireNonNull(casoId, "casoId");
        Objects.requireNonNull(cliente, "cliente");
        Objects.requireNonNull(equipo, "equipo");
        Objects.requireNonNull(estado, "estado");
        Objects.requireNonNull(prioridad, "prioridad");
        Objects.requireNonNull(fechaIngreso, "fechaIngreso");
        Objects.requireNonNull(recibidoPor, "recibidoPor");
        Objects.requireNonNull(sucursal, "sucursal");
        Objects.requireNonNull(siguienteEtapa, "siguienteEtapa");
    }

    public CasoTecnico withEstado(String nuevoEstado) {
        return new CasoTecnico(
                casoId,
                cliente,
                telefono,
                equipo,
                marca,
                modelo,
                identificacion,
                nuevoEstado,
                prioridad,
                fechaIngreso,
                recibidoPor,
                sucursal,
                enciende,
                carga,
                pantallaRota,
                golpesVisibles,
                humedadVisible,
                bloqueado,
                accesoriosRecibidos,
                siguienteEtapa,
                tecnicoSugerido,
                fechaPromesa,
                fallaReportada,
                observacionInicial,
                consentimientoRecepcion
        );
    }
}
