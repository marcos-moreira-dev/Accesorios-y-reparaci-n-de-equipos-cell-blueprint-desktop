# System Design

## Goal

Define a stable base architecture for AppDemo and future desktop administrative apps.

## Layers

```text
app/
core/
domain/
service/
seed/
modules/
resources/
```

## Runtime flow

```text
LoginScreen -> MainLayout -> ModuleNavigator -> AppModule -> WorkspaceView -> Facade -> DemoStore
```

## Key rules

- Shell root in FXML.
- Complex workspaces in programmatic Java.
- `ModuleRegistry` describes modules.
- `ModuleFactoryRegistry` creates modules.
- `ModuleNavigator` coordinates lifecycle.
- Preserve state, not node cache, as default policy.
