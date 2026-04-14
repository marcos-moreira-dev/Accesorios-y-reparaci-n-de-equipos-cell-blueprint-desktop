package com.marcosmoreira.appdemo.modules.recepcion;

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
import java.util.Locale;
import java.util.stream.Collectors;

public class RecepcionTecnicaFacade {

    private static final List<String> ESTADOS = List.of(
            "Todos",
            "Ingresado",
            "Pendiente de revision",
            "En diagnostico",
            "Pendiente de aprobacion",
            "Cancelado"
    );

    private static final List<String> PRIORIDADES = List.of("Todas", "Alta", "Media", "Baja");

    private static final List<String> RECIBIDO_POR = List.of(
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

    public RecepcionTecnicaFacade(ModuleContext context) {
        this.context = context;
    }

    public PageResult<RecepcionTecnicaRowModel> getIngresos(RecepcionTecnicaFilters filters, PageRequest pageRequest) {
        List<RecepcionTecnicaRowModel> filtered = context.appContext().demoStore().getCasosTecnicos().stream()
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

    public List<String> recibidoPorOptions() {
        return RECIBIDO_POR;
    }

    public List<String> sucursales() {
        return SUCURSALES;
    }

    public void guardarIngreso(CasoTecnico casoTecnico) {
        context.appContext().demoStore().addCasoTecnico(casoTecnico);
    }

    public String nextCaseId() {
        int next = context.appContext().demoStore().getCasosTecnicos().size() + 1;
        return String.format(Locale.ROOT, "CT-%03d", next);
    }

    private boolean matchesFilters(CasoTecnico caso, RecepcionTecnicaFilters filters) {
        if (!FilterSupport.matchesText(
                filters.getSearchText(),
                caso.casoId(),
                caso.cliente(),
                caso.equipo(),
                caso.identificacion(),
                caso.marca(),
                caso.modelo()
        )) {
            return false;
        }

        if (!FilterSupport.matchesExact(caso.estado(), filters.getEstado())) {
            return false;
        }

        if (!FilterSupport.matchesExact(caso.prioridad(), filters.getPrioridad())) {
            return false;
        }

        if (!FilterSupport.matchesExact(caso.recibidoPor(), filters.getRecibidoPor())) {
            return false;
        }

        if (!FilterSupport.matchesExact(caso.sucursal(), filters.getSucursal())) {
            return false;
        }

        LocalDate fecha = filters.getFecha();
        if (fecha != null && !fecha.equals(caso.fechaIngreso())) {
            return false;
        }

        if (filters.isSoloPendientesRevision()) {
            return caso.estado().equalsIgnoreCase("Pendiente de revision")
                    || caso.estado().equalsIgnoreCase("Ingresado");
        }

        return true;
    }

    private RecepcionTecnicaRowModel toRowModel(CasoTecnico caso) {
        return new RecepcionTecnicaRowModel(
                caso.casoId(),
                caso.cliente(),
                caso.equipo(),
                caso.identificacion(),
                caso.estado(),
                caso.prioridad(),
                DateTimeFormatters.formatLocalDate(caso.fechaIngreso()),
                caso.recibidoPor()
        );
    }
}
