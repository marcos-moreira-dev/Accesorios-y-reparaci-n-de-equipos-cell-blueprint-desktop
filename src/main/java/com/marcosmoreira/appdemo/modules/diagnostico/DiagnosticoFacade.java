package com.marcosmoreira.appdemo.modules.diagnostico;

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

public class DiagnosticoFacade {

    private static final List<String> ESTADOS = List.of(
            "Todos",
            "Pendiente",
            "En revision",
            "Diagnostico confirmado",
            "Pendiente de aprobacion",
            "Aprobado para reparar",
            "Esperando repuesto",
            "Enviar a tercero",
            "No reparable",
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

    public DiagnosticoFacade(ModuleContext context) {
        this.context = context;
    }

    public PageResult<DiagnosticoRowModel> getDiagnosticos(DiagnosticoFilters filters, PageRequest pageRequest) {
        List<DiagnosticoRowModel> filtered = context.appContext().demoStore().getCasosTecnicos().stream()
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

    private boolean matchesFilters(CasoTecnico caso, DiagnosticoFilters filters) {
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

        if (filters.isSoloPendientesAprobacion()) {
            return caso.estado().equalsIgnoreCase("Pendiente de aprobacion")
                    || caso.estado().equalsIgnoreCase("Pendiente");
        }

        return true;
    }

    private DiagnosticoRowModel toRowModel(CasoTecnico caso) {
        return new DiagnosticoRowModel(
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
