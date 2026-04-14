package com.marcosmoreira.appdemo.app.state;

import com.marcosmoreira.appdemo.app.navigation.ModuleId;

import java.util.EnumMap;
import java.util.Map;

public class ModuleStateRegistry {

    private final Map<ModuleId, ModuleState> states = new EnumMap<>(ModuleId.class);

    public ModuleState getOrCreate(ModuleId moduleId) {
        return states.computeIfAbsent(moduleId, ignored -> new ModuleState());
    }

    public void clear() {
        states.values().forEach(ModuleState::reset);
        states.clear();
    }
}
