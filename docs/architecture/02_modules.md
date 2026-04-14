# Estructura de MÃ³dulos

## Contrato de MÃ³dulo

Todo mÃ³dulo debe implementar la interfaz `AppModule`:

```java
public interface AppModule extends ModuleLifecycle {
    ModuleDescriptor descriptor();  // Metadata del mÃ³dulo
    Node root();                     // Nodo raÃ­z de la UI
    default void onEnter() {}        // Al entrar al mÃ³dulo
    default void onExit() {}         // Al salir del mÃ³dulo
    default void onRefresh() {}      // Al refrescar
}
```

## Estructura TÃ­pica

```
modules/<modulo>/
  <Modulo>Module.java          â† Implementa AppModule
  <Modulo>Facade.java          â† LÃ³gica de negocio y consulta
  <Modulo>WorkspaceView.java   â† Implementa WorkspaceView
  <Modulo>Filters.java         â† Filtros del mÃ³dulo
  <Modulo>RowModel.java        â† Modelo de fila para tabla
```

## WorkspaceView

```java
public interface WorkspaceView {
    Node buildContent();           // Contenido principal
    default Node buildFilters();   // Filtros (opcional)
    default Node buildSummary();   // Panel resumen (opcional)
    default Node buildFooter();    // Footer/paginaciÃ³n (opcional)
    default void onActivate();     // Al activar
    default void onDeactivate();   // Al desactivar
}
```

## AppModuleScaffold

Template visual que organiza:

- Header (tÃ­tulo + acciones)
- Context bar (informaciÃ³n contextual)
- Filters (barra de filtros)
- Submodule strip (subnavegaciÃ³n)
- Content (workspace principal)
- Summary (panel lateral)
- Footer (paginaciÃ³n)

## Registro de MÃ³dulos

Los mÃ³dulos se registran en `ModuleFactoryRegistry`:

```java
register(ModuleId.RECEPCION_TECNICA,
    context -> new RecepcionTecnicaModule(context, descriptor));
```
