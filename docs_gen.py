from pathlib import Path

root = Path(r'C:\Users\MARCOS MOREIRA\Downloads\Technicell\blueprint\docs')
(root / 'modules').mkdir(parents=True, exist_ok=True)
(root / 'architecture').mkdir(parents=True, exist_ok=True)
(root / 'api').mkdir(parents=True, exist_ok=True)
(root / 'guides').mkdir(parents=True, exist_ok=True)
(root / 'decisions').mkdir(parents=True, exist_ok=True)

static_files = {
    'README.md': '''# Documentation for AppDemo

## Source Rule

The `docs/` folder is derived documentation.
The source of truth remains `planificacion/`.
If a contradiction appears, `planificacion/` wins.

## Goal

Translate the blueprint into useful repository documentation for closure, maintenance, onboarding and extension.

## Reading Order

1. `coverage_matrix.md`
2. `architecture/`
3. `api/`
4. `guides/`
5. `modules/`
6. `decisions/`
7. `glossary.md`
''',
    'coverage_matrix.md': '''# Coverage Matrix

This matrix maps `planificacion/` into `docs/`.

## Cross-cutting documents

| Source in `planificacion/` | Derived document in `docs/` | Status |
|---|---|---|
| `tecnicell_01_vision_producto_y_alcance_demo.md` | `architecture/01_overview.md` | complete |
| `tecnicell_02_dominio_negocio_y_mapa_conceptual.md` | `architecture/03_domain_model.md` | complete |
| `tecnicell_03_arquitectura_visual_transversal_desktop.md` | `guides/03_styling.md` | complete |
| `tecnicell_04_arquitectura_minima_javafx_autocontenida.md` | `architecture/02_runtime_architecture.md` | complete |
| `tecnicell_05_catalogo_oficial_estados_tipos_y_seeds.md` | `api/02_catalogs_and_seeds.md` | complete |
| `tecnicell_06_mapa_oficial_de_modulos_y_prioridades.md` | `architecture/04_modules_matrix.md` | complete |
| `tecnicell_07_restricciones_tecnicas_autocontenidas.md` | `decisions/04_constraints.md` | complete |
| `tecnicell_08_blueprint_shell_javafx_base.md` | `architecture/05_shell_and_navigation.md` | complete |
| `tecnicell_plan_maestro_arquitectura_javafx.md` | `architecture/06_master_plan.md` | complete |
| `tecnicell_base_app_admin/00_principios.md` | `00_principios.md` | complete |
| `tecnicell_base_app_admin/01_system_design.md` | `01_system_design.md` | complete |
| `tecnicell_base_app_admin/06_glosario.md` | `glossary.md` | complete |

## Module documents

All 18 module blueprints in `planificacion/` have a matching file under `docs/modules/`.
''',
    'glossary.md': '''# Glossary

- `Shell`: main app container.
- `Topbar`: global top bar.
- `Sidebar`: main lateral navigation.
- `Status bar`: bottom status strip.
- `Workspace`: main work area.
- `WorkspaceView`: technical workspace contract.
- `AppModule`: technical module contract.
- `AppModuleScaffold`: official module scaffold.
- `DemoStore`: in-memory demo data store.
- `ShellState`: observable shell state.
- `ModuleStateRegistry`: per-module preserved state.
- `Filter strip`: visible filter area.
- `Summary panel`: lateral summary panel.
''',
    '00_principios.md': '''# Base Principles

- Desktop JavaFX app.
- Self contained demo.
- No backend.
- No API.
- No database.
- No external persistence.
- In-memory data with Java seeds.
- Service workflow is the product core.
- Commercial modules exist but stay secondary.
- Smallest correct solution first.
- Composition over inheritance.
- Reusable core must stay neutral.
''',
    '01_system_design.md': '''# System Design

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
''',
    'architecture/01_overview.md': '''# Overview

## Mandatory from blueprint
- Self contained demo
- Desktop JavaFX
- In-memory data
- Service workflow as product core
- Commercial layer as complement

## Current implementation
- 18 implemented modules
- Shared shell
- Login demo
- Shared `App*` design system
- PDF export
- MSI installer
''',
    'architecture/02_runtime_architecture.md': '''# Runtime Architecture

## Core runtime pieces
- `AppContext`
- `DemoSession`
- `ShellState`
- `ModuleStateRegistry`
- `NavigationService`
- `StatusBarService`
- `DialogService`
- `ToastService`
- `ThemeManager`

## UI policy
- Shell in FXML
- Business workspaces in Java
''',
    'architecture/03_domain_model.md': '''# Domain Model

`CasoTecnico` is the main narrative entity.

Relevant fields include:
- case id
- client
- phone
- device / brand / model
- imei or serial
- state
- priority
- entry date
- technician suggestion
- promise date
- reported issue
- intake observation
- intake checklist
''',
    'architecture/04_modules_matrix.md': '''# Modules Matrix

## Technical flow
- Recepcion tecnica
- Diagnostico
- Reparaciones
- Repuestos
- Envios a tercero
- Entrega
- Notificaciones
- Caja

## Commercial layer
- Inicio
- Clientes
- Venta rapida
- Accesorios
- Inventario

## Management layer
- Reportes
- Usuarios y roles
- Configuracion
- Proveedores
- Compras
''',
    'architecture/05_shell_and_navigation.md': '''# Shell And Navigation

## Official shell
- fixed sidebar
- light topbar
- central content host
- bottom status bar

## Base components
- `AppSidebarNav`
- `AppTopBar`
- `AppWorkspaceHost`
- `AppStatusBar`
- `AppModuleScaffold`
''',
    'architecture/06_master_plan.md': '''# Master Plan

Execution order applied in repository:
- bootstrap
- shell
- demo store
- query helpers
- design system
- orchestration and contracts
- domain basics
- pattern module
- technical flow
- commercial layer
- management layer
- visual and documentation closure
''',
    'api/01_app_context.md': '''# AppContext

Main runtime context exposing:
- demoStore
- demoSession
- shellState
- moduleStateRegistry
- moduleFactoryRegistry
- navigationService
- statusBarService
- dialogService
- demoResetOrchestrator
- toastService
''',
    'api/02_catalogs_and_seeds.md': '''# Catalogs And Seeds

Current demo includes:
- 25 technical cases
- visible states and priorities
- branch options
- technician options
- payment methods
- commercial and technical categories
''',
    'api/03_state_and_navigation.md': '''# State And Navigation

## Global state
- `ShellState`

## Per module state
- filters
- current page
- current selection
- active submodule when needed

## Navigation
- `NavigationService.navigateTo(ModuleId)`
- `NavigationService.refreshCurrent()`
''',
    'guides/01_getting_started.md': '''# Getting Started

## Requirements
- Temurin 21
- Maven 3.9+

## Run
```powershell
mvn clean compile
mvn javafx:run
```

## Demo credentials
- `admin / demo123`
- `tecnico / demo123`
- `recepcion / demo123`
''',
    'guides/02_creating_modules.md': '''# Creating Modules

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
''',
    'guides/03_styling.md': '''# Styling

Source of truth: `planificacion/tecnicell_03_arquitectura_visual_transversal_desktop.md`

Active style layers:
- `tokens.css`
- `theme-light.css`
- `theme-dark.css`
- `controls.css`
- `shell.css`
- `components.css`
- `tables.css`
''',
    'guides/04_workbench_components.md': '''# Workbench Components

Shared pieces:
- `AppModuleHeader`
- `AppContextBar`
- `AppFilterStrip`
- `AppSummaryPanel`
- `AppPaginationBar`
- `AppStatusBadge`
- `AppKpiCard`
- `AppEmptyState`
- `AppLoadingSpinner`
- `TableFilterBar`
''',
    'guides/05_creating_forms.md': '''# Creating Forms

Preferred pieces:
- `AppFormField`
- `AppTextField`
- `AppPasswordField`
- `AppTextArea`
- `AppComboBox`
- `AppDatePicker`
- `AppCheckBox`

Validation policy:
- use `Validator`
- show inline error
- avoid relying only on native alert dialogs
''',
    'decisions/01_why_javafx.md': '# ADR 001 - Why JavaFX\n\nChosen for a desktop demo with native runtime, CSS support and Java ecosystem alignment.\n',
    'decisions/02_why_no_backend.md': '# ADR 002 - Why No Backend\n\nThe blueprint is a self contained demo. No API, no database and no external infrastructure are required.\n',
    'decisions/03_why_demo_store.md': '# ADR 003 - Why DemoStore\n\nAn in-memory store keeps the demo portable, resettable and easy to reason about.\n',
    'decisions/04_constraints.md': '# Constraints\n\nNon negotiable constraints:\n- no backend\n- no API\n- no database\n- no external persistence\n- Java seeds\n- shell root in FXML\n- complex workspaces in Java\n- blueprint over external references\n'
}

