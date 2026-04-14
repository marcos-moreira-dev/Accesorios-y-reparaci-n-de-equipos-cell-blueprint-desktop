# Plan maestro de arquitectura JavaFX para AppDemo

## 1. Propósito de este documento

Este documento no implementa nada todavía. Su función es fijar una base mínima, estable y autocontenida para que la futura implementación de AppDemo en JavaFX no colapse en estructura, contexto ni organización.

La idea no es construir una arquitectura enorme ni elegante en exceso. La idea es definir una arquitectura mínima oficial, suficientemente limpia para que:

- la IA pueda trabajar módulo por módulo sin confundirse
- el proyecto tenga una forma repetible
- los seeds en memoria sean fáciles de mantener
- cada módulo tenga una vista clara sin mezclar demasiado la lógica
- los futuros lienzos de implementación se puedan hacer por tandas

---

## 2. Principio arquitectónico general

La arquitectura oficial base de AppDemo Desktop debe ser una arquitectura **MVC ligera por módulo**, con una pequeña capa compartida para navegación, seeds en memoria, utilidades visuales y modelos simples.

No conviene irse a una arquitectura compleja tipo enterprise real con demasiadas capas, repositorios abstractos, eventos globales elaborados o inyección excesiva. Para esta etapa propagandística y autocontenida, lo más sano es:

- una app JavaFX autocontenida
- datos en memoria
- navegación central simple
- módulos aislados por carpeta
- seeds escritos en código
- servicios en memoria por dominio
- vistas JavaFX organizadas por módulo
- controllers ligeros y directos

---

## 3. Decisión escrita en piedra

La decisión oficial base es esta:

**AppDemo Desktop se implementará como una aplicación JavaFX con un shell principal, módulos desacoplados por paquete, seeds en memoria, navegación central simple, servicios internos por dominio y vistas construidas de forma consistente con BorderPane, SplitPane, VBox, HBox, GridPane, TableView y ScrollPane.**

---

## 4. Filosofía de implementación

### Lo que sí se busca
- consistencia visual
- consistencia estructural
- navegación estable
- módulos previsibles
- facilidad para iterar con IA
- facilidad para meter muchos seeds
- facilidad para corregir sin reescribir todo

### Lo que no se busca
- arquitectura enterprise pesada
- persistencia real
- autenticación real compleja
- sistema de permisos de producción
- patrón exagerado por cada detalle
- abstracciones prematuras

---

## 5. Estructura oficial mínima del proyecto

## Árbol mínimo oficial

