package com.marcosmoreira.appdemo.modules.notificaciones;

import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.core.query.FilterSupport;
import com.marcosmoreira.appdemo.core.query.PageRequest;
import com.marcosmoreira.appdemo.core.query.PageResult;
import com.marcosmoreira.appdemo.core.query.PaginationHelper;
import com.marcosmoreira.appdemo.domain.serviciotecnico.CasoTecnico;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class NotificacionesFacade {

    private static final List<String> ESTADOS = List.of(
            "Todos", "Enviado", "Pendiente", "Leido", "Sin respuesta", "Reintentar", "Fallido"
    );

    private static final List<String> CANALES = List.of(
            "Todos", "WhatsApp", "SMS", "Email", "Llamada"
    );

    private final ModuleContext context;

    public NotificacionesFacade(ModuleContext context) { this.context = context; }

    public PageResult<NotificacionesRowModel> getNotificaciones(NotificacionesFilters filters, PageRequest pageRequest) {
        List<NotificacionesRowModel> filtered = buildNotificacionesList().stream()
                .filter(n -> matchesFilters(n, filters))
                .sorted(Comparator.comparing(NotificacionesRowModel::fechaEnvio).reversed())
                .collect(Collectors.toList());
        return PaginationHelper.page(filtered, pageRequest);
    }

    public CasoTecnico findByCasoId(String casoId) {
        return context.appContext().demoStore().getCasosTecnicos().stream()
                .filter(c -> c.casoId().equals(casoId)).findFirst().orElse(null);
    }

    public List<String> estados() { return ESTADOS; }
    public List<String> canales() { return CANALES; }

    public List<String> casos() {
        return context.appContext().demoStore().getCasosTecnicos().stream()
                .map(CasoTecnico::casoId).distinct().sorted().collect(Collectors.toList());
    }

    private boolean matchesFilters(NotificacionesRowModel row, NotificacionesFilters filters) {
        if (!FilterSupport.matchesText(filters.getSearchText(), row.caso(), row.cliente(), row.observacion())) return false;
        if (!FilterSupport.matchesExact(row.estado(), filters.getEstado())) return false;
        if (!FilterSupport.matchesExact(row.canal(), filters.getCanal())) return false;
        if (filters.isSoloPendientes()) {
            return row.estado().equalsIgnoreCase("Pendiente") || row.estado().equalsIgnoreCase("Sin respuesta") || row.estado().equalsIgnoreCase("Reintentar");
        }
        return true;
    }

    private List<NotificacionesRowModel> buildNotificacionesList() {
        return List.of(
                new NotificacionesRowModel("CT-001", "Sofia Ramirez", "WhatsApp", "Enviado", "16/04/2026", "Si", "1", "Equipo listo para retiro"),
                new NotificacionesRowModel("CT-002", "Carlos Mendoza", "SMS", "Pendiente", "17/04/2026", "No", "1", "Esperando aprobacion de diagnostico"),
                new NotificacionesRowModel("CT-003", "Diana Velez", "Email", "Sin respuesta", "15/04/2026", "No", "2", "Cotizacion enviada, sin confirmacion"),
                new NotificacionesRowModel("CT-004", "Ana Vera", "Llamada", "Reintentar", "16/04/2026", "No", "3", "Cliente no contesta, dejar mensaje")
        );
    }
}
