package com.marcosmoreira.appdemo.modules.repuestos;

import com.marcosmoreira.appdemo.app.module.AppModule;
import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.app.navigation.ModuleDescriptor;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleHeader;
import com.marcosmoreira.appdemo.core.ui.components.AppModuleScaffold;
import com.marcosmoreira.appdemo.core.ui.controls.AppButton;
import javafx.scene.Node;

public class RepuestosModule implements AppModule {

    private final ModuleContext context;
    private final ModuleDescriptor descriptor;
    private final RepuestosFacade facade;
    private final RepuestosWorkspaceView workspaceView;
    private final Node root;

    public RepuestosModule(ModuleContext context, ModuleDescriptor descriptor) {
        this.context = context;
        this.descriptor = descriptor;
        this.facade = new RepuestosFacade(context);
        this.workspaceView = new RepuestosWorkspaceView(context, facade);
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
                "Repuestos activos",
                "Piezas requeridas por caso, reservas, consumo y solicitud de repuestos"
        );
    }

    @Override
    public void onRefresh() {
        workspaceView.refreshResults(context.state().getPageIndex());
        context.appContext().statusBarService().showMessage("Repuestos actualizados", "Se recargo la bandeja visible");
    }

    private Node buildRoot() {
        AppModuleHeader header = new AppModuleHeader(descriptor.displayName(), descriptor.shortDescription());

        AppButton refreshButton = AppButton.secondary("Actualizar repuestos");
        refreshButton.setOnAction(event -> onRefresh());

        AppButton exportButton = AppButton.secondary("Exportar piezas");
        exportButton.setOnAction(event -> context.appContext().statusBarService().showMessage("Exportacion pendiente", "La exportacion real se implementara luego"));

        AppButton openButton = AppButton.primary("Abrir repuesto");
        openButton.setOnAction(event -> context.appContext().statusBarService().showMessage(
                "Ficha de repuesto",
                "Selecciona una pieza para abrir su detalle"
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
