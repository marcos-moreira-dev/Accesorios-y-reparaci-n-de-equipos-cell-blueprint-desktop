package com.marcosmoreira.appdemo.app.module;

import com.marcosmoreira.appdemo.app.navigation.ModuleDescriptor;
import javafx.scene.Node;

public interface AppModule extends ModuleLifecycle {

    ModuleDescriptor descriptor();

    Node root();
}
