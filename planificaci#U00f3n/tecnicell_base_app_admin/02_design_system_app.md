# Design System Neutral App

## Objetivo

Definir un design system neutral `App*` para apps desktop JavaFX administrativas: sobrio, actual, estable, simple y nada barato.

## Direccion Visual

- light-first
- desktop-first
- sobrio tecnico-administrativo
- limpio y actual
- sin look arcaico
- sin look startup web
- sin decoracion excesiva

## Principios Visuales

- La jerarquia se resuelve con espaciado, tipografia y contraste.
- El color se usa para estado, riesgo y accion.
- Los controles deben verse mejores que el default de JavaFX, pero seguir sintiendose robustos.
- La UI debe tolerar alta densidad de informacion sin parecer apretada.

## Tipografia

- fuente base: `Segoe UI`
- titulo de modulo: `18px`
- titulo de seccion: `14px`
- texto general: `12px`
- texto auxiliar: `11px`
- peso alto solo para titulos y subtitulos importantes

## Escala Base

- spacing: `4 / 8 / 12 / 16 / 24 / 32`
- radios: `4 / 6 / 8`
- alturas de control: `28 / 34 / 40`
- iconos: `16 / 18 / 20`
- row height de tabla: `38`

## Paleta Base Recomendada

```text
-app-color-bg-canvas        #F4F6F8
-app-color-bg-surface       #FFFFFF
-app-color-bg-surface-muted #FAFBFC
-app-color-bg-sunken        #EEF2F5
-app-color-border-subtle    #D7DEE5
-app-color-border-strong    #BCC7D1
-app-color-text-primary     #1B2733
-app-color-text-secondary   #536171
-app-color-text-muted       #7B8793
-app-color-primary          #2F5D79
-app-color-primary-hover    #264C63
-app-color-primary-pressed  #1E3E50
-app-color-primary-soft     #E7EFF5
-app-color-success          #2F7A59
-app-color-warning          #A66A16
-app-color-danger           #B94A48
-app-color-info             #356E9A
```

## Estructura CSS Recomendada

```text
resources/css/
  tokens.css
  theme-light.css
  base.css
  controls.css
  shell.css
  components.css
  tables.css
```

## Convenciones CSS

- clases base: `.app-*`
- variantes: `.variant-*`
- tonos: `.tone-*`
- estados: `.is-*`

Ejemplos:

- `.app-button.variant-primary`
- `.app-status-badge.tone-warning`
- `.app-field.is-invalid`

## Controles Simples `App*`

Estos controles deben ser wrappers finos sobre JavaFX:

- `AppButton`
- `AppIconButton`
- `AppTextField`
- `AppSearchField`
- `AppPasswordField`
- `AppTextArea`
- `AppComboBox<T>`
- `AppDatePicker`
- `AppCheckBox`
- `AppRadioButton`
- `AppToggleButton`

## Regla De Implementacion

- Los controles simples no deben cargar demasiada logica.
- Deben aplicar su `styleClass` base automaticamente.
- Deben ofrecer variantes minimas y utiles.
- Si hace falta fluidez, usar pequenos helpers, no builders grandes.

## Botones

Variantes recomendadas:

- `primary`
- `secondary`
- `ghost`
- `danger`
- `toolbar`
- `icon`

Reglas:

- altura normal: `34px`
- padding horizontal generoso pero sobrio
- solo una accion primaria fuerte por bloque
- `danger` solo para acciones realmente destructivas

## Campos

Reglas:

- fondo claro
- borde sutil
- hover suave
- focus visible
- disabled legible
- placeholder discreto
- label visible en formularios serios

## Formularios

El formulario serio no debe depender solo del control suelto. Debe existir:

- `AppFormField`

Responsabilidades:

- label
- control
- helper text
- error text
- layout consistente

## Componentes Compartidos `App*`

Estos deben existir desde la base:

- `AppModuleHeader`
- `AppSidebarNav`
- `AppTopBar`
- `AppContextBar`
- `AppSubmoduleStrip`
- `AppFilterStrip`
- `AppWorkspaceHost`
- `AppStatusBar`
- `AppPaginationBar`
- `AppStatusBadge`
- `AppKpiCard`
- `AppEmptyState`
- `AppSummaryPanel`
- `AppSectionCard`
- `AppModuleScaffold`

## Rol Del Shell

El shell debe quedar montado y gobernado por estos componentes:

- `AppSidebarNav`
- `AppTopBar`
- `AppWorkspaceHost`
- `AppStatusBar`

Reglas:

- estos componentes son propiedad del shell, no de los modulos
- los modulos no deben conocer el layout principal por dentro
- el shell observa estado y presenta contexto global de forma consistente

## Rol De `AppModuleScaffold`

`AppModuleScaffold` es la estructura oficial de modulo.

Debe gobernar estas zonas:

- `header`
- `context bar`
- `filters`
- `submodule strip`
- `main content`
- `summary panel`
- `footer`

Reglas:

- todo modulo real debe montarse sobre este scaffold
- ningun modulo debe inventar su propia macroestructura principal sin necesidad fuerte
- el scaffold puede dejar `summary` y `footer` como opcionales

## Politica De Componentes Del Workbench

- los workspaces complejos se componen en Java programatico
- los modulos deben ensamblar piezas `App*`, no repetir layout a mano cada vez
- `AppContextBar`, `AppFilterStrip`, `AppSummaryPanel` y `AppPaginationBar` son piezas estandar
- la consistencia del workbench vale mas que la originalidad visual modulo por modulo

## Tabla

La `TableView` debe estilizarse por CSS y helpers, no por subclases complejas.

Reglas:

- header sobrio
- zebra muy suave
- row seleccionada con tono soft del primary
- celdas con padding consistente
- badges en celdas para estados
- placeholder limpio

## Sidebar

Reglas recomendadas:

- ancho fijo aproximado: `248px`
- fondo sobrio
- item alto: `40px`
- activo con tono soft y rail o realce lateral
- icono pequeno y consistente

## Topbar

Reglas:

- altura baja o media
- titulo y subtitulo claros
- contexto global discreto
- acciones a la derecha
- nada de cromado pesado

La topbar no debe ser administrada directamente por los modulos. Debe poblarse desde estado y contratos.

## Iconografia

Recomendacion:

- usar `SVG outline`
- evitar emoji como sistema final
- tamanos consistentes
- estilo unico en toda la app

## Accesibilidad Operativa

- foco visible de teclado
- contraste suficiente
- accion icon-only con tooltip
- errores con texto, no solo color
- estados criticos con palabra y color

## Anti-patrones Del Design System

- sombras grandes
- bordes excesivamente redondos
- gradientes
- glassmorphism
- look de POS retail para toda la app
- controls custom innecesariamente complejos

## Regla Final

El design system `App*` debe verse profesional, administrativo y actual. No debe llamar la atencion por estetica, sino por claridad y consistencia.
