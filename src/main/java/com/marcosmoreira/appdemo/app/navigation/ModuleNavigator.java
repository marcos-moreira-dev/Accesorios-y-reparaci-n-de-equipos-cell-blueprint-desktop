package com.marcosmoreira.appdemo.app.navigation;

import com.marcosmoreira.appdemo.app.AppContext;
import com.marcosmoreira.appdemo.app.module.AppModule;
import com.marcosmoreira.appdemo.app.module.ModuleContext;
import javafx.scene.layout.StackPane;

public class ModuleNavigator {

    private final AppContext context;
    private final StackPane contentHost;
    private AppModule activeModule;

    public ModuleNavigator(AppContext context, StackPane contentHost) {
        this.context = context;
        this.contentHost = contentHost;
    }

    public void navigateTo(ModuleId moduleId) {
        ModuleDescriptor descriptor = ModuleRegistry.get(moduleId);
        if (activeModule != null) {
            activeModule.onExit();
        }

        ModuleContext moduleContext = new ModuleContext(
                context,
                descriptor,
                context.moduleStateRegistry().getOrCreate(moduleId)
        );

        AppModule nextModule = context.moduleFactoryRegistry().create(moduleContext);
        context.shellState().setActiveModuleId(moduleId);
        context.shellState().setTitle(descriptor.displayName());
        context.shellState().setSubtitle(descriptor.shortDescription());

        contentHost.getChildren().setAll(nextModule.root());
        activeModule = nextModule;
        activeModule.onEnter();
    }

    public void refreshCurrent() {
        if (activeModule != null) {
            activeModule.onRefresh();
        }
    }
}
