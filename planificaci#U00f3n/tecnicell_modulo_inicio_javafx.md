# Lienzo del módulo Inicio para AppDemo en JavaFX

## 1. Identidad del módulo

### Nombre oficial del módulo en el menú
**Inicio**

### Texto visible del botón del sidebar
**Inicio**

### Tooltip del botón del sidebar
**Consultar el resumen operativo, técnico y comercial del día en AppDemo**

### Ícono conceptual
Casa, panel principal o tablero operativo.

### Título visible en pantalla
**Inicio**

### Subtítulo visible en pantalla
**Resumen del trabajo técnico, alertas, ventas rápidas y actividad general del día**

### Tipo de módulo
Módulo de lectura operativa y comercial.

### Objetivo del módulo
Permitir que la persona que abre el sistema entienda en pocos segundos qué está pasando en AppDemo: cuántos equipos entraron, qué trabajos están activos, qué alertas requieren atención, qué ventas se hicieron y qué cobros o entregas siguen pendientes.

---

## 2. Rol del módulo dentro de la arquitectura GUI

Inicio no debe sentirse como una portada decorativa ni como un dashboard exagerado. Debe verse como la **cabina de control diaria** del negocio.

### Regla arquitectónica principal
Cuando el usuario entre al módulo Inicio, la región central principal del sistema debe reemplazarse por una vista completa llamada conceptualmente:
**InicioView**

### Filosofía de diseño
Inicio debe priorizar:
- lectura rápida
- alertas visibles
- estado del flujo técnico
- apoyo comercial secundario

### Qué no debe hacer
- no debe convertirse en un módulo de edición profunda
- no debe tener formularios grandes
- no debe esconder información importante dentro de pestañas innecesarias

---

## 3. Estructura general del módulo Inicio

## Contenedor raíz recomendado
**BorderPane**

### Distribución general
- `top`: encabezado del módulo + filtros ligeros
- `center`: contenido principal desplazable
- `left`: no aplica dentro del módulo
- `right`: no usar una región global separada en esta primera versión
- `bottom`: no usar una barra adicional del módulo

### Decisión oficial
El módulo Inicio debe usar un **BorderPane** como contenedor raíz y un **ScrollPane** en el centro para permitir que el contenido respire verticalmente.

---

## 4. Encabezado del módulo

## Contenedor recomendado
**VBox** en la región `top` del `BorderPane` raíz.

### Estructura interna del encabezado
1. franja superior con título y acciones rápidas
2. franja inferior con filtros ligeros

---

## 5. Franja superior del encabezado

## Contenedor recomendado
**HBox**

### Zona izquierda
Un **VBox** con:
- `Label` principal: **Inicio**
- `Label` secundaria: **Resumen del trabajo técnico, alertas, ventas rápidas y actividad general del día**

### Zona derecha
Un **HBox** con:
- `Button` secundario: **Actualizar panel**
- `Button` secundario: **Restablecer vista**

## Controles exactos

### Label principal
- Control: `Label`
- Texto exacto: **Inicio**

### Label secundaria
- Control: `Label`
- Texto exacto: **Resumen del trabajo técnico, alertas, ventas rápidas y actividad general del día**

### Botón secundario 1
- Control: `Button`
- Texto exacto: **Actualizar panel**
- Tooltip: **Recargar los datos visibles del módulo Inicio**

### Botón secundario 2
- Control: `Button`
- Texto exacto: **Restablecer vista**
- Tooltip: **Volver al estado inicial del panel principal**

---

## 6. Franja inferior del encabezado: filtros ligeros

## Contenedor recomendado
**HBox** o `FlowPane`. Se recomienda **HBox** mientras el número de filtros se mantenga pequeño.

## Función
Permitir cambiar contexto del resumen sin convertir Inicio en una pantalla pesada.

## Controles recomendados

### Label de filtro
- Control: `Label`
- Texto exacto: **Sucursal**

### Selector de sucursal
- Control: `ComboBox<String>`
- Valores seed:
  - **Todas**
  - **Matriz Centro**
  - **Norte Mall**
  - **Sur Express**
- Tooltip: **Filtrar el resumen del panel principal por sucursal**

### Label de fecha
- Control: `Label`
- Texto exacto: **Fecha**

### Selector de fecha
- Control: `DatePicker`
- Tooltip: **Consultar el estado general del sistema en una fecha concreta**

### CheckBox opcional
- Control: `CheckBox`
- Texto exacto: **Solo alertas críticas**
- Tooltip: **Mostrar solo información prioritaria dentro del resumen operativo**

---

## 7. Región central del módulo

## Contenedor recomendado
**ScrollPane** en la región `center` del `BorderPane` raíz.

### Contenido interno del `ScrollPane`
Un **VBox** llamado conceptualmente `inicioContentBox`.

### Razón de esta decisión
Inicio necesita varios bloques apilados verticalmente y no conviene forzar todo en una sola altura fija.

---

## 8. Estructura interna de `inicioContentBox`

