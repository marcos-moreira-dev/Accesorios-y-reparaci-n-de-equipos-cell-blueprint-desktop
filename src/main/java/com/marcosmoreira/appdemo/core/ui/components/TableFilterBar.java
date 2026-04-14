package com.marcosmoreira.appdemo.core.ui.components;

import com.marcosmoreira.appdemo.core.ui.controls.AppTextField;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

/**
 * Barra de filtros inline para tablas.
 * Permite filtrar columnas específicas con campos de texto.
 *
 * <p>Ejemplo de uso:</p>
 * <pre>
 * TableFilterBar filterBar = new TableFilterBar();
 * filterBar.addFilter("Cliente", text -&gt; row.cliente().contains(text));
 * filterBar.addFilter("Estado", text -&gt; row.estado().contains(text));
 *
 * // Obtener predicado combinado:
 * Predicate&lt;MyRow&gt; combined = filterBar.getCombinedPredicate();
 * </pre>
 */
public class TableFilterBar extends HBox {

    /**
     * Crea una barra de filtros vacía.
     */
    public TableFilterBar() {
        super(10);
        setPadding(new Insets(8, 0, 8, 0));
        getStyleClass().add("app-table-filter-bar");
    }

    /**
     * Agrega un filtro de texto para una columna.
     *
     * @param columnName nombre de la columna a filtrar
     * @param <T> tipo de fila de la tabla
     */
    public <T> void addFilter(String columnName) {
        Label label = new Label(columnName + ":");
        label.getStyleClass().add("table-filter-label");

        AppTextField filterField = new AppTextField();
        filterField.setPromptText("Filtrar " + columnName.toLowerCase() + "...");
        filterField.setPrefWidth(140);
        filterField.getStyleClass().add("table-filter-field");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        getChildren().addAll(label, filterField, spacer);
    }

    /**
     * Agrega un filtro con callback personalizado.
     *
     * @param columnName nombre de la columna
     * @param onFilterChange callback que recibe el texto del filtro
     */
    public void addFilter(String columnName, java.util.function.Consumer<String> onFilterChange) {
        Label label = new Label(columnName + ":");
        label.getStyleClass().add("table-filter-label");

        AppTextField filterField = new AppTextField();
        filterField.setPromptText("Filtrar " + columnName.toLowerCase() + "...");
        filterField.setPrefWidth(140);
        filterField.getStyleClass().add("table-filter-field");
        filterField.textProperty().addListener((obs, oldVal, newVal) -> onFilterChange.accept(newVal));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        getChildren().addAll(label, filterField, spacer);
    }

    /**
     * Limpia todos los campos de filtro.
     */
    public void clearFilters() {
        getChildren().stream()
                .filter(node -> node instanceof AppTextField)
                .map(node -> (AppTextField) node)
                .forEach(AppTextField::clear);
    }
}
