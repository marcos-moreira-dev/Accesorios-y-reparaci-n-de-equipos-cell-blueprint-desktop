package com.marcosmoreira.appdemo.modules.entrega;

import com.marcosmoreira.appdemo.app.module.AppModule;
import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.navigation.ModuleDescriptor;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleHeader;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleScaffold;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import javafx.scene.Node;

public class EntregaModule implements AppModule {

    private final ModuleContext context;
    private final ModuleDescriptor descriptor;
    private final EntregaFacade facade;
    private final EntregaWorkspaceView workspaceView;
    private final Node root;

    public EntregaModule(ModuleContext context, ModuleDescriptor descriptor) {
        this.context = context;
        this.descriptor = descriptor;
        this.facade = new EntregaFacade(context);
        this.workspaceView = new EntregaWorkspaceView(context, facade);
        this.root = buildRoot();
    }

    @Override public ModuleDescriptor descriptor() { return descriptor; }
    @Override public Node root() { return root; }

    @Override
    public void onEnter() {
        workspaceView.onActivate();
        context.appContext().statusBarService().showMessage("Entregas activas", "Liberacion del caso y cierre con el cliente");
    }

    @Override
    public void onRefresh() {
        workspaceView.refreshResults(context.state().getPageIndex());
        context.appContext().statusBarService().showMessage("Entregas actualizadas", "Se recargo la bandeja visible");
    }

    private Node buildRoot() {
        AppModuleHeader header = new AppModuleHeader(descriptor.displayName(), descriptor.shortDescription());
        AppButton refreshButton = AppButton.secondary("Actualizar entregas");
        refreshButton.setOnAction(e -> onRefresh());
        AppButton exportButton = AppButton.secondary("Exportar entregas");
        exportButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Exportacion pendiente", "Se implementara luego"));
        AppButton openButton = AppButton.primary("Abrir ficha de entrega");
        openButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Ficha de entrega", "Selecciona una entrega para abrir su detalle"));
        header.addAction(refreshButton); header.addAction(exportButton); header.addAction(openButton);
        return AppModuleScaffold.builder().header(header).filters(workspaceView.buildFilters()).content(workspaceView.buildContent()).build();
    }
}
