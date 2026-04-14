package com.marcosmoreira.appdemo.core.ui.util;

import javafx.scene.Node;
import javafx.scene.text.Text;

/**
 * Fábrica de iconos para la aplicación.
 * Soporta tanto iconos SVG profesionales como iconos Unicode como fallback.
 *
 * <p>Uso recomendado:</p>
 * <pre>
 * // Icono SVG profesional (con fallback automático a Unicode)
 * Node icon = AppIcon.svg("INICIO");
 * </pre>
 *
 * @author AppDemo Team
 * @since 1.0.0
 */
public final class AppIcon {

    private AppIcon() {}

    // Constantes Unicode para fallback
    public static final String HOME = "\u2302";
    public static final String USERS = "\uD83D\uDC65";
    public static final String INBOX = "\uD83D\uDCE5";
    public static final String SEARCH = "\uD83D\uDD0D";
    public static final String TOOLS = "\uD83D\uDD27";
    public static final String PACKAGE = "\uD83D\uDCE6";
    public static final String TRUCK = "\uD83D\uDE9A";
    public static final String CHECK = "\u2705";
    public static final String BELL = "\uD83D\uDD14";
    public static final String CART = "\uD83D\uDED2";
    public static final String TAG = "\uD83C\uDFF7\uFE0F";
    public static final String WAREHOUSE = "\uD83C\uDFEC";
    public static final String CHART = "\uD83D\uDCCA";
    public static final String SHIELD = "\uD83D\uDEE1\uFE0F";
    public static final String GEAR = "\u2699\uFE0F";

    /**
     * Obtiene un icono para un módulo. Intenta cargar SVG, con fallback a Unicode.
     *
     * @param moduleId nombre del módulo (ej: "INICIO", "CLIENTES")
     * @return nodo del icono (SVG o Unicode)
     */
    public static Node svg(String moduleId) {
        String iconName = getIconName(moduleId);
        String unicode = getUnicode(moduleId);

        if ("DIAGNOSTICO".equals(moduleId) || "ENVIOS_A_TERCERO".equals(moduleId) || "ENTREGA".equals(moduleId)) {
            return of(unicode, 18);
        }

        try {
            Node svgNode = SvgIcon.load("/icons/" + iconName + ".svg", 18);
            svgNode.getStyleClass().add("sidebar-icon-svg");
            return svgNode;
        } catch (Exception e) {
            return of(unicode, 18);
        }
    }

    /**
     * Obtiene un icono Unicode directamente.
     *
     * @param unicode carácter Unicode del icono
     * @return nodo Text con el icono
     */
    public static Text unicode(String unicode) {
        return of(unicode, 16);
    }

    /**
     * Crea un nodo Text con un icono Unicode.
     *
     * @param unicode carácter Unicode
     * @param size tamaño en píxeles
     * @return nodo Text estilizado
     */
    public static Text of(String unicode, double size) {
        Text text = new Text(unicode);
        text.getStyleClass().add("app-icon");
        text.setStyle("-fx-font-size: " + size + "px;");
        return text;
    }

    private static String getIconName(String moduleId) {
        return switch (moduleId) {
            case "INICIO" -> "home";
            case "CLIENTES" -> "users";
            case "RECEPCION_TECNICA" -> "inbox";
            case "DIAGNOSTICO" -> "search";
            case "REPARACIONES" -> "tool";
            case "REPUESTOS" -> "package";
            case "ENVIOS_A_TERCERO" -> "truck";
            case "ENTREGA" -> "check-circle";
            case "NOTIFICACIONES" -> "bell";
            case "VENTA_RAPIDA" -> "shopping-cart";
            case "ACCESORIOS" -> "tag";
            case "INVENTARIO" -> "archive";
            case "REPORTES" -> "bar-chart-2";
            case "USUARIOS_Y_ROLES" -> "shield";
            case "CONFIGURACION" -> "settings";
            case "PROVEEDORES" -> "users";
            case "COMPRAS" -> "shopping-cart";
            case "CAJA" -> "shopping-cart";
            default -> "home";
        };
    }

    private static String getUnicode(String moduleId) {
        return switch (moduleId) {
            case "INICIO" -> HOME;
            case "CLIENTES" -> USERS;
            case "RECEPCION_TECNICA" -> INBOX;
            case "DIAGNOSTICO" -> "?";
            case "REPARACIONES" -> TOOLS;
            case "REPUESTOS" -> PACKAGE;
            case "ENVIOS_A_TERCERO" -> "?";
            case "ENTREGA" -> "?";
            case "NOTIFICACIONES" -> BELL;
            case "VENTA_RAPIDA" -> CART;
            case "ACCESORIOS" -> TAG;
            case "INVENTARIO" -> WAREHOUSE;
            case "REPORTES" -> CHART;
            case "USUARIOS_Y_ROLES" -> SHIELD;
            case "CONFIGURACION" -> GEAR;
            case "PROVEEDORES" -> TRUCK;
            case "COMPRAS" -> CART;
            case "CAJA" -> CART;
            default -> HOME;
        };
    }
}
