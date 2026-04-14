package com.marcosmoreira.appdemo.app.dialog;

/**
 * Tipos de diálogos modales disponibles en el sistema.
 * Cada tipo define el conjunto de botones y el comportamiento por defecto.
 */
public enum DialogType {
    /** Diálogo de información con botón OK. */
    INFO,
    /** Diálogo de confirmación con botones Sí/No. */
    CONFIRM,
    /** Diálogo de advertencia con botón OK. */
    WARNING,
    /** Diálogo de error con botón OK. */
    ERROR,
    /** Diálogo de entrada de texto con campo de texto. */
    INPUT,
    /** Diálogo personalizado con contenido definido por el usuario. */
    CUSTOM
}