El `VBox` interno debe contener estos bloques principales, en este orden:

1. franja de KPI
2. bloque central de operación del día
3. bloque comercial y caja
4. bloque técnico de inventario y repuestos
5. bloque final de actividad reciente

---

## 9. Franja de KPI superiores

## Contenedor recomendado
**FlowPane**

### Función
Dar lectura inmediata del estado del negocio.

### KPI oficiales sugeridos
- Equipos recibidos hoy
- En diagnóstico
- En reparación
- Listos para entregar
- Ventas del día
- Cobros del día

### Componentes JavaFX sugeridos
Cada KPI puede resolverse con:
- `VBox` para una tarjeta simple
- `Label` para título
- `Label` para valor grande
- `Label` para contexto corto

### Seeds sugeridos
- Equipos recibidos hoy: **12**
- En diagnóstico: **5**
- En reparación: **7**
- Listos para entregar: **4**
- Ventas del día: **$ 186.50**
- Cobros del día: **$ 243.00**

### Regla visual
No abusar de tarjetas exageradamente decorativas. Deben sentirse administrativas, no promocionales.

---

## 10. Bloque central de operación del día

## Contenedor recomendado
**SplitPane** horizontal

### Distribución
- panel izquierdo ancho: trabajos activos
- panel derecho estrecho: alertas y notificaciones operativas

### Proporción sugerida
- izquierda: 65%
- derecha: 35%

---

## 11. Panel izquierdo del bloque central: trabajos activos

## Contenedor recomendado
**BorderPane**

### Encabezado del panel
Un `HBox` con:
- `Label`: **Trabajos activos**
- `Button`: **Abrir recepción técnica**

### Región central
`TableView` principal de casos activos.

### Columnas oficiales
- Caso
- Cliente
- Equipo
- Estado
- Técnico
- Fecha promesa

### Seeds oficiales
1. CT-001 | Sofía Ramírez | iPhone 11 | En diagnóstico | Técnico Rivera | 18/04/2026
2. CT-002 | Carlos Mendoza | Samsung A54 | En reparación | Laura Gómez | 17/04/2026
3. CT-003 | Diana Vélez | Redmi Note 12 | Esperando repuesto | Técnico Rivera | 19/04/2026
4. CT-004 | Ana Vera | iPad 9 | Listo para entregar | Carlos Mendoza | 16/04/2026

### Tooltip de la tabla
**Casos técnicos activos que requieren seguimiento o lectura rápida**

### Pie del panel
Un `HBox` con:
- `Label`: **Mostrando 4 de 12 trabajos activos**
- `Button`: **Ver todos**

### Regla visual
Esta tabla debe ser la pieza dominante del módulo Inicio.

---

## 12. Panel derecho del bloque central: alertas y notificaciones operativas

## Contenedor recomendado
**VBox**

### Subbloques internos
1. Alertas críticas
2. Notificaciones recientes

---

## 13. Subbloque: Alertas críticas

## Contenedor recomendado
**VBox**

### Título
- `Label`: **Alertas críticas**

### Lista de alertas
Puede resolverse con:
- varios `HBox` o `VBox` cortos
- o un `ListView` simple si luego se desea

### Seeds sugeridos
- **2 equipos esperan aprobación del cliente**
- **1 trabajo externo excedió fecha estimada**
- **3 repuestos están en nivel crítico**
- **1 equipo está listo pero mantiene saldo pendiente**

### Botón sugerido
- `Button`: **Abrir notificaciones**

---

## 14. Subbloque: Notificaciones recientes

## Contenedor recomendado
**VBox**

### Título
- `Label`: **Notificaciones recientes**

### Seeds sugeridos
- **Sofía Ramírez fue notificada: diagnóstico listo**
- **Ana Vera fue notificada: equipo listo para retirar**
- **Carlos Mendoza sin respuesta: saldo pendiente**

### Botón sugerido
- `Button`: **Ver historial**

---

## 15. Bloque comercial y caja

## Contenedor recomendado
**SplitPane** horizontal

### Distribución
- panel izquierdo: ventas rápidas
- panel derecho: caja del día

---

## 16. Panel izquierdo del bloque comercial: ventas rápidas

## Contenedor recomendado
**BorderPane**

### Encabezado
- `Label`: **Ventas rápidas del día**
- `Button`: **Abrir venta rápida**

### Región central
`TableView` o lista simple de últimas ventas.

### Columnas sugeridas
- Venta
- Producto
- Cliente
- Total
- Estado

### Seeds oficiales
1. VT-001 | Mica templada | Cliente ocasional | $ 8.00 | Cobrada
2. VT-002 | Cable USB-C | Sofía Ramírez | $ 6.50 | Cobrada
3. VT-003 | Audífonos Bluetooth | Carlos Mendoza | $ 25.00 | Parcial

---

## 17. Panel derecho del bloque comercial: caja del día

## Contenedor recomendado
**VBox**

