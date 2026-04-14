package com.marcosmoreira.appdemo.modules.diagnostico;

import com.marcosmoreira.appdemo.app.module.AppModule;
import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.navigation.ModuleDescriptor;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleHeader;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleScaffold;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import javafx.scene.Node;

public class DiagnosticoModule implements AppModule {

    private final ModuleContext context;
    private final ModuleDescriptor descriptor;
    private final DiagnosticoFacade facade;
    private final DiagnosticoWorkspaceView workspaceView;
    private final Node root;

    public DiagnosticoModule(ModuleContext context, ModuleDescriptor descriptor) {
        this.context = context;
        this.descriptor = descriptor;
        this.facade = new DiagnosticoFacade(context);
        this.workspaceView = new DiagnosticoWorkspaceView(context, facade);
        this.root = buildRoot();
    }

    @Override
    public ModuleDescriptor descriptor() {
        return descriptor;
    }

    @Override
    public Node root() {
        return root;
    }

    @Override
    public void onEnter() {
        workspaceView.onActivate();
        context.appContext().statusBarService().showMessage(
                "Diagnostico activo",
                "Hallazgos tecnicos, pruebas y decision operativa del caso"
        );
    }

    @Override
    public void onRefresh() {
        workspaceView.refreshResults(context.state().getPageIndex());
        context.appContext().statusBarService().showMessage("Diagnosticos actualizados", "Se recargo la bandeja visible");
    }

    private Node buildRoot() {
        AppModuleHeader header = new AppModuleHeader(descriptor.displayName(), descriptor.shortDescription());

        AppButton refreshButton = AppButton.secondary("Actualizar diagnosticos");
        refreshButton.setOnAction(event -> onRefresh());

        AppButton exportButton = AppButton.secondary("Exportar diagnosticos");
        exportButton.setOnAction(event -> context.appContext().statusBarService().showMessage("Exportacion pendiente", "La exportacion real se implementara luego"));

        AppButton openButton = AppButton.primary("Abrir evaluacion");
        openButton.setOnAction(event -> context.appContext().statusBarService().showMessage(
                "Evaluacion tecnica",
                "Selecciona un caso para abrir su ficha de diagnostico"
        ));

        header.addAction(refreshButton);
        header.addAction(exportButton);
        header.addAction(openButton);

        return AppModuleScaffold.builder()
                .header(header)
                .filters(workspaceView.buildFilters())
                .content(workspaceView.buildContent())
                .build();
    }
}
