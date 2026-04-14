package com.marcosmoreira.appdemo.modules.caja;

import com.marcosmoreira.appdemo.app.module.AppModule;
import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.navigation.ModuleDescriptor;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleHeader;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleScaffold;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import javafx.scene.Node;

public class CajaModule implements AppModule {

    private final ModuleContext context;
    private final ModuleDescriptor descriptor;
    private final CajaFacade facade;
    private final CajaWorkspaceView workspaceView;
    private final Node root;

    public CajaModule(ModuleContext context, ModuleDescriptor descriptor) {
        this.context = context;
        this.descriptor = descriptor;
        this.facade = new CajaFacade(context);
        this.workspaceView = new CajaWorkspaceView(context, facade);
        this.root = buildRoot();
    }

    @Override public ModuleDescriptor descriptor() { return descriptor; }
    @Override public Node root() { return root; }

    @Override
    public void onEnter() {
        workspaceView.onActivate();
        context.appContext().statusBarService().showMessage("Caja activa", "Cobros del dia, anticipos, saldos y cierre economico");
    }

    @Override
    public void onRefresh() {
        workspaceView.refreshResults(context.state().getPageIndex());
        context.appContext().statusBarService().showMessage("Caja actualizada", "Se recargo la bandeja visible");
    }

    private Node buildRoot() {
        AppModuleHeader header = new AppModuleHeader(descriptor.displayName(), descriptor.shortDescription());
        AppButton refreshButton = AppButton.secondary("Actualizar caja");
        refreshButton.setOnAction(e -> onRefresh());
        AppButton exportButton = AppButton.secondary("Exportar movimientos");
        exportButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Exportacion pendiente", "Se implementara luego"));
        AppButton openButton = AppButton.primary("Abrir movimiento");
        openButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Ficha de caja", "Selecciona un movimiento para abrir su detalle"));
        header.addAction(refreshButton); header.addAction(exportButton); header.addAction(openButton);
        return AppModuleScaffold.builder().header(header).filters(workspaceView.buildFilters()).content(workspaceView.buildContent()).build();
    }
}
