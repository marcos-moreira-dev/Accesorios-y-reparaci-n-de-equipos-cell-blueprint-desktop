package com.marcosmoreira.appdemo.app.navigation;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public final class ModuleRegistry {

    private static final List<ModuleGroup> GROUP_ORDER = List.of(
            ModuleGroup.PRINCIPAL,
            ModuleGroup.SERVICIO_TECNICO,
            ModuleGroup.COMERCIAL,
            ModuleGroup.GESTION
    );

    private static final List<ModuleDescriptor> MODULES = List.of(
            new ModuleDescriptor(ModuleId.INICIO, "Inicio", "Resumen operativo del negocio y del dia", ModuleGroup.PRINCIPAL),

            new ModuleDescriptor(ModuleId.RECEPCION_TECNICA, "Recepcion tecnica", "Ingreso de equipos y apertura de casos", ModuleGroup.SERVICIO_TECNICO),
            new ModuleDescriptor(ModuleId.DIAGNOSTICO, "Diagnostico", "Hallazgos tecnicos, riesgo y decision inicial", ModuleGroup.SERVICIO_TECNICO),
            new ModuleDescriptor(ModuleId.REPARACIONES, "Reparaciones", "Intervenciones, pruebas y bloqueos del caso", ModuleGroup.SERVICIO_TECNICO),
            new ModuleDescriptor(ModuleId.REPUESTOS, "Repuestos", "Reserva, uso y solicitud de piezas", ModuleGroup.SERVICIO_TECNICO),
            new ModuleDescriptor(ModuleId.ENVIOS_A_TERCERO, "Envios a tercero", "Seguimiento de casos y trabajos externos", ModuleGroup.SERVICIO_TECNICO),
            new ModuleDescriptor(ModuleId.ENTREGA, "Entrega", "Liberacion del caso y cierre con el cliente", ModuleGroup.SERVICIO_TECNICO),
            new ModuleDescriptor(ModuleId.NOTIFICACIONES, "Notificaciones", "Trazabilidad de avisos al cliente y operacion", ModuleGroup.SERVICIO_TECNICO),

            new ModuleDescriptor(ModuleId.CLIENTES, "Clientes", "Vista unificada del historial tecnico y comercial", ModuleGroup.COMERCIAL),
            new ModuleDescriptor(ModuleId.ACCESORIOS, "Accesorios", "Catalogo comercial de venta complementaria", ModuleGroup.COMERCIAL),
            new ModuleDescriptor(ModuleId.VENTA_RAPIDA, "Venta rapida", "Venta agil con carrito y cobro", ModuleGroup.COMERCIAL),
            new ModuleDescriptor(ModuleId.CAJA, "Caja", "Cobros, abonos y resumen de caja del dia", ModuleGroup.COMERCIAL),
            new ModuleDescriptor(ModuleId.INVENTARIO, "Inventario", "Disponibilidad, ajustes y stock critico", ModuleGroup.COMERCIAL),

            new ModuleDescriptor(ModuleId.PROVEEDORES, "Proveedores", "Relacion operativa con terceros y abastecimiento", ModuleGroup.GESTION),
            new ModuleDescriptor(ModuleId.COMPRAS, "Compras", "Pedidos, recepciones y reposicion", ModuleGroup.GESTION),
            new ModuleDescriptor(ModuleId.REPORTES, "Reportes", "Lectura ejecutiva y operacional del demo", ModuleGroup.GESTION),
            new ModuleDescriptor(ModuleId.USUARIOS_Y_ROLES, "Usuarios y roles", "Accesos y permisos de operacion", ModuleGroup.GESTION),
            new ModuleDescriptor(ModuleId.CONFIGURACION, "Configuracion", "Parametros generales del sistema demo", ModuleGroup.GESTION)
    );

    private static final Map<ModuleId, ModuleDescriptor> BY_ID = indexById();

    private ModuleRegistry() {
    }

    public static List<ModuleGroup> groups() {
        return GROUP_ORDER;
    }

    public static List<ModuleDescriptor> all() {
        return MODULES;
    }

    public static List<ModuleDescriptor> byGroup(ModuleGroup group) {
        return MODULES.stream()
                .filter(descriptor -> descriptor.group() == group)
                .toList();
    }

    public static ModuleDescriptor get(ModuleId moduleId) {
        return Objects.requireNonNull(BY_ID.get(moduleId), () -> "Modulo no registrado: " + moduleId);
    }

    private static Map<ModuleId, ModuleDescriptor> indexById() {
        Map<ModuleId, ModuleDescriptor> index = new EnumMap<>(ModuleId.class);
        index.putAll(MODULES.stream().collect(Collectors.toMap(ModuleDescriptor::id, descriptor -> descriptor)));
        return index;
    }
}
