package com.marcosmoreira.appdemo.app.navigation;

public class NavigationService {

    private ModuleNavigator navigator;

    public void bind(ModuleNavigator navigator) {
        this.navigator = navigator;
    }

    public void navigateTo(ModuleId moduleId) {
        ensureBound();
        navigator.navigateTo(moduleId);
    }

    public void refreshCurrent() {
        ensureBound();
        navigator.refreshCurrent();
    }

    private void ensureBound() {
        if (navigator == null) {
            throw new IllegalStateException("NavigationService aun no fue enlazado al navigator del shell");
        }
    }
}