```text
AppDemo-desktop/
├─ pom.xml
├─ README.md
├─ .gitignore
├─ docs/
│  ├─ arquitectura/
│  │  ├─ plan-maestro-javafx.md
│  │  ├─ modulos-resumen.md
│  │  └─ decisiones-escritas-en-piedra.md
│  └─ lienzos/
│     └─ ...
├─ src/
│  ├─ main/
│  │  ├─ java/
│  │  │  └─ com/AppDemo/desktop/
│  │  │     ├─ AppDemoApp.java
│  │  │     ├─ launcher/
│  │  │     │  └─ AppLauncher.java
│  │  │     ├─ app/
│  │  │     │  ├─ AppShell.java
│  │  │     │  ├─ AppState.java
│  │  │     │  ├─ AppRoutes.java
│  │  │     │  └─ AppContext.java
│  │  │     ├─ navigation/
│  │  │     │  ├─ NavigationController.java
│  │  │     │  ├─ NavigationService.java
│  │  │     │  └─ RouteDefinition.java
│  │  │     ├─ shared/
│  │  │     │  ├─ components/
│  │  │     │  │  ├─ TopBar.java
│  │  │     │  │  ├─ SideBar.java
│  │  │     │  │  ├─ SummaryCard.java
│  │  │     │  │  ├─ StatusBadge.java
│  │  │     │  │  ├─ MetricCard.java
│  │  │     │  │  └─ ConfirmDialog.java
│  │  │     │  ├─ layout/
│  │  │     │  │  ├─ ModuleScaffold.java
│  │  │     │  │  ├─ ModuleHeaderFactory.java
│  │  │     │  │  ├─ SplitViewFactory.java
│  │  │     │  │  └─ FormSectionFactory.java
│  │  │     │  ├─ styles/
│  │  │     │  │  ├─ ThemeTokens.java
│  │  │     │  │  ├─ UiConstants.java
│  │  │     │  │  └─ StyleClasses.java
│  │  │     │  ├─ util/
│  │  │     │  │  ├─ DateUtils.java
│  │  │     │  │  ├─ MoneyUtils.java
│  │  │     │  │  ├─ SeedUtils.java
│  │  │     │  │  └─ ValidationUtils.java
│  │  │     │  └─ enums/
│  │  │     │     └─ ...
│  │  │     ├─ seed/
│  │  │     │  ├─ SeedRegistry.java
│  │  │     │  ├─ DemoDataInitializer.java
│  │  │     │  ├─ catalog/
│  │  │     │  │  ├─ SeedUsers.java
│  │  │     │  │  ├─ SeedClients.java
│  │  │     │  │  ├─ SeedInventory.java
│  │  │     │  │  ├─ SeedSuppliers.java
│  │  │     │  │  └─ ...
│  │  │     │  └─ scenarios/
│  │  │     │     ├─ RepairScenarioSeeds.java
│  │  │     │     ├─ SalesScenarioSeeds.java
│  │  │     │     └─ DashboardScenarioSeeds.java
│  │  │     ├─ domain/
│  │  │     │  ├─ common/
│  │  │     │  │  ├─ BaseRecord.java
│  │  │     │  │  ├─ MoneyValue.java
│  │  │     │  │  └─ AuditInfo.java
│  │  │     │  ├─ customer/
│  │  │     │  ├─ repair/
│  │  │     │  ├─ sales/
│  │  │     │  ├─ inventory/
│  │  │     │  ├─ supplier/
│  │  │     │  ├─ external/
│  │  │     │  ├─ user/
│  │  │     │  └─ settings/
│  │  │     ├─ service/
│  │  │     │  ├─ customer/
│  │  │     │  ├─ repair/
│  │  │     │  ├─ sales/
│  │  │     │  ├─ inventory/
│  │  │     │  ├─ supplier/
│  │  │     │  ├─ external/
│  │  │     │  ├─ report/
│  │  │     │  ├─ user/
│  │  │     │  └─ settings/
│  │  │     ├─ modules/
│  │  │     │  ├─ inicio/
│  │  │     │  ├─ recepcion/
│  │  │     │  ├─ diagnostico/
│  │  │     │  ├─ reparaciones/
│  │  │     │  ├─ entrega/
│  │  │     │  ├─ caja/
│  │  │     │  ├─ notificaciones/
│  │  │     │  ├─ venta_rapida/
│  │  │     │  ├─ clientes/
│  │  │     │  ├─ repuestos/
│  │  │     │  ├─ inventario/
│  │  │     │  ├─ accesorios/
│  │  │     │  ├─ reportes/
│  │  │     │  ├─ envios_tercero/
│  │  │     │  ├─ proveedores/
│  │  │     │  ├─ compras/
│  │  │     │  ├─ usuarios_roles/
│  │  │     │  └─ configuracion/
│  │  │     └─ bootstrap/
│  │  │        ├─ ModuleRegistry.java
│  │  │        ├─ ServiceRegistry.java
│  │  │        └─ ShellBootstrap.java
│  │  └─ resources/
│  │     ├─ css/
│  │     │  ├─ app.css
│  │     │  ├─ theme-light.css
│  │     │  └─ components.css
│  │     ├─ icons/
│  │     ├─ images/
│  │     └─ text/
│  │        └─ messages.properties
│  └─ test/
│     └─ java/
│        └─ com/AppDemo/desktop/
│           └─ smoke/
│              ├─ SeedSmokeTest.java
│              └─ RouteSmokeTest.java
└─ scripts/
   ├─ run-dev.bat
   ├─ package-demo.bat
   └─ diagnostics.bat
```

---

## 6. Justificación del árbol mínimo oficial

### `app/`
Aquí vive el corazón mínimo de la aplicación. No contiene reglas del negocio como tal. Solo guarda:
- shell principal
- estado general de app
- rutas
- contexto compartido

### `navigation/`
Aquí vive la navegación. La app necesita un punto único que sepa:
- qué módulo está visible
- cómo cambiar el área de trabajo
- cómo cargar una vista principal

### `shared/`
Aquí viven piezas realmente compartidas. No debe convertirse en cajón de sastre. Solo contiene:
- componentes reutilizables
- fábricas simples de layout
- tokens visuales
- utilidades básicas

### `seed/`
Aquí vive toda la memoria falsa del sistema. Este bloque es importantísimo porque tu proyecto depende de seeds en memoria para parecer funcional sin BD.

### `domain/`
Aquí viven las clases del dominio, agrupadas por tema. No hace falta sobrearquitectura, pero sí conviene mantener cierta limpieza para que el sistema no sea una sopa de DTOs y rows.

