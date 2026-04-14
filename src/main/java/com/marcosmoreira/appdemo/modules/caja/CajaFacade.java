package com.marcosmoreira.appdemo.modules.caja;

import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.core.query.FilterSupport;
import com.marcosmoreira.appdemo.core.query.PageRequest;
import com.marcosmoreira.appdemo.core.query.PageResult;
import com.marcosmoreira.appdemo.core.query.PaginationHelper;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class CajaFacade {

    private static final List<String> ESTADOS = List.of(
            "Todos", "Pendiente", "Abonado", "Pagado", "Bloquea entrega", "Cerrado", "Anulado"
    );

    private static final List<String> TIPOS = List.of(
            "Todos", "Venta rapida", "Anticipo tecnico", "Saldo de reparacion", "Pago completo", "Cierre diario"
    );

    private static final List<String> FORMAS_PAGO = List.of(
            "Todas", "Efectivo", "Transferencia", "Tarjeta", "Mixto"
    );

    private static final List<String> SUCURSALES = List.of(
            "Todas", "Matriz Centro", "Norte Mall", "Sur Express"
    );

    private final ModuleContext context;

    public CajaFacade(ModuleContext context) { this.context = context; }

    public PageResult<CajaRowModel> getMovimientos(CajaFilters filters, PageRequest pageRequest) {
        List<CajaRowModel> filtered = buildMovimientosList().stream()
                .filter(m -> matchesFilters(m, filters))
                .sorted(Comparator.comparing(CajaRowModel::fecha).reversed().thenComparing(CajaRowModel::movimiento))
                .collect(Collectors.toList());
        return PaginationHelper.page(filtered, pageRequest);
    }

    public List<String> estados() { return ESTADOS; }
    public List<String> tipos() { return TIPOS; }
    public List<String> formasPago() { return FORMAS_PAGO; }
    public List<String> sucursales() { return SUCURSALES; }

    public double totalCobradoHoy() {
        return buildMovimientosList().stream()
                .filter(m -> m.estado().equals("Pagado") || m.estado().equals("Cerrado"))
                .mapToDouble(m -> parseMonto(m.monto()))
                .sum();
    }

    public double totalPendienteHoy() {
        return buildMovimientosList().stream()
                .filter(m -> m.estado().contains("Pendiente") || m.estado().contains("Bloquea"))
                .mapToDouble(m -> parseMonto(m.monto()))
                .sum();
    }

    private boolean matchesFilters(CajaRowModel row, CajaFilters filters) {
        if (!FilterSupport.matchesText(filters.getSearchText(), row.movimiento(), row.cliente(), row.referencia(), row.responsable())) return false;
        if (!FilterSupport.matchesExact(row.estado(), filters.getEstado())) return false;
        if (!FilterSupport.matchesExact(row.tipo(), filters.getTipo())) return false;
        if (!FilterSupport.matchesExact(row.formaPago(), filters.getFormaPago())) return false;
        if (filters.isSoloConSaldoOBloqueo()) {
            return row.estado().contains("Pendiente") || row.estado().contains("Bloquea") || row.estado().contains("Abonado");
        }
        return true;
    }

    private double parseMonto(String monto) {
        try { return Double.parseDouble(monto.replace("$", "").replace(",", "")); }
        catch (NumberFormatException e) { return 0; }
    }

    private List<CajaRowModel> buildMovimientosList() {
        return List.of(
                new CajaRowModel("MOV-001", "Sofia Ramirez", "CT-001", "Saldo de reparacion", "$35.00", "Pagado", "Efectivo", "16/04/2026", "Ana Ruiz"),
                new CajaRowModel("MOV-002", "Carlos Mendoza", "CT-002", "Anticipo tecnico", "$15.00", "Abonado", "Transferencia", "16/04/2026", "Ana Ruiz"),
                new CajaRowModel("MOV-003", "Diana Velez", "CT-003", "Saldo de reparacion", "$50.00", "Pendiente", "Mixto", "16/04/2026", "Laura Gomez"),
                new CajaRowModel("MOV-004", "Venta rapida #13", "VR-013", "Venta rapida", "$12.00", "Pagado", "Efectivo", "16/04/2026", "Ana Ruiz"),
                new CajaRowModel("MOV-005", "Ana Vera", "CT-004", "Saldo de reparacion", "$45.00", "Bloquea entrega", "Transferencia", "16/04/2026", "Carlos Mendoza"),
                new CajaRowModel("MOV-006", "Venta rapida #12", "VR-012", "Venta rapida", "$8.00", "Pagado", "Tarjeta", "15/04/2026", "Laura Gomez"),
                new CajaRowModel("MOV-007", "Maria Leon", "CT-005", "Pago completo", "$20.00", "Cerrado", "Efectivo", "14/04/2026", "Ana Ruiz"),
                new CajaRowModel("MOV-008", "Cierre diario 14/04", "CIERRE-14", "Cierre diario", "$280.00", "Cerrado", "Mixto", "14/04/2026", "Ana Ruiz")
        );
    }
}
