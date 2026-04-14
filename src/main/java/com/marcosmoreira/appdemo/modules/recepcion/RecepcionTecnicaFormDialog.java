package com.marcosmoreira.appdemo.modules.recepcion;

import com.marcosmoreira.appdemo.core.ui.components.AppFormField;
import com.marcosmoreira.appdemo.core.ui.components.AppSectionCard;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import com.marcosmoreira.appdemo.core.ui.controls.AppCheckBox;
import com.marcosmoreira.appdemo.core.ui.controls.AppComboBox;
import com.marcosmoreira.appdemo.core.ui.controls.AppDatePicker;
import com.marcosmoreira.appdemo.core.ui.controls.AppTextArea;
import com.marcosmoreira.appdemo.core.ui.controls.AppTextField;
import com.marcosmoreira.appdemo.core.ui.controls.ButtonVariant;
import com.marcosmoreira.appdemo.domain.serviciotecnico.CasoTecnico;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.time.LocalDate;
import java.util.List;

public class RecepcionTecnicaFormDialog {

    private final AppTextField clienteField = new AppTextField();
    private final AppTextField telefonoField = new AppTextField();
    private final AppTextField tipoEquipoField = new AppTextField();
    private final AppTextField marcaField = new AppTextField();
    private final AppTextField modeloField = new AppTextField();
    private final AppTextField identificacionField = new AppTextField();
    private final AppTextField accesoriosField = new AppTextField();
    private final AppTextArea fallaField = new AppTextArea();
    private final AppTextArea observacionField = new AppTextArea();
    private final AppComboBox<String> estadoCombo = new AppComboBox<>();
    private final AppComboBox<String> prioridadCombo = new AppComboBox<>();
    private final AppComboBox<String> recibidoPorCombo = new AppComboBox<>();
    private final AppComboBox<String> sucursalCombo = new AppComboBox<>();
    private final AppComboBox<String> siguientePasoCombo = new AppComboBox<>();
    private final AppComboBox<String> tecnicoCombo = new AppComboBox<>();
    private final AppDatePicker fechaPromesaPicker = new AppDatePicker();
    private final AppCheckBox pantallaRotaCheck = new AppCheckBox("Pantalla rota");
    private final AppCheckBox golpesCheck = new AppCheckBox("Golpes visibles");
    private final AppCheckBox humedadCheck = new AppCheckBox("Humedad visible");
    private final AppCheckBox bloqueadoCheck = new AppCheckBox("Bloqueado");
    private final AppCheckBox consentimientoCheck = new AppCheckBox("Acepta revision tecnica y reconoce estado de ingreso");
    private final AppComboBox<String> enciendeCombo = new AppComboBox<>();
    private final AppComboBox<String> cargaCombo = new AppComboBox<>();

    private CasoTecnico result;