### `service/`
Aquí viven los servicios en memoria. Son la capa que manipula listas, filtra, agrega, actualiza estados y alimenta las vistas.

### `modules/`
Aquí vive cada módulo visible del sistema, bien separado.

### `bootstrap/`
Aquí vive el arranque formal del sistema: registro de servicios, módulos y shell.

---

## 7. Regla oficial por módulo

Cada módulo debe tener una subestructura mínima repetible.

## Subárbol mínimo por módulo

```text
modules/<modulo>/
├─ <Modulo>View.java
├─ <Modulo>Controller.java
├─ <Modulo>State.java
├─ <Modulo>Filters.java
├─ model/
│  ├─ <Modulo>RowModel.java
│  ├─ <Modulo>DetailModel.java
│  └─ ...
├─ form/
│  ├─ <Modulo>FormView.java
│  ├─ <Modulo>FormController.java
│  └─ <Modulo>FormData.java
├─ summary/
│  └─ <Modulo>SummaryPane.java
└─ section/
   ├─ <Modulo>HeaderSection.java
   ├─ <Modulo>MainTableSection.java
   ├─ <Modulo>DetailSection.java
   └─ ...
```

---

## 8. Qué significa esta estructura por módulo

### `<Modulo>View.java`
Es la vista principal del módulo. Ensambla:
- encabezado
- filtros
- tabla o panel izquierdo
- panel resumen o panel derecho
- botones principales

### `<Modulo>Controller.java`
Maneja:
- acciones del módulo
- filtros
- selección de filas
- refresco de vista
- navegación interna mínima

### `<Modulo>State.java`
Guarda estado UI del módulo:
- fila seleccionada
- filtros activos
- página actual
- bloque activo
- edición actual

### `<Modulo>Filters.java`
Encapsula lo mínimo para búsqueda y filtros sin regar variables por todas partes.

### `model/`
Contiene modelos pensados para tabla y resumen visual. No necesariamente son el dominio puro.

### `form/`
Contiene la subvista de formulario del módulo, si aplica.

### `summary/`
Contiene el panel derecho persistente.

### `section/`
Permite romper una vista muy larga en secciones manejables sin caer en sobreingeniería.

---

## 9. Regla oficial de naming

### Vistas principales
- `InicioView`
- `RecepcionView`
- `DiagnosticoView`
- `ReparacionesView`
- `EntregaView`
- `CajaView`
- `NotificacionesView`
- `VentaRapidaView`
- `ClientesView`
- `RepuestosView`
- `InventarioView`
- `AccesoriosView`
- `ReportesView`
- `EnviosTerceroView`
- `ProveedoresView`
- `ComprasView`
- `UsuariosRolesView`
- `ConfiguracionView`

### Servicios
- `CustomerService`
- `RepairCaseService`
- `SalesService`
- `CashService`
- `NotificationService`
- `InventoryService`
- `PartService`
- `SupplierService`
- `PurchaseService`
- `ExternalWorkService`
- `UserService`
- `SettingsService`
- `ReportService`

---

## 10. Capa de seeds en memoria

## Decisión escrita en piedra
Todos los seeds deben vivir en código, organizados y reutilizables, no regados dentro de cada vista.

### Regla oficial
Los módulos no deben crear datos inline salvo excepciones muy pequeñas.

### Flujo mínimo oficial
1. `DemoDataInitializer` crea el universo base
2. `SeedRegistry` expone el acceso
3. los servicios consumen esos datos
4. las vistas consumen los servicios

### Qué permite esto
- sembrar muchos registros
- cambiar seeds sin romper las vistas
- reutilizar escenarios en varios módulos
- mantener apariencia de sistema real

---

## 11. Capa de servicios en memoria

Cada servicio debe manipular listas simples en memoria.

### Ejemplo conceptual
- `CustomerService` devuelve clientes, busca, filtra, actualiza estado visible
- `RepairCaseService` devuelve casos, cambia estado, asigna técnico
- `InventoryService` devuelve stock, marca bajo stock, ajusta cantidad
- `PurchaseService` crea órdenes, cambia estado a emitida o recibida

### Regla importante
No meter lógica visual dentro del servicio.
No meter datos inline dentro de la vista.
No meter servicios enormes que hagan todo.

---

## 12. Shell principal de la aplicación

La app debe tener un shell estable que nunca cambie demasiado.

## Estructura conceptual del shell
- top bar global
- sidebar global
- área de trabajo central intercambiable
- barra mínima de contexto o estado si luego hace falta

