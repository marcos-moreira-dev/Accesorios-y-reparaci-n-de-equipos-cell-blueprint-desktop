# Lienzo del módulo Reportes para AppDemo en JavaFX

## 1. Identidad del módulo

### Nombre oficial del módulo en el menú
**Reportes**

### Texto visible del botón del sidebar
**Reportes**

### Tooltip del botón del sidebar
**Consultar indicadores del negocio, reportes técnicos, ventas, caja, inventario y desempeño general de AppDemo**

### Ícono conceptual
Gráfico, tablero ejecutivo, informe o panel de indicadores.

### Título visible en pantalla
**Reportes**

### Subtítulo visible en pantalla
**Indicadores del taller, ventas, caja, inventario, clientes y lectura ejecutiva del negocio**

### Tipo de módulo
Módulo ejecutivo-operativo de lectura y análisis.

### Objetivo del módulo
Permitir que AppDemo visualice en una sola área el estado general del negocio, resumiendo la operación técnica, el rendimiento comercial, la situación de caja, el estado del inventario y el comportamiento de clientes, con filtros simples y lectura rápida.

---

## 2. Rol del módulo dentro de la arquitectura GUI

Reportes no debe sentirse como una pantalla contable pesada ni como un exportador frío de tablas. Debe verse como el panel que demuestra que el sistema entiende el negocio completo.

### Regla arquitectónica principal
Cuando el usuario entre al módulo Reportes, la región central principal del sistema debe reemplazarse por una vista completa llamada conceptualmente:
**ReportesView**

### Filosofía de diseño
Este módulo debe transmitir:
- visión global del negocio
- lectura rápida de indicadores
- capacidad de detectar problemas
- conexión entre lo técnico y lo comercial
- madurez administrativa del sistema

### Qué no debe hacer
- no debe reemplazar los módulos operativos
- no debe sentirse como contabilidad formal avanzada
- no debe convertirse en una pantalla saturada de gráficos innecesarios

---

## 3. Estructura general del módulo

## Contenedor raíz recomendado
**BorderPane**

### Distribución general
- `top`: encabezado del módulo + filtros principales + acciones globales
- `center`: contenido principal desplazable de reportes
- `left`: no aplica dentro del módulo
- `right`: no usar región externa fija en esta primera versión
- `bottom`: no usar barra adicional en esta primera versión

### Decisión oficial
El módulo debe usar un **BorderPane** como raíz y un **ScrollPane** en la región `center`, porque su lectura debe ser vertical, ejecutiva y por bloques.

---

## 4. Encabezado del módulo

## Contenedor recomendado
**VBox** en la región `top` del `BorderPane` raíz.

### Estructura interna del encabezado
1. franja superior con título y acciones globales
2. franja inferior con filtros de lectura

---

## 5. Franja superior del encabezado

## Contenedor recomendado
**HBox**

### Zona izquierda
Un **VBox** con:
- `Label` principal: **Reportes**
- `Label` secundaria: **Indicadores del taller, ventas, caja, inventario, clientes y lectura ejecutiva del negocio**

### Zona derecha
Un **HBox** con:
- `Button` secundario: **Actualizar reportes**
- `Button` secundario: **Exportar vista**
- `Button` principal: **Restablecer tablero**

## Controles exactos

### Label principal
- Control: `Label`
- Texto exacto: **Reportes**

### Label secundaria
- Control: `Label`
- Texto exacto: **Indicadores del taller, ventas, caja, inventario, clientes y lectura ejecutiva del negocio**

### Botón secundario 1
- Control: `Button`
- Texto exacto: **Actualizar reportes**
- Tooltip: **Recargar todos los indicadores y tablas visibles en el módulo Reportes**

### Botón secundario 2
- Control: `Button`
- Texto exacto: **Exportar vista**
- Tooltip: **Exportar el reporte actualmente visible según filtros y contexto**

### Botón principal
- Control: `Button`
- Texto exacto: **Restablecer tablero**
- Tooltip: **Volver a la vista ejecutiva por defecto del módulo Reportes**

---

## 6. Franja inferior del encabezado: filtros principales

## Contenedor recomendado
**FlowPane**

## Función
Permitir leer el estado del negocio por periodo, sucursal, técnico o área principal, sin volver el módulo complejo.

## Controles recomendados