### Título
- `Label`: **Caja del día**

### Campos visibles
- Cobrado hoy
- Abonos
- Saldos pendientes
- Último movimiento

### Seeds sugeridos
- Cobrado hoy: **$ 243.00**
- Abonos: **$ 40.00**
- Saldos pendientes: **$ 58.00**
- Último movimiento: **Cobro parcial de reparación CT-002**

### Botón sugerido
- `Button`: **Abrir caja**

---

## 18. Bloque técnico de inventario y repuestos

## Contenedor recomendado
**SplitPane** horizontal

### Distribución
- panel izquierdo: repuestos críticos
- panel derecho: accesorios con bajo stock

---

## 19. Panel izquierdo: repuestos críticos

## Contenedor recomendado
**VBox**

### Título
- `Label`: **Repuestos críticos**

### Seeds sugeridos
- **Pantalla Samsung A54 · stock 1**
- **Batería iPhone 11 · stock 0**
- **Puerto USB-C genérico · stock 1**

### Botón sugerido
- `Button`: **Abrir repuestos**

---

## 20. Panel derecho: accesorios con bajo stock

## Contenedor recomendado
**VBox**

### Título
- `Label`: **Accesorios con bajo stock**

### Seeds sugeridos
- **Mica iPhone 11 · stock 2**
- **Cable Lightning · stock 1**
- **Adaptador 20W · stock 1**

### Botón sugerido
- `Button`: **Abrir inventario**

---

## 21. Bloque final: actividad reciente

## Contenedor recomendado
**BorderPane** o `VBox`

### Título
- `Label`: **Actividad reciente**

### Región central
`TableView` pequeña o lista de eventos recientes.

### Columnas sugeridas
- Hora
- Evento
- Responsable
- Módulo

### Seeds oficiales
1. 10:45 | Caso CT-004 marcado como listo | Carlos Mendoza | Entrega
2. 10:32 | Cobro parcial registrado en CT-002 | Caja Matriz | Caja
3. 10:18 | Notificación enviada a Sofía Ramírez | Ana Vera | Notificaciones
4. 09:54 | Repuesto reservado para CT-003 | Técnico Rivera | Repuestos

### Regla visual
Este bloque debe sentirse como bitácora ligera, no como auditoría pesada.

---

## 22. Controles JavaFX oficiales del módulo Inicio

Lista oficial recomendada:
- `BorderPane`
- `VBox`
- `HBox`
- `FlowPane`
- `SplitPane`
- `ScrollPane`
- `Label`
- `Button`
- `ComboBox`
- `DatePicker`
- `CheckBox`
- `TableView`
- `TableColumn`
- `Separator`
- `Region`

## Regla importante
No usar `TabPane`, `Accordion` o composiciones raras en esta primera versión del módulo Inicio.

---

## 23. Textos oficiales del módulo Inicio

### Labels y títulos
- Inicio
- Resumen del trabajo técnico, alertas, ventas rápidas y actividad general del día
- Sucursal
- Fecha
- Solo alertas críticas
- Trabajos activos
- Alertas críticas
- Notificaciones recientes
- Ventas rápidas del día
- Caja del día
- Repuestos críticos
- Accesorios con bajo stock
- Actividad reciente

### Botones
- Actualizar panel
- Restablecer vista
- Abrir recepción técnica
- Ver todos
- Abrir notificaciones
- Ver historial
- Abrir venta rápida
- Abrir caja
- Abrir repuestos
- Abrir inventario

---

## 24. Reglas visuales específicas del módulo Inicio

- el módulo debe sentirse como centro de lectura, no de edición
- la tabla de trabajos activos debe ser el bloque dominante
- las alertas deben ser visibles pero no caóticas
- la parte comercial debe estar presente, pero subordinada al flujo técnico
- el contenido debe respirar, no parecer una sola masa compacta
- no abusar de paneles redondeados ni tarjetas infantiles
- el orden y la claridad pesan más que el espectáculo visual

---

## 25. Relación del módulo Inicio con otros módulos

Inicio debe conectarse conceptual y visualmente con:
- Recepción técnica
- Diagnóstico
- Reparaciones
- Entrega
- Notificaciones
- Venta rápida
- Caja
- Repuestos
- Inventario

Su trabajo no es reemplazarlos, sino resumirlos.

---

## 26. Decisión escrita en piedra

El módulo Inicio de AppDemo debe construirse como una vista de lectura operativa y comercial del día, usando un `BorderPane` raíz, un encabezado superior ligero, un `ScrollPane` central y bloques internos compuestos con `FlowPane`, `SplitPane`, `VBox`, `HBox` y una `TableView` principal de trabajos activos.

---

## 27. Cierre

Este módulo debe transmitir que AppDemo no funciona de manera improvisada. Desde la primera pantalla, el usuario debe sentir que el negocio tiene control sobre equipos recibidos, trabajos en curso, alertas, ventas y cobros, todo dentro de una aplicación desktop ordenada y autocontenida.