## Clases mínimas involucradas
- `AppShell`
- `TopBar`
- `SideBar`
- `NavigationService`
- `ModuleRegistry`

---

## 13. Regla oficial de navegación

La navegación debe ser simple.

### No conviene
- múltiples stages
- ventanas hijas innecesarias
- navegación basada en hacks

### Sí conviene
- una ventana principal
- área central que reemplaza el contenido
- formularios incrustados o pseudo-subvistas
- navegación declarada por rutas simples

### Rutas mínimas sugeridas
```text
inicio
recepcion
diagnostico
reparaciones
entrega
caja
notificaciones
venta_rapida
clientes
repuestos
inventario
accesorios
reportes
envios_tercero
proveedores
compras
usuarios_roles
configuracion
```

---

## 14. Regla visual oficial

### Base visual
- `BorderPane` para shell y módulos principales
- `SplitPane` cuando hay tabla + panel resumen
- `ScrollPane` para formularios y reportes largos
- `VBox` para apilar secciones
- `HBox` para acciones y franja superior
- `GridPane` para formularios
- `TableView` para listados principales

### Regla escrita en piedra
No abusar de paneles redondeados.
No abusar de tarjetas decorativas.
No meter demasiadas tablas gigantes por pantalla.

---

## 15. Árbol mínimo oficial de implementación por tandas

Aquí no se implementa nada todavía. Solo se define el orden sano de aterrizaje.

## Tanda 0: base institucional de la app

Objetivo:
levantar el cascarón y asegurar que la arquitectura no colapse.

### Incluiría
- `pom.xml`
- `AppDemoApp`
- `AppLauncher`
- `AppShell`
- `NavigationService`
- `SideBar`
- `TopBar`
- `AppRoutes`
- `ModuleRegistry`
- `ThemeTokens`
- `UiConstants`
- `app.css`
- `SeedRegistry`
- `DemoDataInitializer`
- `ServiceRegistry`

### Resultado esperado
una app que abre, tiene shell, sidebar, top bar y cambia de módulos con vistas placeholder.

---

## Tanda 1: módulos núcleo del flujo técnico

Objetivo:
asegurar el corazón narrativo del negocio.

### Módulos
- Recepción técnica
- Diagnóstico
- Reparaciones
- Entrega

### Qué se aterriza superficialmente primero
- tabla principal
- filtros visibles
- panel resumen derecho
- formulario esqueleto
- seeds coherentes
- navegación entre estados visuales

### Resultado esperado
ya se puede contar la historia completa del caso técnico.

---

## Tanda 2: módulos de cobro y comunicación

### Módulos
- Caja
- Notificaciones
- Venta rápida

### Objetivo
cerrar la capa de operación diaria y mostrador.

### Aterrizaje superficial
- tabla principal
- botones de acción
- estados de cobro y aviso
- seeds comerciales
- conexión visual con entrega y clientes

---

## Tanda 3: módulos de relación y stock

### Módulos
- Clientes
- Repuestos
- Inventario
- Accesorios

### Objetivo
dar profundidad al negocio y a la memoria operativa del sistema.

### Aterrizaje superficial
- directorios y catálogos
- filtros por estado y categoría
- panel derecho útil
- relaciones visuales entre cliente, stock y venta

---

## Tanda 4: módulos externos y de abastecimiento

### Módulos
- Envíos a tercero
- Proveedores
- Compras

### Objetivo
cerrar la relación del sistema con el mundo exterior.

### Aterrizaje superficial
- tabla de seguimiento
- proveedor relacionado
- pedido relacionado
- estado y tiempos
- costos visibles

---

## Tanda 5: módulos institucionales y ejecutivos

### Módulos
- Reportes
- Usuarios y roles
- Configuración

### Objetivo
darle cara de sistema serio, administrable y vendible.

### Aterrizaje superficial
- dashboard ejecutivo
- roles y permisos visibles
- categorías de configuración
- bloqueos visuales y parámetros globales

---

## 16. Cómo deben verse las primeras iteraciones reales

No conviene implementar un módulo “completo” desde el inicio.

## Forma sana de iterar por módulo

### Iteración 1
- shell del módulo
- encabezado
- filtros
- tabla principal con seeds
- selección de fila
- panel derecho resumido

### Iteración 2
- formulario o subvista
- botones de acción
- cambios visuales de estado
- navegación interna básica

### Iteración 3
- más seeds
- mejor layout
- pulido de textos
- refinamiento de estilos
- acciones cruzadas con otros módulos