module_specs = [
    ('inicio.md','Inicio','tecnicell_modulo_inicio_javafx.md','Operational dashboard','KPIs + alerts + daily queue + recent activity','Open priority modules and export','KPIs and alerts','Implemented as an operational dashboard with direct links.'),
    ('recepcion_tecnica.md','Recepcion tecnica','tecnicell_modulo_recepcion_tecnica_javafx.md','Formal intake of devices','List + detail + intake dialog','New intake, open case, send to diagnosis','Ingresado, pendiente de revision, cancelado','Implemented with modal intake form and connected demo seeds.'),
    ('diagnostico.md','Diagnostico','tecnicell_modulo_diagnostico_javafx.md','Technical evaluation','List + summary + actions','Confirm diagnosis, request approval, send to repairs','Pendiente, en revision, pendiente de aprobacion','Implemented with contextual queue and summary.'),
    ('reparaciones.md','Reparaciones','tecnicell_modulo_reparaciones_javafx.md','Technical work execution','List + summary + actions','Register intervention, start tests, mark ready','En proceso, bloqueado, esperando repuesto, en prueba','Implemented with split view and quick actions.'),
    ('repuestos.md','Repuestos','tecnicell_modulo_repuestos_javafx.md','Parts management','List + summary','Reserve, request, release, go to purchases','Disponible, reservado, solicitado, sin stock','Implemented with demo parts inventory.'),
    ('envios_a_tercero.md','Envios a tercero','tecnicell_modulo_envios_a_tercero_javafx.md','External follow-up','List + summary','Register tracking, return, go back to repairs','Enviado, proceso externo, pendiente retorno, retornado','Implemented with demo data and navigation actions.'),
    ('entrega.md','Entrega','tecnicell_modulo_entrega_javafx.md','Case release to customer','List + release checklist + summary','Confirm delivery, notify, go to cash','Listo para entrega, pendiente retiro, con observaciones','Implemented with release checklist.'),
    ('notificaciones.md','Notificaciones','tecnicell_modulo_notificaciones_javafx.md','Communication traceability','List + summary','Send, retry, inspect history','Pendiente, enviado, sin respuesta, reintentar','Implemented as an operational notifications queue.'),
    ('clientes.md','Clientes','tecnicell_modulo_clientes_javafx.md','Unified customer view','List + summary','Open cases, sales and notifications','Preferred channel, balance, history','Implemented with summary card and cross-module links.'),
    ('accesorios.md','Accesorios','tecnicell_modulo_accesorios_javafx.md','Commercial catalog','List + summary','Sell now, replenish','Disponible, bajo stock, sin stock','Implemented with demo catalog and lateral summary.'),
    ('venta_rapida.md','Venta rapida','tecnicell_modulo_venta_rapida_javafx.md','Fast sale flow','Simple list + simulated cart','Charge','Cart empty / cart in use','Implemented in simplified blueprint closure mode.'),
    ('caja.md','Caja','tecnicell_modulo_caja_javafx.md','Payments and closing','KPIs + list + summary','Charge, partial payment, go to delivery, closing','Pendiente, abonado, pagado, bloquea entrega','Implemented with demo movements and daily totals.'),
    ('inventario.md','Inventario','tecnicell_modulo_inventario_javafx.md','Technical and commercial stock','List + summary','Adjust stock, reserve, go to purchases','Normal, bajo stock, sin stock, critico','Implemented with demo items and notes.'),
    ('proveedores.md','Proveedores','tecnicell_modulo_proveedores_javafx.md','Third party relationship','Summary cards','Go to purchases','Reliability and open orders','Implemented in simplified closure mode.'),
    ('compras.md','Compras','tecnicell_modulo_compras_javafx.md','Purchase orders and receptions','Summary cards','Create order','Pendiente, en transito, solicitado','Implemented in simplified closure mode.'),
    ('reportes.md','Reportes','tecnicell_modulo_reportes_javafx.md','Executive reading','Scrollable dashboard + PDF export','Export cases PDF, export general PDF','Executive KPIs','Implemented with functional PDF export.'),
    ('usuarios_y_roles.md','Usuarios y roles','tecnicell_modulo_usuarios_y_roles_javafx.md','Access and permissions','Summary cards','Edit permissions (simulated)','Configured roles','Implemented in simplified closure mode.'),
    ('configuracion.md','Configuracion','tecnicell_modulo_configuracion_javafx.md','General parameters','Summary cards','Reset demo','Demo configuration','Implemented with real demo reset.')
]

for rel, content in static_files.items():
    path = root / rel
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(content, encoding='utf-8')

module_template = '''# {title}

## Blueprint source
- `{source}`

## Purpose
{purpose}

## Mandatory layout from blueprint
{layout}

## Main actions
{actions}

## States and visible signals
{states}

## Integration with other modules
This module belongs to the full product flow and must stay integrated with shell, navigation and preserved state.

## Implemented currently
{implemented}

## Pending or simplified in demo
- Not every detail from the blueprint is modeled at full depth.
- The current target is blueprint closure with visual consistency, navigation and coherent demo narrative.
'''

for spec in module_specs:
    filename, title, source, purpose, layout, actions, states, implemented = spec
    content = module_template.format(
        title=title,
        source=source,
        purpose=purpose,
        layout=layout,
        actions=actions,
        states=states,
        implemented=implemented,
    )
    (root / 'modules' / filename).write_text(content, encoding='utf-8')

print('docs regenerated cleanly')
