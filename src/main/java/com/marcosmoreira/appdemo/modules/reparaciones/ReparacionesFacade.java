package com.marcosmoreira.appdemo.modules.reparaciones;

import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.core.query.FilterSupport;
import com.marcosmoreira.appdemo.core.query.PageRequest;
import com.marcosmoreira.appdemo.core.query.PageResult;
import com.marcosmoreira.appdemo.core.query.PaginationHelper;
import com.marcosmoreira.appdemo.core.util.DateTimeFormatters;
import com.marcosmoreira.appdemo.domain.serviciotecnico.CasoTecnico;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ReparacionesFacade {

    private static final List<String> ESTADOS = List.of(
            "Todos",
            "Pendiente de reparacion",
            "Asignado",
            "En proceso",
            "Esperando repuesto",
            "Bloqueado",
            "En prueba",
            "Listo para entrega",
            "Enviar a tercero",
            "Requiere revision",
            "Cancelado"
    );

    private static final List<String> PRIORIDADES = List.of("Todas", "Alta", "Media", "Baja");

    private static final List<String> TECNICOS = List.of(
            "Todos",
            "Tecnico Rivera",
            "Laura Gomez",
            "Carlos Mendoza",
            "Ana Vera"
    );

    private static final List<String> SUCURSALES = List.of(
            "Todas",
            "Matriz Centro",
            "Norte Mall",
            "Sur Express"
    );

    private final ModuleContext context;

    public ReparacionesFacade(ModuleContext context) {
        this.context = context;
    }

    public PageResult<ReparacionesRowModel> getReparaciones(ReparacionesFilters filters, PageRequest pageRequest) {
        List<ReparacionesRowModel> filtered = context.appContext().demoStore().getCasosTecnicos().stream()
                .filter(caso -> matchesFilters(caso, filters))
                .sorted(Comparator.comparing(CasoTecnico::fechaIngreso).reversed().thenComparing(CasoTecnico::casoId))
                .map(this::toRowModel)
                .collect(Collectors.toList());

        return PaginationHelper.page(filtered, pageRequest);
    }

    public CasoTecnico findByCasoId(String casoId) {
        return context.appContext().demoStore().getCasosTecnicos().stream()
                .filter(caso -> caso.casoId().equals(casoId))
                .findFirst()
                .orElse(null);
    }

    public List<String> estados() {
        return ESTADOS;
    }

    public List<String> prioridades() {
        return PRIORIDADES;
    }

    public List<String> tecnicos() {
        return TECNICOS;
    }

    public List<String> sucursales() {
        return SUCURSALES;
    }

    private boolean matchesFilters(CasoTecnico caso, ReparacionesFilters filters) {
        if (!FilterSupport.matchesText(
                filters.getSearchText(),
                caso.casoId(),
                caso.cliente(),
                caso.equipo(),
                caso.fallaReportada(),
                caso.tecnicoSugerido()
        )) {
            return false;
        }

        if (!FilterSupport.matchesExact(caso.estado(), filters.getEstado())) {
            return false;
        }

        if (!FilterSupport.matchesExact(caso.prioridad(), filters.getPrioridad())) {
            return false;
        }

        if (!FilterSupport.matchesExact(caso.tecnicoSugerido(), filters.getTecnico())) {
            return false;
        }

        if (!FilterSupport.matchesExact(caso.sucursal(), filters.getSucursal())) {
            return false;
        }

        LocalDate fecha = filters.getFecha();
        if (fecha != null && !fecha.equals(caso.fechaIngreso())) {
            return false;
        }

        if (filters.isSoloBloqueadosOConRetraso()) {
            String estado = caso.estado().toLowerCase();
            return estado.contains("bloqueado")
                    || estado.contains("esperando")
                    || estado.contains("pendiente");
        }

        return true;
    }

    private ReparacionesRowModel toRowModel(CasoTecnico caso) {
        return new ReparacionesRowModel(
                caso.casoId(),
                caso.cliente(),
                caso.equipo(),
                caso.fallaReportada(),
                caso.estado(),
                caso.prioridad(),
                caso.tecnicoSugerido(),
                DateTimeFormatters.formatLocalDate(caso.fechaIngreso())
        );
    }
}
