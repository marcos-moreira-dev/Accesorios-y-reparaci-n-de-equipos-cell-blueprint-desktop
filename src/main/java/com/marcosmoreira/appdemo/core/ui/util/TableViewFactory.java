package com.marcosmoreira.appdemo.core.ui.util;

import javafx.beans.value.ObservableValue;
import javafx.scene.control.TableColumn;
import javafx.util.Callback;

public final class TableViewFactory {

    private TableViewFactory() {
    }

    public static <S, T> TableColumn<S, T> createColumn(String title, double minWidth, double prefWidth) {
        TableColumn<S, T> column = new TableColumn<>(title);
        column.setMinWidth(minWidth);
        column.setPrefWidth(prefWidth);
        column.setResizable(true);
        return column;
    }

    @SuppressWarnings("unchecked")
    public static <S, T> TableColumn<S, T> createColumn(
            String title,
            double minWidth,
            double prefWidth,
            Callback<TableColumn.CellDataFeatures<S, T>, ObservableValue<T>> valueFactory
    ) {
        TableColumn<S, T> column = createColumn(title, minWidth, prefWidth);
        column.setCellValueFactory(valueFactory);
        return column;
    }
}
