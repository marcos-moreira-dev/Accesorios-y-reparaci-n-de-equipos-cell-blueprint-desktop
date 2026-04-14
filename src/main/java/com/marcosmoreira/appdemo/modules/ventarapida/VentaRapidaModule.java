package com.marcosmoreira.appdemo.modules.ventarapida;

import com.marcosmoreira.appdemo.app.module.AppModule;
import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.navigation.ModuleDescriptor;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleHeader;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleScaffold;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import javafx.scene.Node;

public class VentaRapidaModule implements AppModule {

    private final ModuleContext context;
    private final ModuleDescriptor descriptor;
    private final VentaRapidaWorkspaceView workspaceView;
    private final Node root;

    public VentaRapidaModule(ModuleContext context, ModuleDescriptor descriptor) {
        this.context = context;
        this.descriptor = descriptor;
        this.workspaceView = new VentaRapidaWorkspaceView(context);
        this.root = buildRoot();
    }

    @Override public ModuleDescriptor descriptor() { return descriptor; }
    @Override public Node root() { return root; }

    @Override
    public void onEnter() {
        workspaceView.onActivate();
        context.appContext().statusBarService().showMessage("Venta rapida", "Venta agil con carrito y cobro");
    }

    private Node buildRoot() {
        AppModuleHeader header = new AppModuleHeader(descriptor.displayName(), descriptor.shortDescription());
        AppButton cobrarButton = AppButton.primary("Cobrar");
        cobrarButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Cobro simulado", "No hay items en el carrito"));
        header.addAction(cobrarButton);
        return AppModuleScaffold.builder().header(header).filters(workspaceView.buildFilters()).content(workspaceView.buildContent()).build();
    }
}
