package com.marcosmoreira.appdemo.modules.recepcion;

import com.marcosmoreira.appdemo.app.module.AppModule;
import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.navigation.ModuleDescriptor;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleHeader;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleScaffold;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import javafx.scene.Node;

public class RecepcionTecnicaModule implements AppModule {

    private final ModuleContext context;
    private final ModuleDescriptor descriptor;
    private final RecepcionTecnicaFacade facade;
    private final RecepcionTecnicaWorkspaceView workspaceView;
    private final Node root;

    public RecepcionTecnicaModule(ModuleContext context, ModuleDescriptor descriptor) {
        this.context = context;
        this.descriptor = descriptor;
        this.facade = new RecepcionTecnicaFacade(context);
        this.workspaceView = new RecepcionTecnicaWorkspaceView(context, facade);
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
                "Recepcion tecnica activa",
                "Ingreso formal del equipo, estado inicial y apertura del caso"
        );
    }

    @Override
    public void onRefresh() {
        workspaceView.refreshResults(context.state().getPageIndex());
        context.appContext().statusBarService().showMessage("Recepciones actualizadas", "Se recargo la bandeja visible");
    }

    private Node buildRoot() {
        AppModuleHeader header = new AppModuleHeader(descriptor.displayName(), descriptor.shortDescription());

        AppButton refreshButton = AppButton.secondary("Actualizar ingresos");
        refreshButton.setOnAction(event -> onRefresh());

        AppButton exportButton = AppButton.secondary("Exportar recepciones");
        exportButton.setOnAction(event -> context.appContext().statusBarService().showMessage("Exportacion pendiente", "La exportacion real se implementara luego"));

        AppButton newButton = AppButton.primary("Nuevo ingreso tecnico");
        newButton.setOnAction(event -> workspaceView.openNuevoIngresoDialog());

        header.addAction(refreshButton);
        header.addAction(exportButton);
        header.addAction(newButton);

        return AppModuleScaffold.builder()
                .header(header)
                .filters(workspaceView.buildFilters())
                .content(workspaceView.buildContent())
                .build();
    }
}
