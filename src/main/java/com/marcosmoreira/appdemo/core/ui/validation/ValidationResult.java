package com.marcosmoreira.appdemo.core.ui.validation;

/**
 * Resultado de una validación de campo.
 * Contiene el estado de validez y el mensaje de error asociado.
 */
public record ValidationResult(boolean valid, String errorMessage) {

    /**
     * Crea un resultado de validación exitoso.
     *
     * @return resultado válido sin mensaje de error
     */
    public static ValidationResult ok() {
        return new ValidationResult(true, null);
    }

    /**
     * Crea un resultado de validación fallido.
     *
     * @param message el mensaje de error descriptivo
     * @return resultado inválido con mensaje de error
     */
    public static ValidationResult error(String message) {
        return new ValidationResult(false, message);
    }
}
