package com.marcosmoreira.appdemo.core.ui.validation;

import java.util.function.Predicate;

/**
 * Utilidad para validación de campos de formulario en tiempo real.
 * Proporciona reglas de validación comunes y permite combinarlas.
 *
 * <p>Ejemplo de uso:</p>
 * <pre>
 * Validator.required("El cliente es obligatorio")
 *     .and(Validator.minLength(3, "Mínimo 3 caracteres"))
 *     .validate(textField.getText());
 * </pre>
 */
public final class Validator {

    private Validator() {}

    /**
     * Crea una regla que valida que el campo no esté vacío.
     *
     * @param errorMessage mensaje de error si el campo está vacío
     * @return regla de validación
     */
    public static ValidationRule required(String errorMessage) {
        return value -> {
            if (value == null || value.trim().isEmpty()) {
                return ValidationResult.error(errorMessage);
            }
            return ValidationResult.ok();
        };
    }

    /**
     * Crea una regla que valida la longitud mínima del campo.
     *
     * @param minLength longitud mínima requerida
     * @param errorMessage mensaje de error si no cumple
     * @return regla de validación
     */
    public static ValidationRule minLength(int minLength, String errorMessage) {
        return value -> {
            if (value != null && value.length() < minLength) {
                return ValidationResult.error(errorMessage);
            }
            return ValidationResult.ok();
        };
    }

    /**
     * Crea una regla que valida la longitud máxima del campo.
     *
     * @param maxLength longitud máxima permitida
     * @param errorMessage mensaje de error si no cumple
     * @return regla de validación
     */
    public static ValidationRule maxLength(int maxLength, String errorMessage) {
        return value -> {
            if (value != null && value.length() > maxLength) {
                return ValidationResult.error(errorMessage);
            }
            return ValidationResult.ok();
        };
    }

    /**
     * Crea una regla que valida un patrón regex.
     *
     * @param pattern expresión regular a cumplir
     * @param errorMessage mensaje de error si no cumple
     * @return regla de validación
     */
    public static ValidationRule pattern(String pattern, String errorMessage) {
        return value -> {
            if (value != null && !value.matches(pattern)) {
                return ValidationResult.error(errorMessage);
            }
            return ValidationResult.ok();
        };
    }

    /**
     * Crea una regla que valida que el campo sea numérico.
     *
     * @param errorMessage mensaje de error si no es numérico
     * @return regla de validación
     */
    public static ValidationRule numeric(String errorMessage) {
        return value -> {
            if (value != null && !value.trim().isEmpty()) {
                try {
                    Double.parseDouble(value.trim());
                    return ValidationResult.ok();
                } catch (NumberFormatException e) {
                    return ValidationResult.error(errorMessage);
                }
            }
            return ValidationResult.ok();
        };
    }

    /**
     * Crea una regla personalizada.
     *
     * @param predicate condición que debe cumplir el valor
     * @param errorMessage mensaje de error si no cumple
     * @return regla de validación
     */
    public static ValidationRule custom(Predicate<String> predicate, String errorMessage) {
        return value -> {
            if (value != null && !predicate.test(value)) {
                return ValidationResult.error(errorMessage);
            }
            return ValidationResult.ok();
        };
    }

    /**
     * Interfaz funcional para reglas de validación.
     */
    @FunctionalInterface
    public interface ValidationRule {
        /**
         * Valida un valor y retorna el resultado.
         *
         * @param value el valor a validar
         * @return resultado de la validación
         */
        ValidationResult validate(String value);

        /**
         * Combina esta regla con otra usando AND lógico.
         *
         * @param other la otra regla a combinar
         * @return regla combinada
         */
        default ValidationRule and(ValidationRule other) {
            return value -> {
                ValidationResult result1 = this.validate(value);
                if (!result1.valid()) {
                    return result1;
                }
                return other.validate(value);
            };
        }
    }
}
