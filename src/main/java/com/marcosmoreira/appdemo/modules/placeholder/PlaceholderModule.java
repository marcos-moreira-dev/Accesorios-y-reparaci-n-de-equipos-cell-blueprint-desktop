package com.marcosmoreira.appdemo.modules.placeholder;

import com.marcosmoreira.appdemo.app.module.AppModule;
import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.module.WorkspaceView;
import com.marcosmoreira.appdemo.app.navigation.ModuleDescriptor;
import com.marcosmoreira.appdemo.core.ui.components.AppContextBar;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleHeader;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleScaffold;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import com.marcosmoreira.appdemo.core.ui.model.ContextItemModel;
import javafx.scene.Node;

public class PlaceholderModule implements AppModule {

    private final ModuleContext context;
    private final ModuleDescriptor descriptor;
    private final WorkspaceView workspaceView;
    private final Node root;

    public PlaceholderModule(ModuleContext context, ModuleDescriptor descriptor) {
        this.context = context;
        this.descriptor = descriptor;
        this.workspaceView = new PlaceholderWorkspaceView(context);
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
                "Modulo activo: " + descriptor.displayName(),
                "Seeds cargadas en memoria"
        );
    }

    @Override
    public void onExit() {
        workspaceView.onDeactivate();
    }

    @Override
    public void onRefresh() {
        context.appContext().statusBarService().showMessage(
                "Modulo refrescado: " + descriptor.displayName(),
                "Sin cambios de datos"
        );
    }

    private Node buildRoot() {
        AppModuleHeader header = new AppModuleHeader(descriptor.displayName(), descriptor.shortDescription());
        header.addAction(AppButton.secondary("Actualizar vista"));
        header.addAction(AppButton.primary("Preparar modulo"));

        AppContextBar contextBar = AppContextBar.builder()
                .item("Area", descriptor.group().displayName())
                .item(ContextItemModel.info("Estado", "Transversal listo"))
                .item(ContextItemModel.warning("Siguiente foco", nextFocus()))
                .build();

        return AppModuleScaffold.builder()
                .header(header)
                .contextBar(contextBar)
                .filters(workspaceView.buildFilters())
                .submoduleStrip(workspaceView.buildSubmoduleStrip())
                .content(workspaceView.buildContent())
                .summary(workspaceView.buildSummary())
                .footer(workspaceView.buildFooter())
                .build();
    }

    private String nextFocus() {
        return descriptor.id() == com.marcosmoreira.appdemo.app.navigation.ModuleId.RECEPCION_TECNICA
                ? "Implementacion real inmediata"
                : "Esperar modulo patron";
    }
}
