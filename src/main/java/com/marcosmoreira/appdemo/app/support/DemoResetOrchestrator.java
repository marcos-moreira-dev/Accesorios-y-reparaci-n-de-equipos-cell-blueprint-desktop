package com.marcosmoreira.appdemo.app.support;

import com.marcosmoreira.appdemo.app.navigation.ModuleId;
import com.marcosmoreira.appdemo.app.state.ModuleStateRegistry;
import com.marcosmoreira.appdemo.app.state.ShellState;
import com.marcosmoreira.appdemo.core.demo.DemoResetService;

public class DemoResetOrchestrator {

    private final DemoResetService demoResetService;
    private final ModuleStateRegistry moduleStateRegistry;
    private final ShellState shellState;
    private final StatusBarService statusBarService;
    private final ModuleId initialModuleId;

    public DemoResetOrchestrator(
            DemoResetService demoResetService,
            ModuleStateRegistry moduleStateRegistry,
            ShellState shellState,
            StatusBarService statusBarService,
            ModuleId initialModuleId
    ) {
        this.demoResetService = demoResetService;
        this.moduleStateRegistry = moduleStateRegistry;
        this.shellState = shellState;
        this.statusBarService = statusBarService;
        this.initialModuleId = initialModuleId;
    }

    public void reset() {
        demoResetService.resetDemo();
        moduleStateRegistry.clear();
        shellState.setActiveModuleId(initialModuleId);
        statusBarService.showMessage("Demo reiniciada", "Estado visual y seeds reestablecidos");
    }
}
