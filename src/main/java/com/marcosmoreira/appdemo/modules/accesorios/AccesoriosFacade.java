package com.marcosmoreira.appdemo.modules.accesorios;

import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.core.query.FilterSupport;
import com.marcosmoreira.appdemo.core.query.PageRequest;
import com.marcosmoreira.appdemo.core.query.PageResult;
import com.marcosmoreira.appdemo.core.query.PaginationHelper;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class AccesoriosFacade {

    private static final List<String> CATEGORIAS = List.of("Todas", "Cargadores", "Fundas", "Protectores", "Cables", "Audifonos", "Otros");
    private static final List<String> ESTADOS = List.of("Todos", "Disponible", "Bajo stock", "Sin stock", "Destacado");

    private final ModuleContext context;

    public AccesoriosFacade(ModuleContext context) { this.context = context; }

    public PageResult<AccesoriosRowModel> getAccesorios(AccesoriosFilters filters, PageRequest pageRequest) {
        List<AccesoriosRowModel> filtered = buildAccesoriosList().stream()
                .filter(a -> matchesFilters(a, filters))
                .sorted(Comparator.comparing(AccesoriosRowModel::accesorio))
                .collect(Collectors.toList());
        return PaginationHelper.page(filtered, pageRequest);
    }

    public List<String> categorias() { return CATEGORIAS; }
    public List<String> estados() { return ESTADOS; }

    private boolean matchesFilters(AccesoriosRowModel row, AccesoriosFilters filters) {
        if (!FilterSupport.matchesText(filters.getSearchText(), row.accesorio(), row.categoria(), row.compatibilidad())) return false;
        if (!FilterSupport.matchesExact(row.categoria(), filters.getCategoria())) return false;
        if (!FilterSupport.matchesExact(row.estado(), filters.getEstado())) return false;
        return true;
    }

    private List<AccesoriosRowModel> buildAccesoriosList() {
        return List.of(
                new AccesoriosRowModel("Cargador USB-C generico", "Cargadores", "Estandar", "$12.00", "24", "Disponible", "Varios", "16/04/2026"),
                new AccesoriosRowModel("Funda silicona iPhone 11", "Fundas", "Silicona", "$8.00", "15", "Disponible", "iPhone 11", "15/04/2026"),
                new AccesoriosRowModel("Protector pantalla Samsung A54", "Protectores", "Vidrio templado", "$6.00", "3", "Bajo stock", "Samsung A54", "14/04/2026"),
                new AccesoriosRowModel("Cable Lightning 1m", "Cables", "Lightning", "$5.00", "30", "Disponible", "iPhone", "16/04/2026"),
                new AccesoriosRowModel("Audifonos basicos", "Audifonos", "3.5mm", "$4.00", "0", "Sin stock", "Varios", "10/04/2026")
        );
    }
}
