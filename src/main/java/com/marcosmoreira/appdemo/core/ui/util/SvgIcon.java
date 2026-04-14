package com.marcosmoreira.appdemo.core.ui.util;

import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.shape.Path;
import javafx.scene.shape.SVGPath;

import java.io.InputStream;
import java.util.Objects;

/**
 * Utilidad para cargar iconos SVG como nodos JavaFX.
 * Permite usar iconos vectoriales profesionales en lugar de Unicode.
 *
 * <p>Ejemplo de uso:</p>
 * <pre>
 * Node homeIcon = SvgIcon.load("/icons/home.svg");
 * homeIcon.getStyleClass().add("sidebar-icon");
 * </pre>
 */
public final class SvgIcon {

    private SvgIcon() {}

    /**
     * Carga un icono SVG desde el classpath.
     *
     * @param resourcePath ruta del recurso SVG (ej: "/icons/home.svg")
     * @return el nodo JavaFX que representa el icono
     * @throws IllegalArgumentException si el recurso no se encuentra
     */
    public static Node load(String resourcePath) {
        InputStream stream = SvgIcon.class.getResourceAsStream(resourcePath);
        if (stream == null) {
            throw new IllegalArgumentException("Icono SVG no encontrado: " + resourcePath);
        }

        try {
            String content = new String(stream.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
            SVGPath svgPath = new SVGPath();
            svgPath.setContent(extractPathData(content));
            svgPath.getStyleClass().add("app-svg-icon");
            return svgPath;
        } catch (Exception e) {
            throw new RuntimeException("Error al cargar icono SVG: " + resourcePath, e);
        }
    }

    /**
     * Carga un icono SVG con tamaño personalizado.
     *
     * @param resourcePath ruta del recurso SVG
     * @param size tamaño en píxeles
     * @return el nodo JavaFX escalado
     */
    public static Node load(String resourcePath, double size) {
        Node icon = load(resourcePath);
        icon.setScaleX(size / 24);
        icon.setScaleY(size / 24);
        return icon;
    }

    private static String extractPathData(String svgContent) {
        int pathStart = svgContent.indexOf("d=\"");
        if (pathStart == -1) {
            pathStart = svgContent.indexOf("d='");
        }
        if (pathStart == -1) {
            return "";
        }

        int dataStart = pathStart + 3;
        int dataEnd = svgContent.indexOf("\"", dataStart);
        if (dataEnd == -1) {
            dataEnd = svgContent.indexOf("'", dataStart);
        }
        if (dataEnd == -1) {
            return "";
        }

        return svgContent.substring(dataStart, dataEnd);
    }
}
