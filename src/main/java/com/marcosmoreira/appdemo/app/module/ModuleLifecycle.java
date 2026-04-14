package com.marcosmoreira.appdemo.app.module;

public interface ModuleLifecycle {

    default void onEnter() {
    }

    default void onExit() {
    }

    default void onRefresh() {
    }
}
