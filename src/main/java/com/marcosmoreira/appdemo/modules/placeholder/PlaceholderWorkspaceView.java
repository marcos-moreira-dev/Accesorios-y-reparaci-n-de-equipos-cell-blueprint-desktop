package com.marcosmoreira.appdemo.modules.placeholder;

import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.module.WorkspaceView;
import com.marcosmoreira.appdemo.core.query.PageResult;
import com.marcosmoreira.appdemo.core.ui.components.AppEmptyState;
import com.marcosmoreira.appdemo.core.ui.components.AppFilterStrip;
import com.marcosmoreira.appdemo.core.ui.components.AppKpiCard;
import com.marcosmoreira.appdemo.core.ui.components.AppPaginationBar;
import com.marcosmoreira.appdemo.core.ui.components.AppSectionCard;
import com.marcosmoreira.appdemo.core.ui.components.AppStatusBadge;
import com.marcosmoreira.appdemo.core.ui.components.AppSummaryPanel;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import com.marcosmoreira.appdemo.core.ui.controls.AppSearchField;
import com.marcosmoreira.appdemo.core.ui.controls.AppToggleButton;
import com.marcosmoreira.appdemo.core.ui.model.KpiCardModel;
import com.marcosmoreira.appdemo.core.ui.model.StatusBadgeModel;
import com.marcosmoreira.appdemo.core.ui.model.StatusTone;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.util.List;

public class PlaceholderWorkspaceView implements WorkspaceView {

    private final ModuleContext context;

    public PlaceholderWorkspaceView(ModuleContext context) {
        this.context = context;
    }

    @Override
    public Node buildContent() {
        HBox kpiRow = new HBox(12,
                new AppKpiCard(new KpiCardModel("Clientes demo", "48", "Seed base disponible", StatusTone.INFO)),
                new AppKpiCard(new KpiCardModel("Casos demo", "27", "Memoria inicial cargada", StatusTone.SUCCESS)),
                new AppKpiCard(new KpiCardModel("Transversales", "OK", "Shell, query y App*", StatusTone.WARNING))
        );
        kpiRow.getStyleClass().add("app-kpi-row");

        AppSectionCard statusCard = new AppSectionCard("Estado actual del modulo");
        statusCard.add(
                new AppStatusBadge(StatusBadgeModel.info("Modulo registrado en navegacion")),
                new AppStatusBadge(StatusBadgeModel.neutral("Vista funcional pendiente")),
                wrapTextBlock(
                        "La base transversal del proyecto ya esta activa.",
                        "Este placeholder usa el scaffold, badges, KPI cards, filtros y summary panel compartidos.",
                        "El siguiente paso funcional recomendado sigue siendo Recepcion tecnica como modulo patron."
                )
        );

        AppEmptyState emptyState = new AppEmptyState(
                "Sin contenido especifico todavia",
                "Este host esta listo para reemplazarse por la vista real del modulo sin tocar la navegacion ni el shell."
        );
        emptyState.addAction(AppButton.primary("Implementar este modulo"));

        VBox mainContent = new VBox(16, kpiRow, statusCard, emptyState);
        HBox.setHgrow(mainContent, Priority.ALWAYS);
        mainContent.getStyleClass().add("module-placeholder-content");
        return mainContent;
    }

    @Override
    public Node buildFilters() {
        AppFilterStrip filterStrip = new AppFilterStrip();
        AppSearchField searchField = new AppSearchField("Buscar pieza transversal...");
        searchField.setPrefWidth(260);
        filterStrip.getChildren().addAll(
                searchField,
                AppButton.secondary("Filtros demo"),
                AppButton.secondary("Reset"),
                new AppStatusBadge(StatusBadgeModel.info("Shell + App*"))
        );
        return filterStrip;
    }

    @Override
    public Node buildSummary() {
        return AppSummaryPanel.builder()
                .title("Resumen transversal")
                .field("Modulo", context.descriptor().displayName())
                .field("Grupo", context.descriptor().group().displayName())
                .field("Navegacion", "Activa")
                .field("Shell", "Montado")
                .highlightedField("Proximo paso", nextFocus())
                .action(AppButton.secondary("Ver roadmap"))
                .action(AppButton.primary("Continuar base"))
                .build();
    }

    @Override
    public Node buildFooter() {
        AppPaginationBar footer = new AppPaginationBar();
        footer.setPageResult(new PageResult<>(List.of(context.descriptor()), 0, 20, 1));
        return footer;
    }

    @Override
    public Node buildSubmoduleStrip() {
        HBox submoduleStrip = new HBox(8,
                new AppToggleButton("Bandeja"),
                new AppToggleButton("Resumen"),
                new AppToggleButton("Acciones"));
        submoduleStrip.getStyleClass().add("app-submodule-strip");
        return submoduleStrip;
    }

    private VBox wrapTextBlock(String... lines) {
        VBox box = new VBox(6);
        box.getStyleClass().add("module-placeholder-text-block");

        for (String line : lines) {
            Label label = new Label(line);
            label.setWrapText(true);
            label.getStyleClass().add("section-card-text");
            box.getChildren().add(label);
        }
        return box;
    }

    private String nextFocus() {
        return context.descriptor().id() == com.marcosmoreira.appdemo.app.navigation.ModuleId.RECEPCION_TECNICA
                ? "Implementacion real inmediata"
                : "Esperar modulo patron";
    }
}
