package com.marcosmoreira.appdemo.app.navigation;

/**
 * Identificadores únicos de todos los módulos de la aplicación AppDemo.
 * Cada constante representa un módulo funcional completo.
 *
 * <p>Los módulos se agrupan en:</p>
 * <ul>
 *   <li><b>Principal:</b> INICIO</li>
 *   <li><b>Servicio técnico:</b> RECEPCION_TECNICA, DIAGNOSTICO, REPARACIONES, REPUESTOS, ENVIOS_A_TERCERO, ENTREGA, NOTIFICACIONES</li>
 *   <li><b>Operación comercial:</b> CLIENTES, ACCESORIOS, VENTA_RAPIDA, CAJA, INVENTARIO</li>
 *   <li><b>Gestión:</b> PROVEEDORES, COMPRAS, REPORTES, USUARIOS_Y_ROLES, CONFIGURACION</li>
 * </ul>
 *
 * @author AppDemo Team
 * @since 1.0.0
 */
public enum ModuleId {
    /** Módulo de inicio con dashboard operativo. */
    INICIO,
    /** Recepción de equipos y apertura de casos técnicos. */
    RECEPCION_TECNICA,
    /** Diagnóstico técnico de equipos ingresados. */
    DIAGNOSTICO,
    /** Gestión de reparaciones y trabajos técnicos. */
    REPARACIONES,
    /** Administración de repuestos y piezas. */
    REPUESTOS,
    /** Seguimiento de envíos a terceros. */
    ENVIOS_A_TERCERO,
    /** Entrega de equipos reparados al cliente. */
    ENTREGA,
    /** Notificaciones al cliente sobre estado de casos. */
    NOTIFICACIONES,
    /** Gestión de clientes y su historial. */
    CLIENTES,
    /** Catálogo de accesorios comerciales. */
    ACCESORIOS,
    /** Venta rápida de accesorios y productos. */
    VENTA_RAPIDA,
    /** Caja y gestión de cobros. */
    CAJA,
    /** Inventario técnico y comercial. */
    INVENTARIO,
    /** Gestión de proveedores. */
    PROVEEDORES,
    /** Órdenes de compra y reposición. */
    COMPRAS,
    /** Reportes ejecutivos y operacionales. */
    REPORTES,
    /** Administración de usuarios y permisos. */
    USUARIOS_Y_ROLES,
    /** Configuración general del sistema. */
    CONFIGURACION
}
