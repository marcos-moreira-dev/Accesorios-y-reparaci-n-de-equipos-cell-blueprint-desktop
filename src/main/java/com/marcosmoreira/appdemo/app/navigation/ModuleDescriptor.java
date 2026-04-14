package com.marcosmoreira.appdemo.app.navigation;

public record ModuleDescriptor(
        ModuleId id,
        String displayName,
        String shortDescription,
        ModuleGroup group
) {
}
