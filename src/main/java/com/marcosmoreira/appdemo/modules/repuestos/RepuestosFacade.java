package com.marcosmoreira.appdemo.modules.repuestos;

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

public class RepuestosFacade {

    private static final List<String> ESTADOS = List.of(
            "Todos",
            "Disponible",
            "Reservado",
            "Usado",
            "Pendiente",
            "Solicitado",
            "Sin stock",
            "Liberado"
    );

    private static final List<String> CATEGORIAS = List.of(
            "Todas",
            "Pantalla",
            "Bateria",
            "Puerto",
            "Camara",
            "Flex",
            "Accesorio tecnico",
            "Otro"
    );

    private static final List<String> SUCURSALES = List.of(
            "Todas",
            "Matriz Centro",
            "Norte Mall",
            "Sur Express"
    );

    private final ModuleContext context;

    public RepuestosFacade(ModuleContext context) {
        this.context = context;
    }

    public PageResult<RepuestosRowModel> getRepuestos(RepuestosFilters filters, PageRequest pageRequest) {
        List<RepuestosRowModel> filtered = buildRepuestosList().stream()
                .filter(r -> matchesFilters(r, filters))
                .sorted(Comparator.comparing(RepuestosRowModel::repuesto))
                .collect(Collectors.toList());

        return PaginationHelper.page(filtered, pageRequest);
    }

    public List<String> estados() {
        return ESTADOS;
    }

    public List<String> categorias() {
        return CATEGORIAS;
    }

    public List<String> sucursales() {
        return SUCURSALES;
    }

    public List<String> casosRelacionados() {
        return context.appContext().demoStore().getCasosTecnicos().stream()
                .map(CasoTecnico::casoId)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    private boolean matchesFilters(RepuestosRowModel row, RepuestosFilters filters) {
        if (!FilterSupport.matchesText(
                filters.getSearchText(),
                row.repuesto(),
                row.categoria(),
                row.casoRelacionado(),
                row.compatibilidad()
        )) {
            return false;
        }

        if (!FilterSupport.matchesExact(row.estado(), filters.getEstado())) {
            return false;
        }

        if (!FilterSupport.matchesExact(row.categoria(), filters.getCategoria())) {
            return false;
        }

        if (!FilterSupport.matchesExact(row.sucursal(), filters.getSucursal())) {
            return false;
        }

        if (filters.isSoloFaltantesOBloqueantes()) {
            String estado = row.estado().toLowerCase();
            return estado.contains("sin stock")
                    || estado.contains("pendiente")
                    || estado.contains("solicitado");
        }

        return true;
    }

    private List<RepuestosRowModel> buildRepuestosList() {
        return List.of(
                new RepuestosRowModel("Pantalla iPhone 11", "Pantalla", "CT-001", "Disponible", "3", "Matriz Centro", "iPhone 11", "16/04/2026"),
                new RepuestosRowModel("Puerto carga Samsung A54", "Puerto", "CT-002", "Reservado", "1", "Norte Mall", "Samsung A54", "16/04/2026"),
                new RepuestosRowModel("Bateria Redmi Note 12", "Bateria", "CT-003", "Pendiente", "0", "Matriz Centro", "Redmi Note 12", "15/04/2026"),
                new RepuestosRowModel("Flex camara iPad 9", "Flex", "CT-004", "Solicitado", "0", "Sur Express", "iPad 9", "15/04/2026"),
                new RepuestosRowModel("Pantalla iPhone XR", "Pantalla", "CT-005", "Sin stock", "0", "Matriz Centro", "iPhone XR", "14/04/2026"),
                new RepuestosRowModel("Bateria iPhone 11", "Bateria", "CT-001", "Usado", "1", "Matriz Centro", "iPhone 11", "16/04/2026"),
                new RepuestosRowModel("Cargador generico USB-C", "Accesorio tecnico", "CT-002", "Disponible", "12", "Norte Mall", "Varios", "16/04/2026"),
                new RepuestosRowModel("Kit tornillos estandar", "Otro", "CT-003", "Disponible", "25", "Matriz Centro", "Varios", "15/04/2026")
        );
    }
}