### Filtro de periodo
- Control: `ComboBox<String>`
- Label asociado: **Periodo**
- Valores seed:
  - **Hoy**
  - **Esta semana**
  - **Este mes**
  - **Últimos 30 días**
- Tooltip: **Cambiar el periodo de lectura general del tablero**

### Filtro de sucursal
- Control: `ComboBox<String>`
- Label asociado: **Sucursal**
- Valores seed:
  - **Todas**
  - **Matriz Centro**
  - **Norte Mall**
  - **Sur Express**
- Tooltip: **Filtrar los reportes por sucursal o punto de atención**

### Filtro de técnico
- Control: `ComboBox<String>`
- Label asociado: **Técnico**
- Valores seed:
  - **Todos**
  - **Técnico Rivera**
  - **Laura Gómez**
  - **Carlos Mendoza**
  - **Ana Vera**
- Tooltip: **Filtrar la lectura técnica por responsable o técnico asignado**

### Filtro de área
- Control: `ComboBox<String>`
- Label asociado: **Área**
- Valores seed:
  - **Vista general**
  - **Taller técnico**
  - **Ventas**
  - **Caja**
  - **Inventario**
  - **Clientes**
- Tooltip: **Cambiar el foco principal del tablero ejecutivo**

### Rango de fechas
- Control: `DatePicker`
- Label asociado: **Desde**
- Tooltip: **Definir la fecha inicial del análisis**

- Control: `DatePicker`
- Label asociado: **Hasta**
- Tooltip: **Definir la fecha final del análisis**

### Opción rápida
- Control: `CheckBox`
- Texto exacto: **Solo alertas críticas**
- Tooltip: **Mostrar solo métricas y bloques que representan problemas u oportunidades inmediatas**

### Botón limpiar
- Control: `Button`
- Texto exacto: **Limpiar filtros**
- Tooltip: **Restablecer todos los filtros del módulo Reportes**

---

## 7. Región central del módulo

## Contenedor recomendado
**ScrollPane** en la región `center` del `BorderPane` raíz.

### Contenido interno del `ScrollPane`
Un **VBox** llamado conceptualmente `reportesContentBox`.

### Razón de esta decisión
El módulo Reportes debe leerse por bloques verticales, no como una ficha lateral única. La pantalla necesita respirar y permitir recorrer indicadores, resúmenes y tablas sin rigidez.

---

## 8. Estructura interna de `reportesContentBox`

El `VBox` interno debe contener estos bloques principales, en este orden:

1. franja de KPI ejecutivos
2. bloque de resumen técnico
3. bloque de resumen comercial y caja
4. bloque de inventario y repuestos
5. bloque de clientes y actividad relacional
6. bloque final de acciones y exportación

---

## 9. Franja de KPI ejecutivos

## Contenedor recomendado
**FlowPane**

### Función
Dar una lectura inmediata de la salud del negocio.

### KPI oficiales sugeridos
- Ingresos del día
- Equipos en proceso
- Listos para entregar
- Cobros del día
- Ventas rápidas del día
- Repuestos bajo stock
- Casos bloqueados
- Técnico con mayor carga

### Componentes JavaFX sugeridos
Cada KPI puede resolverse con:
- `VBox` para una tarjeta simple
- `Label` para título
- `Label` para valor grande
- `Label` para contexto corto

### Seeds sugeridos
- Ingresos del día: **12**
- Equipos en proceso: **7**
- Listos para entregar: **4**
- Cobros del día: **$ 243.00**
- Ventas rápidas del día: **$ 51.50**
- Repuestos bajo stock: **3**
- Casos bloqueados: **2**
- Técnico con mayor carga: **Técnico Rivera**

### Regla visual
Los KPI deben ser claros, administrativos y sobrios. No deben parecer tarjetas decorativas vacías.

---

## 10. Bloque de resumen técnico

## Contenedor recomendado
**BorderPane** o `VBox`

### Encabezado
- `Label`: **Resumen técnico**
- `Button`: **Abrir taller técnico**

### Contenido principal
Una `TableView` corta o un bloque de lectura con filas resumen.

### Columnas sugeridas
- Métrica
- Valor
- Observación

### Seeds oficiales
1. Casos abiertos | 9 | Incluye diagnósticos y reparaciones en proceso
2. Casos cerrados | 6 | Entregados en el periodo visible
3. Tiempo promedio de resolución | 2.3 días | Ligero aumento frente a la semana anterior
4. Casos bloqueados | 2 | Uno por repuesto y uno por saldo
5. Técnico más cargado | Técnico Rivera | Mayor número de trabajos activos

