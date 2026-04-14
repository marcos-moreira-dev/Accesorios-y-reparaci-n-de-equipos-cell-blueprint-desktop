package com.marcosmoreira.appdemo.modules.accesorios;

import com.marcosmoreira.appdemo.app.module.AppModule;
import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.navigation.ModuleDescriptor;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleHeader;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleScaffold;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import javafx.scene.Node;

public class AccesoriosModule implements AppModule {

    private final ModuleContext context;
    private final ModuleDescriptor descriptor;
    private final AccesoriosFacade facade;
    private final AccesoriosWorkspaceView workspaceView;
    private final Node root;

    public AccesoriosModule(ModuleContext context, ModuleDescriptor descriptor) {
        this.context = context;
        this.descriptor = descriptor;
        this.facade = new AccesoriosFacade(context);
        this.workspaceView = new AccesoriosWorkspaceView(context, facade);
        this.root = buildRoot();
    }

    @Override public ModuleDescriptor descriptor() { return descriptor; }
    @Override public Node root() { return root; }

    @Override
    public void onEnter() {
        workspaceView.onActivate();
        context.appContext().statusBarService().showMessage("Accesorios", "Catalogo comercial de venta complementaria");
    }

    @Override
    public void onRefresh() {
        workspaceView.refreshResults(context.state().getPageIndex());
        context.appContext().statusBarService().showMessage("Accesorios actualizados", "Se recargo la bandeja visible");
    }

    private Node buildRoot() {
        AppModuleHeader header = new AppModuleHeader(descriptor.displayName(), descriptor.shortDescription());
        AppButton refreshButton = AppButton.secondary("Actualizar accesorios");
        refreshButton.setOnAction(e -> onRefresh());
        AppButton exportButton = AppButton.secondary("Exportar accesorios");
        exportButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Exportacion pendiente", "Se implementara luego"));
        AppButton openButton = AppButton.primary("Abrir ficha de accesorio");
        openButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Ficha de accesorio", "Selecciona un accesorio para abrir su detalle"));
        header.addAction(refreshButton); header.addAction(exportButton); header.addAction(openButton);
        return AppModuleScaffold.builder().header(header).filters(workspaceView.buildFilters()).content(workspaceView.buildContent()).build();
    }
}
