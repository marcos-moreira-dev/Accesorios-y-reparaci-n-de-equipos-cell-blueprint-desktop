package com.marcosmoreira.appdemo.modules.enviostercero;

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

public class EnviosTerceroFacade {

    private static final List<String> ESTADOS = List.of(
            "Todos", "Enviado", "En proceso externo", "Retornado", "Pendiente retorno", "Cancelado"
    );

    private static final List<String> TERCEROS = List.of(
            "Todos", "Taller Externo OpticaTech", "Servicio Tecnico Central", "Reparaciones Express"
    );

    private static final List<String> SUCURSALES = List.of(
            "Todas", "Matriz Centro", "Norte Mall", "Sur Express"
    );

    private final ModuleContext context;

    public EnviosTerceroFacade(ModuleContext context) { this.context = context; }

    public PageResult<EnviosTerceroRowModel> getEnvios(EnviosTerceroFilters filters, PageRequest pageRequest) {
        List<EnviosTerceroRowModel> filtered = buildEnviosList().stream()
                .filter(e -> matchesFilters(e, filters))
                .sorted(Comparator.comparing(EnviosTerceroRowModel::fechaEnvio).reversed())
                .collect(Collectors.toList());
        return PaginationHelper.page(filtered, pageRequest);
    }

    public CasoTecnico findByCasoId(String casoId) {
        return context.appContext().demoStore().getCasosTecnicos().stream()
                .filter(c -> c.casoId().equals(casoId)).findFirst().orElse(null);
    }

    public List<String> estados() { return ESTADOS; }
    public List<String> terceros() { return TERCEROS; }
    public List<String> sucursales() { return SUCURSALES; }

    private boolean matchesFilters(EnviosTerceroRowModel row, EnviosTerceroFilters filters) {
        if (!FilterSupport.matchesText(filters.getSearchText(), row.caso(), row.cliente(), row.equipo(), row.tercero())) return false;
        if (!FilterSupport.matchesExact(row.estado(), filters.getEstado())) return false;
        if (!FilterSupport.matchesExact(row.tercero(), filters.getTercero())) return false;
        if (filters.isSoloRetrasados()) {
            return row.estado().toLowerCase().contains("pendiente") || row.estado().toLowerCase().contains("proceso");
        }
        return true;
    }

    private List<EnviosTerceroRowModel> buildEnviosList() {
        return List.of(
                new EnviosTerceroRowModel("CT-004", "Ana Vera", "iPad 9", "Taller Externo OpticaTech", "En proceso externo", "16/04/2026", "22/04/2026", "$45.00"),
                new EnviosTerceroRowModel("CT-002", "Carlos Mendoza", "Samsung A54", "Servicio Tecnico Central", "Pendiente retorno", "15/04/2026", "20/04/2026", "$30.00"),
                new EnviosTerceroRowModel("CT-001", "Sofia Ramirez", "iPhone 11", "Reparaciones Express", "Retornado", "10/04/2026", "14/04/2026", "$25.00")
        );
    }
}