    public RecepcionTecnicaFormDialog(Stage owner, RecepcionTecnicaFacade facade) {
        Stage dialog = new Stage();
        dialog.initOwner(owner);
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.initStyle(StageStyle.DECORATED);
        dialog.setTitle("Nuevo ingreso tecnico");

        configureFields(facade);

        VBox root = new VBox(0);
        root.getStyleClass().add("dialog-root");

        VBox headerBox = new VBox(4);
        headerBox.setPadding(new Insets(20, 24, 16, 24));
        headerBox.getStyleClass().add("dialog-header");

        javafx.scene.control.Label titleLabel = new javafx.scene.control.Label("Nuevo ingreso tecnico");
        titleLabel.getStyleClass().add("dialog-title");

        javafx.scene.control.Label subtitleLabel = new javafx.scene.control.Label("Registrar el ingreso formal del equipo y abrir un caso tecnico");
        subtitleLabel.getStyleClass().add("dialog-subtitle");

        headerBox.getChildren().addAll(titleLabel, subtitleLabel);

        ScrollPane scrollPane = new ScrollPane(buildContent());
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefViewportWidth(720);
        scrollPane.setPrefViewportHeight(520);
        scrollPane.getStyleClass().add("dialog-scroll");

        HBox footerBox = new HBox(12);
        footerBox.setAlignment(Pos.CENTER_RIGHT);
        footerBox.setPadding(new Insets(16, 24, 20, 24));
        footerBox.getStyleClass().add("dialog-footer");

        AppButton cancelButton = AppButton.secondary("Cancelar");
        cancelButton.setOnAction(e -> dialog.close());

        AppButton saveButton = AppButton.primary("Guardar ingreso");
        saveButton.setOnAction(e -> {
            result = buildCase(facade.nextCaseId());
            dialog.close();
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        footerBox.getChildren().addAll(spacer, cancelButton, saveButton);

        root.getChildren().addAll(headerBox, scrollPane, footerBox);

        Scene scene = new Scene(root, 760, 640);
        scene.getStylesheets().addAll(
                getClass().getResource("/css/tokens.css").toExternalForm(),
                getClass().getResource("/css/theme-light.css").toExternalForm(),
                getClass().getResource("/css/base.css").toExternalForm(),
                getClass().getResource("/css/controls.css").toExternalForm(),
                getClass().getResource("/css/components.css").toExternalForm()
        );

        dialog.setScene(scene);
        dialog.showAndWait();
    }

    public CasoTecnico getResult() {
        return result;
    }

    private void configureFields(RecepcionTecnicaFacade facade) {
        estadoCombo.getItems().addAll(facade.estados().stream().filter(v -> !"Todos".equals(v)).toList());
        prioridadCombo.getItems().addAll(List.of("Alta", "Media", "Baja"));
        recibidoPorCombo.getItems().addAll(facade.recibidoPorOptions().stream().filter(v -> !"Todos".equals(v)).toList());
        sucursalCombo.getItems().addAll(facade.sucursales().stream().filter(v -> !"Todas".equals(v)).toList());
        tecnicoCombo.getItems().addAll(List.of("Tecnico Rivera", "Laura Gomez", "Carlos Mendoza", "Ana Vera"));
        siguientePasoCombo.getItems().addAll(List.of("Pasar a diagnostico", "Esperar aprobacion", "Solicitar revision externa", "Cancelar recepcion"));
        enciendeCombo.getItems().addAll(List.of("Si", "No"));
        cargaCombo.getItems().addAll(List.of("Normal", "Intermitente", "No carga"));

        estadoCombo.setValue("Ingresado");
        prioridadCombo.setValue("Media");
        recibidoPorCombo.setValue("Tecnico Rivera");
        sucursalCombo.setValue("Matriz Centro");
        tecnicoCombo.setValue("Tecnico Rivera");
        siguientePasoCombo.setValue("Pasar a diagnostico");
        enciendeCombo.setValue("Si");
        cargaCombo.setValue("Normal");
        fechaPromesaPicker.setValue(LocalDate.now().plusDays(2));

        fallaField.setPrefRowCount(3);
        observacionField.setPrefRowCount(3);
    }

    private VBox buildContent() {
        VBox root = new VBox(14);
        root.setPadding(new Insets(0, 24, 16, 24));

        root.getChildren().addAll(
                customerSection(),
                deviceSection(),
                checklistSection(),
                issueSection(),
                managementSection(),
                consentSection()
        );

        return root;
    }

    private AppSectionCard customerSection() {
        AppSectionCard card = new AppSectionCard("Datos del cliente");
        GridPane grid = baseGrid();
        grid.add(formField("Cliente", clienteField), 0, 0);
        grid.add(formField("Telefono", telefonoField), 1, 0);
        card.add(grid);
        return card;
    }

    private AppSectionCard deviceSection() {
        AppSectionCard card = new AppSectionCard("Identificacion del equipo");
        GridPane grid = baseGrid();
        grid.add(formField("Tipo de equipo", tipoEquipoField), 0, 0);
        grid.add(formField("Marca", marcaField), 1, 0);
        grid.add(formField("Modelo", modeloField), 0, 1);
        grid.add(formField("IMEI / Serial", identificacionField), 1, 1);
        card.add(grid);
        return card;
    }

    private AppSectionCard checklistSection() {
        AppSectionCard card = new AppSectionCard("Checklist de recepcion");
        GridPane grid = baseGrid();
        grid.add(formField("Enciende", enciendeCombo), 0, 0);
        grid.add(formField("Carga", cargaCombo), 1, 0);
        grid.add(formField("Accesorios recibidos", accesoriosField), 0, 1, 2, 1);

        VBox checks = new VBox(8, pantallaRotaCheck, golpesCheck, humedadCheck, bloqueadoCheck);
        checks.setPadding(new Insets(8, 0, 0, 0));
        card.add(grid, checks);
        return card;
    }

    private AppSectionCard issueSection() {
        AppSectionCard card = new AppSectionCard("Problema reportado y observaciones");
        GridPane grid = baseGrid();
        grid.add(formField("Falla reportada por el cliente", fallaField), 0, 0, 2, 1);
        grid.add(formField("Observacion inicial", observacionField), 0, 1, 2, 1);
        card.add(grid);
        return card;
    }

    private AppSectionCard managementSection() {
        AppSectionCard card = new AppSectionCard("Gestion inicial");
        GridPane grid = baseGrid();
        grid.add(formField("Estado inicial", estadoCombo), 0, 0);
        grid.add(formField("Prioridad", prioridadCombo), 1, 0);
        grid.add(formField("Recibido por", recibidoPorCombo), 0, 1);
        grid.add(formField("Sucursal", sucursalCombo), 1, 1);
        grid.add(formField("Tecnico sugerido", tecnicoCombo), 0, 2);
        grid.add(formField("Siguiente paso", siguientePasoCombo), 1, 2);
        grid.add(formField("Fecha promesa", fechaPromesaPicker), 0, 3);
        card.add(grid);
        return card;
    }

    private AppSectionCard consentSection() {
        AppSectionCard card = new AppSectionCard("Consentimiento y condiciones");
        VBox box = new VBox(8, consentimientoCheck);
        box.setPadding(new Insets(4, 0, 0, 0));
        card.add(box);
        return card;
    }

    private AppFormField formField(String label, javafx.scene.Node node) {
        AppFormField field = new AppFormField(label);
        field.setContent(node);
        return field;
    }

    private GridPane baseGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(14);
        grid.setVgap(12);
        return grid;
    }

    private CasoTecnico buildCase(String caseId) {
        return new CasoTecnico(
                caseId,
                safe(clienteField.getText()),
                safe(telefonoField.getText()),
                safe(tipoEquipoField.getText()),
                safe(marcaField.getText()),
                safe(modeloField.getText()),
                safe(identificacionField.getText()),
                estadoCombo.getValue(),
                prioridadCombo.getValue(),
                LocalDate.now(),
                recibidoPorCombo.getValue(),
                sucursalCombo.getValue(),
                enciendeCombo.getValue(),
                cargaCombo.getValue(),
                pantallaRotaCheck.isSelected(),
                golpesCheck.isSelected(),
                humedadCheck.isSelected(),
                bloqueadoCheck.isSelected(),
                safe(accesoriosField.getText()),
                siguientePasoCombo.getValue(),
                tecnicoCombo.getValue(),
                fechaPromesaPicker.getValue(),
                safe(fallaField.getText()),
                safe(observacionField.getText()),
                consentimientoCheck.isSelected()
        );
    }

    private String safe(String value) {
        return value == null || value.isBlank() ? "Sin dato" : value.trim();
    }
}
