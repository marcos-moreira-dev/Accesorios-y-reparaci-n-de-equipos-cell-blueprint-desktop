# Roadmap Base De Implementacion

## Objetivo

Definir el orden de construccion recomendado para obtener primero una base estable y luego los modulos prioritarios del demo.

## Estrategia General

Primero se construye la base neutral reusable. Despues el flujo tecnico central. Luego la capa comercial complementaria. Al final se completa la capa institucional y de soporte.

## Fase 0 - Bootstrap Tecnico

Objetivo:

- dejar el proyecto listo para correr con Java 21 y JavaFX

Entregables:

- `pom.xml`
- launcher
- estructura base de paquetes
- resources base
- configuracion inicial del shell

## Fase 1 - Shell Y Navegacion

Objetivo:

- dejar una app navegable con shell estable

Entregables:

- sidebar
- topbar
- workspace host
- barra de estado demo
- rutas y descriptores base

## Fase 2 - Core Demo

Objetivo:

- sostener toda la app con memoria y seeds

Entregables:

- `DemoStore`
- `DemoDataInitializer`
- `DemoResetService`
- contexto demo: usuario, sucursal, modo demo

## Fase 3 - Core Query

Objetivo:

- evitar repeticion de logica operativa en la UI

Entregables:

- `PageRequest`
- `PageResult`
- `SortSpec`
- `SortDirection`
- `PaginationHelper`
- `FilterSupport`

## Fase 4 - Design System Y UI Shared

Objetivo:

- fijar el lenguaje visual y los componentes reutilizables

Entregables:

- `tokens.css`
- `theme-light.css`
- `base.css`
- `controls.css`
- `shell.css`
- `components.css`
- `tables.css`
- controles `App*`
- componentes compartidos del shell y workbench

## Fase 5 - Orquestacion De App Y Contratos

Objetivo:

- cerrar la plataforma interna antes del primer modulo real

Entregables:

- `ShellState`
- `ModuleStateRegistry`
- `ModuleFactoryRegistry`
- `NavigationService`
- `StatusBarService`
- `DialogService`
- `DemoResetOrchestrator`
- `AppModule`
- `ModuleContext`
- `WorkspaceView`
- politica oficial de preservacion de estado

## Fase 6 - Dominio Comun AppDemo

Objetivo:

- fijar el idioma del sistema antes de multiplicar pantallas

Entregables:

- entidades base
- enums de estados y tipos oficiales
- catalogos y seeds alineados al blueprint

## Fase 7 - Modulo Patron

Objetivo:

- validar la base end-to-end con el primer modulo fuerte

Modulo recomendado:

- `Recepcion tecnica`

Debe validar:

- shell
- filtros
- tabla
- summary panel
- estados
- seeds
- contratos de modulo y workspace
- flujo minimo del caso tecnico

## Fase 8 - Flujo Tecnico Principal

Objetivo:

- construir la historia central del producto

Orden recomendado:

1. `Diagnostico`
2. `Reparaciones`
3. `Repuestos`
4. `Envios a tercero`
5. `Entrega`
6. `Notificaciones`
7. `Caja`

## Fase 9 - Capa Comercial Complementaria

Objetivo:

- completar la experiencia mixta tecnico-comercial

Orden recomendado:

1. `Inicio`
2. `Clientes`
3. `Venta rapida`
4. `Accesorios`
5. `Inventario`

## Fase 10 - Capa Institucional Y De Soporte

Objetivo:

- completar el demo ejecutivo, administrativo y de soporte

Orden recomendado:

1. `Reportes`
2. `Usuarios y roles`
3. `Configuracion`
4. `Proveedores`
5. `Compras`

Nota: si `Repuestos` o `Envios a tercero` requieren soporte narrativo adicional para el demo, `Proveedores` y `Compras` pueden adelantarse parcialmente.

## Criterios De Estabilidad

La base puede considerarse estable cuando:

- la app abre siempre con shell consistente
- la navegacion no rompe el layout
- la navegacion respeta contratos y ciclo de vida de modulo
- el reset demo recompone el estado de forma confiable
- los componentes compartidos evitan duplicacion real
- los modulos nuevos pueden montarse repitiendo patron
- el codigo reusable puede copiarse sin arrastrar dominio equivocado

## Criterios De Calidad Por Modulo

- layout coherente con el sistema
- acciones principales claras
- estados visibles con texto
- filtros utiles
- detalle contextual si el modulo lo necesita
- cero dependencia de infraestructura externa
- seeds coherentes con el relato demo

## Riesgos De Implementacion

- intentar hacer demasiados modulos antes de cerrar el modulo patron
- intentar hacer negocio real antes de cerrar la orquestacion de app
- copiar modulos completos de Optica
- dejar crecer demasiado los controllers
- mover logica de negocio a la vista
- convertir `core` en contenedor de cualquier cosa

## Regla Final

El roadmap favorece estabilidad, repetibilidad y foco. Primero base reusable y orquestacion. Luego flujo tecnico. Despues expansion funcional.
