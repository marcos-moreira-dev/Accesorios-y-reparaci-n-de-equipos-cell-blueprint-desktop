package com.marcosmoreira.appdemo.core.ui.components;

import com.marcosmoreira.appdemo.core.query.PageResult;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import com.marcosmoreira.appdemo.core.ui.controls.ButtonVariant;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public class AppPaginationBar extends HBox {

    private final Label recordsLabel = new Label("Mostrando 0 de 0 registros");
    private final Label pageLabel = new Label("Pagina 1 de 1");
    private final AppButton prevButton = new AppButton("Anterior");
    private final AppButton nextButton = new AppButton("Siguiente");

    private Runnable onPrev;
    private Runnable onNext;
    private int pageIndex;
    private int totalPages = 1;

    public AppPaginationBar() {
        super(12);
        getStyleClass().add("app-pagination-bar");

        recordsLabel.getStyleClass().add("app-pagination-records");
        pageLabel.getStyleClass().add("app-pagination-page");
        prevButton.setVariant(ButtonVariant.TOOLBAR);
        nextButton.setVariant(ButtonVariant.TOOLBAR);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        prevButton.setOnAction(event -> triggerPrev());
        nextButton.setOnAction(event -> triggerNext());

        getChildren().addAll(recordsLabel, pageLabel, spacer, prevButton, nextButton);
        updateButtons();
    }

    public void setPage(int pageIndex, int totalPages, int totalItems, int pageSize) {
        this.pageIndex = Math.max(0, pageIndex);
        this.totalPages = Math.max(1, totalPages);

        int start = totalItems == 0 ? 0 : (this.pageIndex * pageSize) + 1;
        int end = totalItems == 0 ? 0 : Math.min((this.pageIndex + 1) * pageSize, totalItems);

        recordsLabel.setText(String.format("Mostrando %d-%d de %d registros", start, end, totalItems));
        pageLabel.setText(String.format("Pagina %d de %d", this.pageIndex + 1, this.totalPages));
        updateButtons();
    }

    public void setPageResult(PageResult<?> result) {
        setPage(result.getPageIndex(), Math.max(1, result.getTotalPages()), result.getTotalItems(), result.getPageSize());
    }

    public void setOnPrev(Runnable onPrev) {
        this.onPrev = onPrev;
    }

    public void setOnNext(Runnable onNext) {
        this.onNext = onNext;
    }

    private void triggerPrev() {
        if (pageIndex > 0) {
            pageIndex--;
            updateButtons();
            if (onPrev != null) {
                onPrev.run();
            }
        }
    }

    private void triggerNext() {
        if (pageIndex + 1 < totalPages) {
            pageIndex++;
            updateButtons();
            if (onNext != null) {
                onNext.run();
            }
        }
    }

    private void updateButtons() {
        prevButton.setDisable(pageIndex <= 0);
        nextButton.setDisable(pageIndex + 1 >= totalPages);
    }
}
