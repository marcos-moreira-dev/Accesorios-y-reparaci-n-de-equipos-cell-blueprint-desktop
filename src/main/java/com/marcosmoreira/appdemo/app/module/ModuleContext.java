package com.marcosmoreira.appdemo.app.module;

import com.marcosmoreira.appdemo.app.AppContext;
import com.marcosmoreira.appdemo.app.navigation.ModuleDescriptor;
import com.marcosmoreira.appdemo.app.state.ModuleState;

public record ModuleContext(
        AppContext appContext,
        ModuleDescriptor descriptor,
        ModuleState state
) {
}