### Tooltip del bloque
**Resumen ejecutivo del comportamiento técnico del taller según el periodo seleccionado**

---

## 11. Bloque de resumen comercial y caja

## Contenedor recomendado
**SplitPane** horizontal

### Distribución
- panel izquierdo: ventas rápidas
- panel derecho: caja y cobros

### Proporción sugerida
- izquierda: 50%
- derecha: 50%

---

## 12. Panel izquierdo: resumen comercial

## Contenedor recomendado
**BorderPane**

### Encabezado
- `Label`: **Resumen comercial**
- `Button`: **Abrir ventas**

### Contenido sugerido
`TableView` o lista de métricas cortas.

### Seeds oficiales
1. Ventas rápidas del día | $ 51.50 | 7 ventas cerradas
2. Producto más vendido | Mica templada iPhone 11 | Alta rotación
3. Ticket comercial promedio | $ 7.35 | Venta rápida simple
4. Ventas ligadas a casos | 3 | Upsell en entregas

---

## 13. Panel derecho: resumen de caja

## Contenedor recomendado
**BorderPane**

### Encabezado
- `Label`: **Resumen de caja**
- `Button`: **Abrir caja**

### Contenido sugerido
`TableView` o lista de métricas cortas.

### Seeds oficiales
1. Cobros del día | $ 243.00 | Incluye anticipos y saldos
2. Saldos pendientes | $ 58.00 | Casos que bloquean entrega
3. Anticipos recibidos | $ 40.00 | Ingresos técnicos parciales
4. Cierres diarios completos | 1 | Sin diferencias visibles

---

## 14. Bloque de inventario y repuestos

## Contenedor recomendado
**SplitPane** horizontal

### Distribución
- panel izquierdo: inventario comercial
- panel derecho: repuestos técnicos

---

## 15. Panel izquierdo: inventario comercial

## Contenedor recomendado
**VBox**

### Título
- `Label`: **Inventario comercial**

### Seeds sugeridos
- Productos con bajo stock: **3**
- Accesorio con mayor rotación: **Cable USB-C**
- Producto agotado: **Cargador 20W**
- Reposición recomendada: **Sí**

### Botón sugerido
- `Button`: **Abrir inventario**

---

## 16. Panel derecho: repuestos técnicos

## Contenedor recomendado
**VBox**

### Título
- `Label`: **Repuestos técnicos**

### Seeds sugeridos
- Piezas solicitadas: **2**
- Piezas reservadas: **3**
- Piezas usadas en el periodo: **4**
- Caso bloqueado por pieza: **1**

### Botón sugerido
- `Button`: **Abrir repuestos**

---

## 17. Bloque de clientes y actividad relacional

## Contenedor recomendado
**BorderPane** o `VBox`

### Título
- `Label`: **Clientes y relación activa**

### Contenido sugerido
`TableView` pequeña con lectura resumida.

### Columnas sugeridas
- Cliente
- Situación
- Última actividad
- Acción sugerida

### Seeds oficiales
1. Carlos Mendoza | Con saldo pendiente | Entrega bloqueada | Cobrar y confirmar retiro
2. Sofía Ramírez | Activo | Reparación en curso | Continuar seguimiento técnico
3. Diana Vélez | Pendiente de retiro | Equipo listo | Reenviar recordatorio
4. Ana Vera | Con caso abierto | Diagnóstico activo | Esperar decisión técnica

### Regla visual
Este bloque debe mostrar que el sistema también entiende relaciones, no solo objetos y cifras.

---

## 18. Bloque final de acciones y exportación

## Contenedor recomendado
**HBox** o `FlowPane`

### Botones oficiales
- `Button`: **Abrir reporte técnico**
- `Button`: **Abrir reporte comercial**
- `Button`: **Abrir caja**
- `Button`: **Abrir inventario**
- `Button`: **Exportar vista**
- `Button`: **Restablecer filtros**

### Tooltips
- Abrir reporte técnico: **Llevar el foco del tablero a la lectura técnica del taller**
- Abrir reporte comercial: **Llevar el foco del tablero a ventas y comportamiento comercial**
- Abrir caja: **Abrir el módulo Caja con el resumen económico actual**
- Abrir inventario: **Abrir el módulo Inventario con el contexto actual del reporte**
- Exportar vista: **Exportar el tablero visible según filtros y periodo**
- Restablecer filtros: **Volver a la vista ejecutiva por defecto del módulo**