### Iteración 4
- validaciones visuales básicas
- detalles de UX
- iconografía final
- refinamiento propagandístico

---

## 17. Primera tanda de lienzos de implementación sugerida

Como tú dijiste, después pedirás varias tandas y luego iteración.

La primera tanda más sana para empezar a aterrizar sería esta:

### Lienzos de implementación, tanda 1
- Shell principal de AppDemo
- Sidebar global
- Top bar global
- ModuleScaffold base
- Recepción técnica, versión superficial
- Diagnóstico, versión superficial
- Reparaciones, versión superficial
- Entrega, versión superficial

## Por qué esta tanda primero
Porque aquí se define:
- cómo se ve la app
- cómo navega
- cómo se monta un módulo
- cómo se ve el flujo técnico completo

Y con eso luego repetirás patrón sobre el resto.

---

## 18. Segunda tanda de lienzos sugerida

### Lienzos de implementación, tanda 2
- Caja
- Notificaciones
- Venta rápida
- Clientes

## Objetivo
cerrar el mostrador y la capa relacional visible.

---

## 19. Tercera tanda de lienzos sugerida

### Lienzos de implementación, tanda 3
- Repuestos
- Inventario
- Accesorios
- Envíos a tercero

## Objetivo
cerrar stock, catálogo y soporte técnico externo.

---

## 20. Cuarta tanda de lienzos sugerida

### Lienzos de implementación, tanda 4
- Proveedores
- Compras
- Reportes
- Usuarios y roles
- Configuración

## Objetivo
cerrar institucionalidad, abastecimiento y lectura ejecutiva.

---

## 21. Qué significa “aterrizar superficialmente” un módulo

Para esta etapa, aterrizar superficialmente significa:

- definir carpetas y clases mínimas
- definir qué construye cada clase
- definir flujo de datos seed → service → controller → view
- definir qué nodos JavaFX usa cada sección
- definir qué eventos básicos existen
- definir qué se pospone

No significa:
- terminar la lógica completa
- hacer validaciones complejas
- dejar el módulo listo para producción
- conectar persistencia real

---

## 22. Regla oficial de complejidad

### Complejidad que sí conviene
- estructural
- narrativa
- consistencia visual
- claridad de responsabilidades

### Complejidad que no conviene todavía
- infraestructura real
- seguridad real avanzada
- base de datos
- sincronización
- IO complejo
- configuración por archivos externos

---

## 23. Qué se pospone deliberadamente

Para no colapsar contexto, se pospone:

- autenticación real
- base de datos real
- persistencia en JSON o archivos
- exportación real a PDF/Excel
- impresión real
- observables complejos si no hacen falta
- DI framework
- FXML, salvo que luego tú lo pidas explícitamente

## Decisión recomendada
Para esta etapa conviene **JavaFX programático** antes que FXML, porque la IA puede iterar mejor archivo por archivo sin fragmentar demasiado la vista.

---

## 24. Cierre del plan maestro

La arquitectura mínima oficial de AppDemo Desktop ya puede considerarse definida así:

- shell único
- navegación central simple
- módulos separados por paquete
- servicios en memoria por dominio
- seeds organizados en un registro central
- patrón MVC ligero por módulo
- implementación por tandas
- refinamiento iterativo posterior

## Próximo paso natural
El siguiente paso sano no es rehacer lienzos viejos.
El siguiente paso sano es pedir la **primera tanda de lienzos de implementación superficial**, comenzando por:

- Shell principal
- Sidebar
- Top bar
- ModuleScaffold
- Recepción técnica
- Diagnóstico
- Reparaciones
- Entrega

Ese sería el inicio más estable para aterrizar AppDemo sin romper la estructura.



## 25. Tanda 1 de aterrizaje superficial en el mismo plan maestro

Esta tanda no busca terminar módulos completos. Su función es dejar montada la base visual, estructural y navegable del corazón técnico de AppDemo.

### Tanda 1 oficial
- Shell principal de AppDemo
- Sidebar global
- Top bar global
- ModuleScaffold base
- Recepción técnica, versión superficial
- Diagnóstico, versión superficial
- Reparaciones, versión superficial
- Entrega, versión superficial

### Resultado esperado de la tanda 1
Al finalizar esta tanda, la aplicación debe ser capaz de:
- abrir correctamente con una sola ventana principal
- mostrar sidebar y top bar estables
- cambiar de módulo desde navegación central
- renderizar cuatro módulos núcleo con tabla principal, filtros básicos y panel derecho
- cargar seeds en memoria sin romper la estructura
- dejar visible una arquitectura repetible para el resto de módulos

