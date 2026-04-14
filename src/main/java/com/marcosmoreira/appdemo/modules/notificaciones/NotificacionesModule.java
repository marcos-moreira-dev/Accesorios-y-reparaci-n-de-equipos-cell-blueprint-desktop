package com.marcosmoreira.appdemo.modules.notificaciones;

import com.marcosmoreira.appdemo.app.module.AppModule;
import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.navigation.ModuleDescriptor;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleHeader;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleScaffold;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import javafx.scene.Node;

public class NotificacionesModule implements AppModule {

    private final ModuleContext context;
    private final ModuleDescriptor descriptor;
    private final NotificacionesFacade facade;
    private final NotificacionesWorkspaceView workspaceView;
    private final Node root;

    public NotificacionesModule(ModuleContext context, ModuleDescriptor descriptor) {
        this.context = context;
        this.descriptor = descriptor;
        this.facade = new NotificacionesFacade(context);
        this.workspaceView = new NotificacionesWorkspaceView(context, facade);
        this.root = buildRoot();
    }

    @Override public ModuleDescriptor descriptor() { return descriptor; }
    @Override public Node root() { return root; }

    @Override
    public void onEnter() {
        workspaceView.onActivate();
        context.appContext().statusBarService().showMessage("Notificaciones activas", "Trazabilidad de avisos al cliente y operacion");
    }

    @Override
    public void onRefresh() {
        workspaceView.refreshResults(context.state().getPageIndex());
        context.appContext().statusBarService().showMessage("Notificaciones actualizadas", "Se recargo la bandeja visible");
    }

    private Node buildRoot() {
        AppModuleHeader header = new AppModuleHeader(descriptor.displayName(), descriptor.shortDescription());
        AppButton refreshButton = AppButton.secondary("Actualizar notificaciones");
        refreshButton.setOnAction(e -> onRefresh());
        AppButton exportButton = AppButton.secondary("Exportar notificaciones");
        exportButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Exportacion pendiente", "Se implementara luego"));
        AppButton openButton = AppButton.primary("Abrir ficha de notificacion");
        openButton.setOnAction(e -> context.appContext().statusBarService().showMessage("Ficha de notificacion", "Selecciona una notificacion para abrir su detalle"));
        header.addAction(refreshButton); header.addAction(exportButton); header.addAction(openButton);
        return AppModuleScaffold.builder().header(header).filters(workspaceView.buildFilters()).content(workspaceView.buildContent()).build();
    }
}
