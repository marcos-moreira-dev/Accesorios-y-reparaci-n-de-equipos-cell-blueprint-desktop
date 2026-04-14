package com.marcosmoreira.appdemo.modules.entrega;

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

public class EntregaFacade {

    private static final List<String> ESTADOS = List.of(
            "Todos", "Listo para entrega", "Entregado", "Pendiente retiro", "Con observaciones", "Cancelado"
    );

    private static final List<String> TECNICOS = List.of(
            "Todos", "Tecnico Rivera", "Laura Gomez", "Carlos Mendoza", "Ana Vera"
    );

    private static final List<String> SUCURSALES = List.of(
            "Todas", "Matriz Centro", "Norte Mall", "Sur Express"
    );

    private final ModuleContext context;

    public EntregaFacade(ModuleContext context) { this.context = context; }

    public PageResult<EntregaRowModel> getEntregas(EntregaFilters filters, PageRequest pageRequest) {
        List<EntregaRowModel> filtered = buildEntregasList().stream()
                .filter(e -> matchesFilters(e, filters))
                .sorted(Comparator.comparing(EntregaRowModel::fechaPromesa).reversed())
                .collect(Collectors.toList());
        return PaginationHelper.page(filtered, pageRequest);
    }

    public CasoTecnico findByCasoId(String casoId) {
        return context.appContext().demoStore().getCasosTecnicos().stream()
                .filter(c -> c.casoId().equals(casoId)).findFirst().orElse(null);
    }

    public List<String> estados() { return ESTADOS; }
    public List<String> tecnicos() { return TECNICOS; }
    public List<String> sucursales() { return SUCURSALES; }

    private boolean matchesFilters(EntregaRowModel row, EntregaFilters filters) {
        if (!FilterSupport.matchesText(filters.getSearchText(), row.caso(), row.cliente(), row.equipo(), row.tecnico())) return false;
        if (!FilterSupport.matchesExact(row.estado(), filters.getEstado())) return false;
        if (!FilterSupport.matchesExact(row.tecnico(), filters.getTecnico())) return false;
        if (filters.isSoloListosParaEntrega()) {
            return row.estado().equalsIgnoreCase("Listo para entrega") || row.estado().equalsIgnoreCase("Pendiente retiro");
        }
        return true;
    }

    private List<EntregaRowModel> buildEntregasList() {
        return List.of(
                new EntregaRowModel("CT-001", "Sofia Ramirez", "iPhone 11", "Listo para entrega", "Sin saldo", "18/04/2026", "Tecnico Rivera", ""),
                new EntregaRowModel("CT-003", "Diana Velez", "Redmi Note 12", "Pendiente retiro", "Pendiente", "19/04/2026", "Ana Vera", ""),
                new EntregaRowModel("CT-004", "Ana Vera", "iPad 9", "Con observaciones", "Pendiente", "20/04/2026", "Laura Gomez", "")
        );
    }
}