---

## 26. Aterrizaje superficial del Shell principal de AppDemo

## Objetivo
Construir el cascarón global de la aplicación y fijar el punto único de entrada visual.

## Archivos mínimos implicados
```text
app/
├─ AppShell.java
├─ AppState.java
├─ AppRoutes.java
└─ AppContext.java
launcher/
└─ AppLauncher.java
AppDemoApp.java
bootstrap/
├─ ModuleRegistry.java
├─ ServiceRegistry.java
└─ ShellBootstrap.java
```

## Responsabilidad de cada archivo

### `AppDemoApp.java`
Debe extender `Application` y delegar todo el armado del sistema a `ShellBootstrap` o `AppLauncher`.

### `AppLauncher.java`
Debe encargarse de:
- arrancar servicios base
- inicializar seeds
- construir `AppContext`
- levantar `AppShell`

### `AppShell.java`
Debe construir la ventana principal con:
- `BorderPane` raíz
- `TopBar` en `top`
- `SideBar` en `left`
- contenedor central navegable en `center`

### `AppState.java`
Debe guardar:
- ruta actual
- título activo del módulo
- módulo cargado actualmente
- banderas simples de navegación si hacen falta

### `AppRoutes.java`
Debe declarar las rutas oficiales del sistema.

### `AppContext.java`
Debe exponer de forma simple:
- servicios
- navegación
- estado global
- tokens visuales si hace falta

### `ModuleRegistry.java`
Debe mapear ruta → proveedor de vista principal del módulo.

### `ServiceRegistry.java`
Debe crear y exponer los servicios en memoria.

### `ShellBootstrap.java`
Debe construir el orden correcto de arranque:
- seeds
- servicios
- navegación
- shell
- vista inicial

## Resultado visual esperado
Una ventana funcional con:
- top bar estable
- sidebar funcional
- área central vacía o con módulo inicial
- navegación básica ya viva

---

## 27. Aterrizaje superficial del Sidebar global

## Objetivo
Definir el panel izquierdo fijo desde donde se navega entre módulos.

## Archivos mínimos implicados
```text
shared/components/
├─ SideBar.java
└─ SideBarItem.java
navigation/
├─ NavigationController.java
└─ NavigationService.java
```

## Responsabilidad del sidebar
Debe:
- renderizar el logo o nombre corto del sistema
- mostrar botones de módulos
- marcar visualmente el módulo activo
- delegar navegación al `NavigationService`

## Estructura visual sugerida
- `VBox` raíz
- bloque superior con nombre/logo
- `Separator`
- lista vertical de botones de módulos
- bloque inferior opcional para versión o usuario activo

## Lista mínima oficial de botones
- Inicio
- Recepción técnica
- Diagnóstico
- Reparaciones
- Entrega
- Caja
- Notificaciones
- Venta rápida
- Clientes
- Repuestos
- Inventario
- Accesorios
- Reportes
- Envíos a tercero
- Proveedores
- Compras
- Usuarios y roles
- Configuración

## Regla visual escrita en piedra
El sidebar no debe reconstruirse cada vez que cambie el módulo. Debe ser una estructura persistente y estable.

## Primer aterrizaje superficial
En la primera iteración basta con:
- botones navegables
- íconos simples o texto
- resaltado del módulo activo
- tooltips

No hace falta todavía:
- animación
- colapsado complejo
- personalización avanzada

---

## 28. Aterrizaje superficial del Top bar global

## Objetivo
Definir la barra superior persistente del sistema.

## Archivos mínimos implicados
```text
shared/components/
└─ TopBar.java
shared/layout/
└─ ModuleHeaderFactory.java
```

## Responsabilidad del top bar
Debe mostrar:
- nombre visible del módulo actual
- subtítulo corto o breadcrumb simple
- usuario activo resumido
- fecha o contexto breve si hace falta

## Estructura visual sugerida
- `HBox` raíz
- zona izquierda con título y subtítulo
- `Region` expansora
- zona derecha con usuario activo y una acción liviana si hace falta

## Regla importante
El top bar no debe competir con el encabezado propio de cada módulo. Debe ser global, sobrio y estable.

## Primer aterrizaje superficial
En la primera iteración basta con:
- título del módulo actual
- subtítulo pequeño
- usuario demo activo

No hace falta todavía:
- notificaciones reales
- reloj vivo
- menús complejos

---

## 29. Aterrizaje superficial de `ModuleScaffold`

## Objetivo
Crear una estructura repetible para los módulos con muy poco esfuerzo manual.

