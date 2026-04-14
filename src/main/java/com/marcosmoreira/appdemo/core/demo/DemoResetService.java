package com.marcosmoreira.appdemo.core.demo;

import java.util.Objects;

public class DemoResetService {

    private final DemoStore store;
    private final DemoDataInitializer initializer;

    public DemoResetService(DemoStore store, DemoDataInitializer initializer) {
        this.store = Objects.requireNonNull(store, "store");
        this.initializer = Objects.requireNonNull(initializer, "initializer");
    }

    public void resetDemo() {
        initializer.initialize(store);
    }
}
