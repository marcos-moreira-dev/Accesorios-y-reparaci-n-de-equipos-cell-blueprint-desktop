package com.marcosmoreira.appdemo.modules.clientes;

import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.core.query.FilterSupport;
import com.marcosmoreira.appdemo.core.query.PageRequest;
import com.marcosmoreira.appdemo.core.query.PageResult;
import com.marcosmoreira.appdemo.core.query.PaginationHelper;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ClientesFacade {

    private static final List<String> CANALES = List.of("Todos", "WhatsApp", "SMS", "Email", "Llamada");
    private static final List<String> SUCURSALES = List.of("Todas", "Matriz Centro", "Norte Mall", "Sur Express");

    private final ModuleContext context;

    public ClientesFacade(ModuleContext context) { this.context = context; }

    public PageResult<ClientesRowModel> getClientes(ClientesFilters filters, PageRequest pageRequest) {
        List<ClientesRowModel> filtered = buildClientesList().stream()
                .filter(c -> matchesFilters(c, filters))
                .sorted(Comparator.comparing(ClientesRowModel::cliente))
                .collect(Collectors.toList());
        return PaginationHelper.page(filtered, pageRequest);
    }

    public List<String> canales() { return CANALES; }
    public List<String> sucursales() { return SUCURSALES; }

    private boolean matchesFilters(ClientesRowModel row, ClientesFilters filters) {
        if (!FilterSupport.matchesText(filters.getSearchText(), row.cliente(), row.telefono(), row.whatsapp())) return false;
        if (!FilterSupport.matchesExact(row.canalPreferido(), filters.getCanal())) return false;
        return true;
    }

    private List<ClientesRowModel> buildClientesList() {
        return List.of(
                new ClientesRowModel("Sofia Ramirez", "099000111", "099000111", "WhatsApp", "1", "Sin saldo", "16/04/2026", "Matriz Centro"),
                new ClientesRowModel("Carlos Mendoza", "098112233", "098112233", "SMS", "1", "Pendiente", "16/04/2026", "Norte Mall"),
                new ClientesRowModel("Diana Velez", "097445566", "097445566", "Email", "1", "Pendiente", "15/04/2026", "Matriz Centro"),
                new ClientesRowModel("Ana Vera", "096778899", "096778899", "Llamada", "1", "Pendiente", "15/04/2026", "Sur Express"),
                new ClientesRowModel("Maria Leon", "095331122", "095331122", "WhatsApp", "0", "Sin saldo", "14/04/2026", "Matriz Centro")
        );
    }
}
