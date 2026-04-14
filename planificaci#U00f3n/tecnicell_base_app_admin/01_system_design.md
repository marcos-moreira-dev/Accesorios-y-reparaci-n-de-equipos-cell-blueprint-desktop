# System Design Base

## Objetivo

Definir una arquitectura base estable para AppDemo y para futuras apps administrativas desktop JavaFX, manteniendo separacion clara entre nucleo reusable y codigo especifico del negocio.

## Vista General

La app se organiza en dos capas grandes:

1. Base reusable neutral
2. Capa especifica de AppDemo

La base reusable resuelve shell, navegacion, UI compartida, store demo y utilidades. La capa especifica resuelve dominio, modulos, seeds y reglas de negocio.

## Estructura Logica Recomendada

```text
app/
core/
domain/
service/
seed/
modules/
resources/
```

## Capa `app/`

Responsabilidades:

- `AppLauncher`
- `App`
- `AppContext`
- `AppState`
- `MainLayoutController`
- `navigation/`
- `session/`
- `theme/`

Debe concentrar:

- arranque de la app
- armado del shell
- contexto global minimo
- navegacion entre modulos
- sesion demo y sucursal activa
- orquestacion general de shell, modulos y estado visible

## Politica FXML Y UI Programatica

- El shell raiz se implementa en `FXML`.
- Los workspaces de negocio y las piezas complejas se implementan principalmente en Java programatico.
- `FXML` queda reservado para shell y piezas visuales realmente estables.
- No se deben crear modulos grandes cuyo comportamiento dependa de controladores inflados por `fx:id`.

## Orquestacion De App

La app debe comportarse como una plataforma interna de modulos y no como un conjunto de vistas independientes.

El `AppContext` debe terminar concentrando la composicion principal de estos elementos:

- `DemoStore`
- `DemoResetOrchestrator`
- `NavigationService`
- `StatusBarService`
- `DialogService`
- `ModuleFactoryRegistry`
- `ModuleStateRegistry`
- `DemoSession`
- `ShellState`

El shell observa estado. Los modulos no deben manipular directamente labels, regiones o componentes internos del layout principal.

## Capa `core/`

Subcapas recomendadas:

```text
core/
  demo/
  query/
  ui/
  util/
```

### `core/demo/`

- `DemoStore`
- `DemoDataInitializer`
- `DemoResetService`
- `SeedRegistry` si luego hace falta

Objetivo:

- sostener todo el demo sin persistencia externa
- resetear la app a un estado inicial consistente

### `core/query/`

- `PageRequest`
- `PageResult`
- `SortSpec`
- `SortDirection`
- `PaginationHelper`
- `FilterSupport`

Objetivo:

- evitar repetir logica de filtros, sort y paginacion en cada modulo

### `core/ui/`

```text
core/ui/
  controls/
  components/
  model/
  util/
```

Objetivo:

- encapsular el design system neutral `App*`
- resolver shell reusable y componentes del workbench administrativo

### `core/util/`

Solo utilidades pequenas y transversales:

- fechas
- dinero
- strings
- colecciones
- formatters

No debe convertirse en cajon de sastre.

## Capa `domain/`

Contiene solo negocio AppDemo:

- cliente
- equipo
- caso tecnico
- diagnostico
- reparacion
- repuesto
- venta
- cobro
- notificacion
- usuario
- sucursal
- configuracion

Tambien incluye enums y catalogos oficiales del blueprint.

## Capa `service/`

Esta capa concentra la logica de negocio y consulta que no debe vivir en la UI.

Puede dividirse por areas:

- `clientes/`
- `servicio_tecnico/`
- `ventas/`
- `inventario/`
- `reportes/`
- `configuracion/`

En modulos pequenos, esta logica puede residir como `Facade` del modulo.

## Capa `seed/`

Contiene:

- catalogos oficiales
- escenarios demo
- semillas coherentes con el relato del producto

La semilla no debe mezclar Optica con AppDemo.

## Capa `modules/`

Cada modulo debe seguir una estructura parecida a esta:

