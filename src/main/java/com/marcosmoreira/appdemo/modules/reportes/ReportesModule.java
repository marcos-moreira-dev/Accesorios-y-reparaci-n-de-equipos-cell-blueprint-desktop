package com.marcosmoreira.appdemo.modules.reportes;

import com.marcosmoreira.appdemo.app.module.AppModule;
import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.navigation.ModuleDescriptor;
import com.marcosmoreira.appdemo.core.ui.components.AppKpiCard;
import com.marcosmoreira.appdemo.core.ui.components.AppSectionCard;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import com.marcosmoreira.appdemo.core.ui.model.KpiCardModel;
import com.marcosmoreira.appdemo.core.ui.model.StatusTone;
import com.marcosmoreira.appdemo.core.util.PdfReportExporter;
import com.marcosmoreira.appdemo.domain.serviciotecnico.CasoTecnico;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.control.ScrollPane;
import javafx.stage.FileChooser;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ReportesModule implements AppModule {

    private final ModuleContext context;
    private final ModuleDescriptor descriptor;
    private final Node root;

    public ReportesModule(ModuleContext context, ModuleDescriptor descriptor) {
        this.context = context;
        this.descriptor = descriptor;
        this.root = buildRoot();
    }

    @Override public ModuleDescriptor descriptor() { return descriptor; }
    @Override public Node root() { return root; }

    @Override
    public void onEnter() {
        context.appContext().statusBarService().showMessage("Reportes", "Lectura ejecutiva y operacional del demo");
    }

    private Node buildRoot() {
        BorderPane rootPane = new BorderPane();
        rootPane.setPadding(new Insets(24));
        rootPane.getStyleClass().add("app-module-scaffold");

        VBox content = new VBox(16);
        content.getChildren().addAll(kpiRow(), casosCard(), comercialCard(), inventarioCard(), exportButtons());

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.getStyleClass().add("app-module-scroll");

        rootPane.setCenter(scrollPane);
        return rootPane;
    }

    private Node kpiRow() {
        HBox row = new HBox(12);
        row.getStyleClass().add("app-kpi-row");
        List<CasoTecnico> casos = context.appContext().demoStore().getCasosTecnicos();
        long pendientes = casos.stream().filter(c -> c.estado().contains("Pendiente") || c.estado().contains("Ingresado")).count();
        long enDiagnostico = casos.stream().filter(c -> c.estado().contains("diagnostico")).count();
        long listos = casos.stream().filter(c -> c.estado().contains("Listo") || c.estado().contains("Entrega")).count();

        row.getChildren().addAll(
                new AppKpiCard(new KpiCardModel("Casos totales", String.valueOf(casos.size()), "Todos los casos", StatusTone.INFO)),
                new AppKpiCard(new KpiCardModel("Pendientes", String.valueOf(pendientes), "Requieren atencion", StatusTone.WARNING)),
                new AppKpiCard(new KpiCardModel("En diagnostico", String.valueOf(enDiagnostico), "En evaluacion", StatusTone.NEUTRAL)),
                new AppKpiCard(new KpiCardModel("Listos para entrega", String.valueOf(listos), "Para notificar", StatusTone.SUCCESS))
        );
        return row;
    }

    private Node casosCard() {
        AppSectionCard card = new AppSectionCard("Resumen de casos tecnicos");
        List<CasoTecnico> casos = context.appContext().demoStore().getCasosTecnicos();

        VBox casosList = new VBox(6);
        for (CasoTecnico c : casos) {
            HBox row = new HBox(12);
            row.setPadding(new Insets(4, 0, 4, 0));
            Label idLabel = new Label(c.casoId());
            idLabel.getStyleClass().add("section-card-text");
            idLabel.setStyle("-fx-font-weight: bold;");
            Label descLabel = new Label(c.cliente() + " - " + c.equipo() + " - " + c.estado());
            descLabel.setWrapText(true);
            descLabel.getStyleClass().add("section-card-text");
            row.getChildren().addAll(idLabel, descLabel);
            casosList.getChildren().add(row);
        }
        card.add(casosList);
        return card;
    }

    private Node comercialCard() {
        AppSectionCard card = new AppSectionCard("Operacion comercial");
        card.add(new Label("48 clientes registrados en seed base"));
        card.add(new Label("13 ventas registradas en demo"));
        card.add(new Label("5 accesorios en catalogo activo"));
        card.getChildren().forEach(n -> { if (n instanceof Label l) { l.setWrapText(true); l.getStyleClass().add("section-card-text"); }});
        return card;
    }

    private Node inventarioCard() {
        AppSectionCard card = new AppSectionCard("Inventario y repuestos");
        card.add(new Label("64 repuestos disponibles en seed base"));
        card.add(new Label("1 item sin stock: Bateria Redmi Note 12"));
        card.add(new Label("1 insumo critico: Alcohol isopropilico"));
        card.getChildren().forEach(n -> { if (n instanceof Label l) { l.setWrapText(true); l.getStyleClass().add("section-card-text"); }});
        return card;
    }

    private Node exportButtons() {
        HBox buttonsRow = new HBox(12);
        buttonsRow.setAlignment(javafx.geometry.Pos.CENTER_LEFT);

        AppButton exportCasosPdf = AppButton.primary("Exportar casos a PDF");
        exportCasosPdf.setOnAction(e -> exportCasosReport());

        AppButton exportGeneralPdf = AppButton.secondary("Exportar reporte general a PDF");
        exportGeneralPdf.setOnAction(e -> exportGeneralReport());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        buttonsRow.getChildren().addAll(exportCasosPdf, exportGeneralPdf, spacer);
        return buttonsRow;
    }

    private void exportCasosReport() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Guardar reporte de casos");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF Files", "*.pdf"));
        fileChooser.setInitialFileName("AppDemo_casos_" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")) + ".pdf");

        File file = fileChooser.showSaveDialog(null);
        if (file == null) return;

        try {
            List<String> headers = List.of("Caso", "Cliente", "Equipo", "Estado", "Prioridad", "Fecha Ingreso", "Tecnico");
            List<List<String>> rows = new ArrayList<>();
            for (CasoTecnico c : context.appContext().demoStore().getCasosTecnicos()) {
                rows.add(List.of(
                        c.casoId(),
                        c.cliente(),
                        c.equipo(),
                        c.estado(),
                        c.prioridad(),
                        c.fechaIngreso().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                        c.tecnicoSugerido()
                ));
            }

            PdfReportExporter.exportReport(
                    file.getAbsolutePath(),
                    "AppDemo - Reporte de Casos Tecnicos",
                    "Listado completo de casos registrados en el sistema demo",
                    headers,
                    rows
            );

            context.appContext().statusBarService().showMessage("Reporte exportado", file.getName());
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error al exportar");
            alert.setHeaderText("No se pudo generar el PDF");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    private void exportGeneralReport() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Guardar reporte general");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF Files", "*.pdf"));
        fileChooser.setInitialFileName("AppDemo_general_" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")) + ".pdf");

        File file = fileChooser.showSaveDialog(null);
        if (file == null) return;

        try {
            List<String> headers = List.of("Metrica", "Valor", "Detalle");
            List<CasoTecnico> casos = context.appContext().demoStore().getCasosTecnicos();
            long pendientes = casos.stream().filter(c -> c.estado().contains("Pendiente") || c.estado().contains("Ingresado")).count();
            long enDiagnostico = casos.stream().filter(c -> c.estado().contains("diagnostico")).count();
            long listos = casos.stream().filter(c -> c.estado().contains("Listo") || c.estado().contains("Entrega")).count();

            List<List<String>> rows = List.of(
                    List.of("Casos totales", String.valueOf(casos.size()), "Todos los casos registrados"),
                    List.of("Pendientes", String.valueOf(pendientes), "Requieren atencion inmediata"),
                    List.of("En diagnostico", String.valueOf(enDiagnostico), "En evaluacion tecnica"),
                    List.of("Listos para entrega", String.valueOf(listos), "Para notificar al cliente"),
                    List.of("Clientes", "48", "Seed base de clientes"),
                    List.of("Ventas", "13", "Ventas registradas en demo"),
                    List.of("Repuestos", "64", "Repuestos disponibles")
            );

            PdfReportExporter.exportReport(
                    file.getAbsolutePath(),
                    "AppDemo - Reporte General Ejecutivo",
                    "Resumen operativo del sistema demo",
                    headers,
                    rows
            );

            context.appContext().statusBarService().showMessage("Reporte general exportado", file.getName());
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error al exportar");
            alert.setHeaderText("No se pudo generar el PDF");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }
}
