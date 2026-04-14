# Creating Modules

Minimal module shape:
```text
modules/<module>/
  <Module>Module
  <Module>Facade
  <Module>WorkspaceView
  <Module>Filters
  <Module>RowModel
```

Rules:
- use `AppModuleScaffold`
- expose actions in header
- keep query logic in facade