---

## 19. Panel lateral ejecutivo opcional

Aunque el módulo es más vertical que los demás, puede existir un bloque lateral o superior dentro del contenido con lectura ejecutiva rápida.

## Contenedor recomendado
**VBox** integrado en la parte alta de `reportesContentBox`

### Campos visibles sugeridos
- Periodo activo
- Sucursal activa
- Alerta principal
- Técnico con más carga
- Acción recomendada del día

### Seeds sugeridos
- Periodo activo: **Hoy**
- Sucursal activa: **Matriz Centro**
- Alerta principal: **2 casos bloqueados por saldo o repuesto**
- Técnico con más carga: **Técnico Rivera**
- Acción recomendada del día: **Cerrar entregas listas antes de fin de jornada**

---

## 20. Submódulos conceptuales oficiales dentro del módulo Reportes

Aunque visualmente viva como un solo módulo, sus áreas conceptuales oficiales son estas:
- Dashboard ejecutivo
- Reporte técnico
- Reporte comercial
- Reporte de caja
- Reporte de inventario y repuestos
- Reporte de clientes
- Filtros y exportación

---

## 21. Controles JavaFX oficiales recomendados

Lista oficial mínima recomendada:
- `BorderPane`
- `VBox`
- `HBox`
- `FlowPane`
- `ScrollPane`
- `GridPane`
- `TableView`
- `TableColumn`
- `Label`
- `ComboBox`
- `DatePicker`
- `CheckBox`
- `Button`
- `Separator`
- `Region`

## Regla importante
Evitar `TabPane` en esta primera versión. La lectura debe ser ejecutiva, vertical y muy clara.

---

## 22. Textos oficiales del módulo Reportes

### Labels y títulos
- Reportes
- Indicadores del taller, ventas, caja, inventario, clientes y lectura ejecutiva del negocio
- Periodo
- Sucursal
- Técnico
- Área
- Desde
- Hasta
- Solo alertas críticas
- Resumen técnico
- Resumen comercial
- Resumen de caja
- Inventario comercial
- Repuestos técnicos
- Clientes y relación activa
- Métrica
- Valor
- Observación
- Acción recomendada del día
- Periodo activo
- Alerta principal
- Técnico con más carga

### Botones
- Actualizar reportes
- Exportar vista
- Restablecer tablero
- Limpiar filtros
- Abrir taller técnico
- Abrir ventas
- Abrir caja
- Abrir inventario
- Abrir repuestos
- Abrir reporte técnico
- Abrir reporte comercial
- Restablecer filtros

---

## 23. Reglas visuales específicas del módulo Reportes

- la franja de KPI debe ser la pieza más visible del módulo
- los bloques técnicos, comerciales y económicos deben diferenciarse con claridad
- no meter demasiadas tablas largas; el módulo debe resumir, no reemplazar los operativos
- la lectura debe sentirse ejecutiva, rápida y útil
- las alertas críticas deben resaltar sin volver caótica la pantalla
- la prioridad visual debe estar en el entendimiento del negocio y no en decoración
- no abusar de paneles redondeados ni tarjetas infantiles
- el módulo debe sentirse serio, convincente y muy vendible frente al cliente

---

## 24. Relación del módulo Reportes con otros módulos

Reportes debe conectarse conceptualmente con:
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

Su trabajo es reunir la operación de AppDemo en una lectura ejecutiva que ayude a entender el negocio completo.

---

## 25. Decisión escrita en piedra

El módulo Reportes de AppDemo debe construirse como una vista ejecutiva con `BorderPane` raíz, encabezado superior en `VBox`, filtros en `FlowPane` y un `ScrollPane` central con un `VBox` interno que contenga KPI en `FlowPane`, tablas resumen en `TableView` y bloques de lectura gerencial organizados verticalmente.

---

## 26. Cierre

Este módulo debe transmitir que AppDemo no solo registra operaciones aisladas. El sistema puede resumir cómo va el taller, cuánto se vende, cuánto se cobra, qué se atrasa y qué piezas se están agotando, todo dentro de una aplicación desktop ordenada y autocontenida.