```text
modules/<modulo>/
  <Modulo>Module
  <Modulo>Facade
  <Modulo>State
  workspaces/
    <Workspace>View
  model/
    <Modulo>Filters
    <Modulo>RowModel
    <Modulo>SummaryModel
  view/ (solo si existe una pieza FXML muy estable)
```

El modulo real se monta como una unidad orquestable. La vista FXML completa ya no es el patron principal de modulo.

## Flujo De Dependencias

```text
Shell -> Navigator -> AppModule -> WorkspaceView -> Facade -> DemoStore / Services -> Domain
```

Reglas:

- La vista no conoce el dominio.
- La orquestacion del shell no debe vivir en las vistas de negocio.
- El controller o coordinador del modulo no debe concentrar filtrado, sort, paginacion ni transformaciones grandes.
- La fachada consulta y arma modelos UI.

## Shell Base

El shell oficial debe sostener:

- sidebar fijo
- topbar ligera
- host central
- barra de estado demo discreta

Piezas principales:

- `AppSidebarNav`
- `AppTopBar`
- `AppWorkspaceHost`
- `AppStatusBar`
- `AppModuleScaffold`

El shell debe estar gobernado por modelos y estado, no por wiring manual de labels aisladas.

## Plantilla Reusable De Workbench Administrativo

La base reusable debe centrarse en:

- shell
- scaffold de modulo
- descriptores
- workspaces base

El `AppModuleScaffold` debe poder montar de forma consistente el header del modulo, el `AppContextBar`, la zona de filtros, la subnavegacion interna, el workspace principal y el summary panel cuando aplique.

### Descriptores

- `ModuleDescriptor`
- `SubmoduleDescriptor`
- `ModuleAction`

### Contratos Oficiales

- `AppModule`
- `ModuleContext`
- `WorkspaceView`
- `ModuleLifecycle`
- `ShellState`
- `ModuleState`

### Politica De Navegacion

- `ModuleRegistry` describe modulos.
- `ModuleFactoryRegistry` crea modulos.
- `ModuleNavigator` coordina `onExit()` del modulo actual y `onEnter()` del modulo siguiente.
- La navegacion no debe fabricar vistas hardcodeadas dentro del shell.
- Los modulos no deben tocar directamente topbar, sidebar ni statusbar del shell.

### Contrato de workspace

```text
WorkspaceView
  buildContent()
  buildSummary()
  buildFilters()
  onActivate()
```

### Workspaces base recomendados

- `AbstractCrudWorkspace`
- `AbstractWizardWorkspace`
- `AbstractDashboardWorkspace`

## ShellState Y ModuleStateRegistry

### `ShellState`

Debe cubrir como minimo:

- modulo activo
- titulo y subtitulo visibles del shell
- mensaje de status global
- bandera de estado ocupado si luego hace falta
- contexto visible del shell

### `ModuleStateRegistry`

Debe preservar como minimo por modulo:

- submodulo activo
- filtros
- paginacion
- sort actual
- seleccion actual

Politica oficial:

- se preserva estado
- no se cachean nodos JavaFX como estrategia base de navegacion

## Politica De Reset Demo

El reset demo no solo reinicia datos.

Tambien debe reiniciar:

- `ShellState`
- `ModuleStateRegistry`
- seleccion activa
- modulo actual a su punto inicial acordado
- contexto visual-operativo derivado del demo

## Reglas De Escalabilidad

- El shell debe permanecer estable aunque crezcan los modulos.
- La navegacion no debe depender de logica de negocio de un modulo.
- Los componentes compartidos deben ser neutrales.
- El codigo de dominio no debe entrar a `core/ui`.
- La base reusable debe poder copiarse a otro proyecto cambiando solo branding, dominio y modulos.
- La app debe escalar agregando modulos que repitan contratos, no microarquitecturas nuevas.

## Riesgos A Evitar

- copiar controladores grandes del proyecto de Optica
- acoplar todo a `App.getDemoStore()` sin control
- construir un framework mas grande que la app
- meter demasiadas piezas especificas de negocio en `core`
- abstraer botones y controles simples con herencias profundas
- implementar negocio pesado antes de cerrar contratos y orquestacion

## Decision Final

La arquitectura base debe ser pequena, clara y utilitaria. El valor reusable esta en el workbench, no en un armazon abstracto excesivo.