## Archivos mínimos implicados
```text
shared/layout/
├─ ModuleScaffold.java
├─ SplitViewFactory.java
└─ FormSectionFactory.java
```

## Qué debe resolver `ModuleScaffold`
Debe permitir construir un módulo con una receta repetible:
- encabezado superior
- franja de filtros
- panel principal con tabla o contenido izquierdo
- panel derecho resumen
- pie opcional con paginación

## Firma conceptual deseable
No hace falta fijar código todavía, pero conceptualmente el scaffold debe poder recibir:
- título
- subtítulo
- barra de acciones
- barra de filtros
- panel izquierdo
- panel derecho
- pie inferior

## Ventaja clave
Esto reduce muchísimo la carga de implementación porque Recepción, Diagnóstico, Reparaciones y Entrega comparten prácticamente la misma anatomía base.

---

## 30. Aterrizaje superficial de Recepción técnica

## Objetivo
Levantar el primer módulo real del flujo técnico con datos visibles, tabla fuerte y panel derecho funcional.

## Archivos mínimos implicados
```text
modules/recepcion/
├─ RecepcionView.java
├─ RecepcionController.java
├─ RecepcionState.java
├─ RecepcionFilters.java
├─ model/
│  ├─ RecepcionRowModel.java
│  └─ RecepcionDetailModel.java
├─ form/
│  ├─ RecepcionFormView.java
│  └─ RecepcionFormData.java
├─ summary/
│  └─ RecepcionSummaryPane.java
└─ section/
   ├─ RecepcionHeaderSection.java
   ├─ RecepcionTableSection.java
   └─ RecepcionFiltersSection.java
service/repair/
└─ IntakeService.java
seed/catalog/
└─ SeedReceptionCases.java
```

## Qué debe existir en la versión superficial
- encabezado del módulo
- filtros básicos visibles
- `TableView` principal con seeds
- selección de fila
- panel derecho con resumen
- botones visuales de acción
- formulario esqueleto no necesariamente completo

## Qué no hace falta todavía
- validación de formularios real
- transiciones complejas de estado
- relación completa con todos los módulos

## Flujo mínimo esperado
1. el usuario entra a Recepción técnica
2. ve tabla con ingresos seed
3. selecciona una fila
4. el panel derecho cambia
5. un botón puede abrir pseudo-formulario o cambiar estado visual

---

## 31. Aterrizaje superficial de Diagnóstico

## Objetivo
Montar la segunda estación del flujo técnico usando la misma base del módulo anterior.

## Archivos mínimos implicados
```text
modules/diagnostico/
├─ DiagnosticoView.java
├─ DiagnosticoController.java
├─ DiagnosticoState.java
├─ DiagnosticoFilters.java
├─ model/
│  ├─ DiagnosticoRowModel.java
│  └─ DiagnosticoDetailModel.java
├─ form/
│  ├─ DiagnosticoFormView.java
│  └─ DiagnosticoFormData.java
├─ summary/
│  └─ DiagnosticoSummaryPane.java
└─ section/
   ├─ DiagnosticoHeaderSection.java
   ├─ DiagnosticoTableSection.java
   └─ DiagnosticoFiltersSection.java
service/repair/
└─ DiagnosisService.java
seed/catalog/
└─ SeedDiagnosisCases.java
```

## Qué debe existir en la versión superficial
- tabla de diagnósticos con estados seed
- filtros de estado, prioridad y técnico
- panel derecho con resumen del caso
- acciones rápidas visuales
- estructura de formulario visible

## Regla importante
Diagnóstico ya debe sentirse diferente de Recepción por el tipo de datos, aunque comparta el mismo esqueleto visual.

---

## 32. Aterrizaje superficial de Reparaciones

## Objetivo
Montar el módulo donde el caso ya se ve como trabajo técnico real.

## Archivos mínimos implicados
```text
modules/reparaciones/
├─ ReparacionesView.java
├─ ReparacionesController.java
├─ ReparacionesState.java
├─ ReparacionesFilters.java
├─ model/
│  ├─ ReparacionesRowModel.java
│  └─ ReparacionesDetailModel.java
├─ form/
│  ├─ ReparacionesFormView.java
│  └─ ReparacionesFormData.java
├─ summary/
│  └─ ReparacionesSummaryPane.java
└─ section/
   ├─ ReparacionesHeaderSection.java
   ├─ ReparacionesTableSection.java
   └─ ReparacionesFiltersSection.java
service/repair/
└─ RepairCaseService.java
seed/catalog/
└─ SeedRepairCases.java
```

