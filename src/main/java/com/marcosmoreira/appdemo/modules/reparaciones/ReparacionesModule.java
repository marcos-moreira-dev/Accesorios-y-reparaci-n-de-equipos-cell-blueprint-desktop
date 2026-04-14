package com.marcosmoreira.appdemo.modules.reparaciones;

import com.marcosmoreira.appdemo.app.module.AppModule;
import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.navigation.ModuleDescriptor;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleHeader;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleScaffold;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import javafx.scene.Node;

public class ReparacionesModule implements AppModule {

    private final ModuleContext context;
    private final ModuleDescriptor descriptor;
    private final ReparacionesFacade facade;
    private final ReparacionesWorkspaceView workspaceView;
    private final Node root;

    public ReparacionesModule(ModuleContext context, ModuleDescriptor descriptor) {
        this.context = context;
        this.descriptor = descriptor;
        this.facade = new ReparacionesFacade(context);
        this.workspaceView = new ReparacionesWorkspaceView(context, facade);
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
                "Reparaciones activas",
                "Trabajo tecnico en ejecucion, piezas, pruebas y cierre tecnico"
        );
    }

    @Override
    public void onRefresh() {
        workspaceView.refreshResults(context.state().getPageIndex());
        context.appContext().statusBarService().showMessage("Reparaciones actualizadas", "Se recargo la bandeja visible");
    }

    private Node buildRoot() {
        AppModuleHeader header = new AppModuleHeader(descriptor.displayName(), descriptor.shortDescription());

        AppButton refreshButton = AppButton.secondary("Actualizar reparaciones");
        refreshButton.setOnAction(event -> onRefresh());

        AppButton exportButton = AppButton.secondary("Exportar trabajos");
        exportButton.setOnAction(event -> context.appContext().statusBarService().showMessage("Exportacion pendiente", "La exportacion real se implementara luego"));

        AppButton openButton = AppButton.primary("Abrir trabajo tecnico");
        openButton.setOnAction(event -> context.appContext().statusBarService().showMessage(
                "Trabajo tecnico",
                "Selecciona un caso para abrir su ficha de reparacion"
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
