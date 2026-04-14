package com.marcosmoreira.appdemo.core.ui.util;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.scene.control.TableColumn;

import java.util.Comparator;
import java.util.function.Predicate;

/**
 * Utilidad para habilitar sorting y filtering en {@link javafx.scene.control.TableView}.
 * Proporciona métodos para configurar columnas ordenables y filtros dinámicos.
 *
 * <p>Ejemplo de uso:</p>
 * <pre>
 * ObservableList&lt;MyRow&gt; data = FXCollections.observableArrayList();
 * TableViewSorter&lt;MyRow&gt; sorter = new TableViewSorter&lt;&gt;(data);
 *
 * TableColumn&lt;MyRow, String&gt; nameColumn = new TableColumn&lt;&gt;("Nombre");
 * sorter.makeSortable(nameColumn);
 *
 * tableView.setItems(sorter.getSortedList());
 *
 * // Para filtrar:
 * sorter.setFilter(row -&gt; row.name().contains("buscar"));
 * </pre>
 *
 * @param <T> el tipo de fila de la tabla
 */
public class TableViewSorter<T> {

    private final ObservableList<T> sourceList;
    private final FilteredList<T> filteredList;
    private final SortedList<T> sortedList;

    /**
     * Crea un sorter para la lista de datos original.
     *
     * @param sourceList la lista original de datos
     */
    public TableViewSorter(ObservableList<T> sourceList) {
        this.sourceList = sourceList;
        this.filteredList = new FilteredList<>(sourceList, p -> true);
        this.sortedList = new SortedList<>(filteredList);
    }

    /**
     * Obtiene la lista ordenada que debe asignarse a la TableView.
     *
     * @return la lista ordenada y filtrada
     */
    public SortedList<T> getSortedList() {
        return sortedList;
    }

    /**
     * Obtiene la lista filtrada para acceso directo.
     *
     * @return la lista filtrada
     */
    public FilteredList<T> getFilteredList() {
        return filteredList;
    }

    /**
     * Configura una columna para que sea ordenable.
     * La columna debe tener su cellValueFactory configurado previamente.
     *
     * @param column la columna a configurar
     */
    public void makeSortable(TableColumn<T, ?> column) {
        column.setSortable(true);
    }

    /**
     * Establece un predicado de filtrado.
     *
     * @param predicate el predicado que determina qué filas se muestran
     */
    public void setFilter(Predicate<T> predicate) {
        filteredList.setPredicate(predicate != null ? predicate : p -> true);
    }

    /**
     * Limpia el filtro actual, mostrando todas las filas.
     */
    public void clearFilter() {
        filteredList.setPredicate(p -> true);
    }

    /**
     * Obtiene el número de filas visibles después del filtrado.
     *
     * @return el número de filas filtradas
     */
    public int getFilteredSize() {
        return filteredList.size();
    }

    /**
     * Obtiene el número total de filas en la lista original.
     *
     * @return el tamaño total
     */
    public int getTotalSize() {
        return sourceList.size();
    }
}
