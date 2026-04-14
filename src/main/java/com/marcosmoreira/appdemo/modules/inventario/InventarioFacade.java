package com.marcosmoreira.appdemo.modules.inventario;

import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.core.query.FilterSupport;
import com.marcosmoreira.appdemo.core.query.PageRequest;
import com.marcosmoreira.appdemo.core.query.PageResult;
import com.marcosmoreira.appdemo.core.query.PaginationHelper;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class InventarioFacade {

    private static final List<String> TIPOS = List.of("Todos", "Tecnico", "Comercial", "Herramienta", "Insumo");
    private static final List<String> ESTADOS = List.of("Todos", "Normal", "Bajo stock", "Sin stock", "Critico");
    private static final List<String> UBICACIONES = List.of("Todas", "Vitrina", "Almacen central", "Taller", "Caja");

    private final ModuleContext context;

    public InventarioFacade(ModuleContext context) { this.context = context; }

    public PageResult<InventarioRowModel> getInventario(InventarioFilters filters, PageRequest pageRequest) {
        List<InventarioRowModel> filtered = buildInventarioList().stream()
                .filter(i -> matchesFilters(i, filters))
                .sorted(Comparator.comparing(InventarioRowModel::item))
                .collect(Collectors.toList());
        return PaginationHelper.page(filtered, pageRequest);
    }

    public List<String> tipos() { return TIPOS; }
    public List<String> estados() { return ESTADOS; }
    public List<String> ubicaciones() { return UBICACIONES; }

    private boolean matchesFilters(InventarioRowModel row, InventarioFilters filters) {
        if (!FilterSupport.matchesText(filters.getSearchText(), row.item(), row.tipo(), row.ubicacion())) return false;
        if (!FilterSupport.matchesExact(row.tipo(), filters.getTipo())) return false;
        if (!FilterSupport.matchesExact(row.estado(), filters.getEstado())) return false;
        if (filters.isSoloBajoStock()) {
            return row.estado().toLowerCase().contains("bajo") || row.estado().toLowerCase().contains("sin") || row.estado().toLowerCase().contains("critico");
        }
        return true;
    }

    private List<InventarioRowModel> buildInventarioList() {
        return List.of(
                new InventarioRowModel("Cargador USB-C generico", "Comercial", "24", "5", "Normal", "Vitrina", "16/04/2026", "Stock suficiente"),
                new InventarioRowModel("Bateria Redmi Note 12", "Tecnico", "0", "2", "Sin stock", "Almacen central", "15/04/2026", "Solicitada reposicion"),
                new InventarioRowModel("Protector pantalla Samsung A54", "Comercial", "3", "5", "Bajo stock", "Vitrina", "14/04/2026", "Reponer pronto"),
                new InventarioRowModel("Kit destornilladores precision", "Herramienta", "4", "2", "Normal", "Taller", "16/04/2026", "En buen estado"),
                new InventarioRowModel("Alcohol isopropilico", "Insumo", "1", "3", "Critico", "Taller", "15/04/2026", "Comprar urgente")
        );
    }
}