## Qué debe existir en la versión superficial
- tabla con reparaciones activas
- seeds de técnicos, estados y piezas
- panel derecho con intervención, piezas, pruebas y siguiente paso
- botones rápidos visibles
- formulario esqueleto por bloques

## Regla importante
Aunque sea superficial, Reparaciones debe transmitir carga técnica real. No puede verse como una simple copia de Diagnóstico.

---

## 33. Aterrizaje superficial de Entrega

## Objetivo
Cerrar la historia del flujo técnico inicial y dejar claro que el sistema también gobierna la salida del equipo.

## Archivos mínimos implicados
```text
modules/entrega/
├─ EntregaView.java
├─ EntregaController.java
├─ EntregaState.java
├─ EntregaFilters.java
├─ model/
│  ├─ EntregaRowModel.java
│  └─ EntregaDetailModel.java
├─ form/
│  ├─ EntregaFormView.java
│  └─ EntregaFormData.java
├─ summary/
│  └─ EntregaSummaryPane.java
└─ section/
   ├─ EntregaHeaderSection.java
   ├─ EntregaTableSection.java
   └─ EntregaFiltersSection.java
service/repair/
└─ DeliveryService.java
seed/catalog/
└─ SeedDeliveryCases.java
```

## Qué debe existir en la versión superficial
- tabla con casos listos, notificados, bloqueados o entregados
- panel derecho con validación final, saldo y siguiente paso
- botones rápidos visibles
- formulario superficial de entrega

## Regla importante
Entrega debe verse claramente como cierre operativo del caso, no como una segunda caja ni como una simple tabla final.

---

## 34. Relación mínima entre estos cuatro módulos en la etapa superficial

Aunque todavía no se implementen flujos reales entre ellos, sí conviene que exista una continuidad narrativa en los seeds.

## Reglas mínimas de narrativa entre seeds
- casos de Recepción deben aparecer de forma coherente en Diagnóstico
- algunos casos de Diagnóstico deben aparecer luego en Reparaciones
- algunos casos de Reparaciones deben existir luego en Entrega
- referencias como `DG`, `RP`, `ET` deben mantenerse consistentes

## Resultado esperado
Aunque todo esté en memoria y sea fake, el usuario debe sentir que está viendo distintas etapas del mismo universo de trabajo.

---

## 35. Primera iteración real recomendada por archivo

## Orden sano de construcción

### Paso 1
- `AppDemoApp`
- `AppLauncher`
- `AppShell`
- `NavigationService`
- `AppRoutes`

### Paso 2
- `SideBar`
- `TopBar`
- `ModuleRegistry`
- `ModuleScaffold`

### Paso 3
- `SeedRegistry`
- `DemoDataInitializer`
- `ServiceRegistry`
- servicios mínimos del flujo técnico

### Paso 4
- `RecepcionView`
- `DiagnosticoView`
- `ReparacionesView`
- `EntregaView`

### Paso 5
- summary panes
- filters
- row models
- states

### Paso 6
- formularios superficiales
- acciones visibles
- refinamiento visual

---

## 36. Qué se debe posponer dentro de esta tanda

Para no romper la arquitectura ni gastar contexto demasiado pronto, se debe posponer:

- persistencia real
- validación profunda de formularios
- actividad real entre módulos
- permisos reales por usuario
- exportaciones reales
- reportes reales
- sincronización entre tablas complejas
- popup managers sofisticados

---

## 37. Criterio de éxito de la tanda 1

La tanda 1 estará bien resuelta si se cumple esto:

- la app abre con shell estable
- el sidebar navega sin romper el center
- el top bar cambia de forma coherente
- los cuatro módulos técnicos cargan
- cada módulo muestra tabla, filtros y panel derecho
- los seeds se sienten parte del mismo universo
- el proyecto ya tiene una estructura lo bastante limpia para seguir con la tanda 2

---

## 38. Qué pedir después de esta tanda

Cuando esta tanda ya esté aterrizada en lienzos de implementación, lo más sano será pedir después:

- el lienzo de implementación superficial del Shell principal
- el lienzo de implementación superficial del Sidebar
- el lienzo de implementación superficial del Top bar
- el lienzo de implementación superficial del ModuleScaffold
- el lienzo de implementación superficial de Recepción técnica
- el lienzo de implementación superficial de Diagnóstico
- el lienzo de implementación superficial de Reparaciones
- el lienzo de implementación superficial de Entrega

Y luego iterarlos en nuevas tandas para pulirlos.

