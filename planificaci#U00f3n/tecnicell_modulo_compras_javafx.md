# Lienzo del módulo Compras para AppDemo en JavaFX

## 1. Identidad del módulo

### Nombre oficial del módulo en el menú
**Compras**

### Texto visible del botón del sidebar
**Compras**

### Tooltip del botón del sidebar
**Controlar pedidos a proveedores, reposición de stock, recepción parcial o completa y trazabilidad de abastecimiento**

### Ícono conceptual
Orden de compra, carrito de abastecimiento, proveedor o reposición.

### Título visible en pantalla
**Compras**

### Subtítulo visible en pantalla
**Pedidos a proveedores, reposición de stock, recepción de mercadería y seguimiento de abastecimiento**

### Tipo de módulo
Módulo administrativo-operativo de compras y reabastecimiento.

### Objetivo del módulo
Permitir que AppDemo controle con claridad qué ítems necesita comprar, a qué proveedor se le piden, por qué motivo se solicitan, cuál es el estado del pedido, qué cantidad ya fue recibida y qué acciones faltan para completar la reposición del negocio.

---

## 2. Rol del módulo dentro de la arquitectura GUI

Compras no debe sentirse como una simple lista de pendientes ni como una hoja de cálculo de pedidos. Debe verse como el punto donde la necesidad operativa se convierte en una orden clara, trazable y útil para el taller y el mostrador.

### Regla arquitectónica principal
Cuando el usuario entre al módulo Compras, la región central principal del sistema debe reemplazarse por una vista completa llamada conceptualmente:
**ComprasView**

### Filosofía de diseño
Este módulo debe transmitir:
- control del abastecimiento
- claridad entre necesidad y pedido real
- seguimiento de recepción
- conexión con inventario, repuestos y proveedores
- orden administrativo práctico

### Qué no debe hacer
- no debe reemplazar Inventario
- no debe convertirse en contabilidad de compras pesada
- no debe perder el foco del negocio técnico-comercial de AppDemo

---

## 3. Estructura general del módulo

## Contenedor raíz recomendado
**BorderPane**

### Distribución general
- `top`: encabezado del módulo + filtros principales + acciones globales
- `center`: cuerpo principal del módulo
- `left`: no aplica dentro del módulo
- `right`: no usar región externa separada del `BorderPane`; el resumen debe vivir dentro del cuerpo en `SplitPane`
- `bottom`: no usar barra adicional en esta primera versión

### Decisión oficial
El módulo debe usar un **BorderPane** como raíz y organizar su cuerpo principal con un **SplitPane** horizontal.

---

## 4. Encabezado del módulo

## Contenedor recomendado
**VBox** en la región `top` del `BorderPane` raíz.

### Estructura interna del encabezado
1. franja superior con título y acciones globales
2. franja inferior con filtros de consulta

---

## 5. Franja superior del encabezado

## Contenedor recomendado
**HBox**

### Zona izquierda
Un **VBox** con:
- `Label` principal: **Compras**
- `Label` secundaria: **Pedidos a proveedores, reposición de stock, recepción de mercadería y seguimiento de abastecimiento**

### Zona derecha
Un **HBox** con:
- `Button` secundario: **Actualizar compras**
- `Button` secundario: **Exportar pedidos**
- `Button` principal: **Abrir compra**

## Controles exactos

### Label principal
- Control: `Label`
- Texto exacto: **Compras**

### Label secundaria
- Control: `Label`
- Texto exacto: **Pedidos a proveedores, reposición de stock, recepción de mercadería y seguimiento de abastecimiento**

### Botón secundario 1
- Control: `Button`
- Texto exacto: **Actualizar compras**
- Tooltip: **Recargar las órdenes visibles en la bandeja del módulo**

### Botón secundario 2
- Control: `Button`
- Texto exacto: **Exportar pedidos**
- Tooltip: **Exportar la vista visible de compras y recepciones**

### Botón principal
- Control: `Button`
- Texto exacto: **Abrir compra**
- Tooltip: **Abrir la ficha o formulario de la compra seleccionada**

---

## 6. Franja inferior del encabezado: filtros principales

## Contenedor recomendado
**FlowPane**

## Función
Permitir localizar compras activas, pedidos en tránsito, recepciones parciales y necesidades de reposición urgentes.

## Controles recomendados

### Búsqueda principal
- Control: `TextField`
- Label asociado: **Buscar**
- Placeholder exacto: **Compra, proveedor, ítem, motivo o referencia**
- Tooltip: **Buscar compras por referencia, proveedor, ítem, motivo o texto relacionado**

### Filtro de estado
- Control: `ComboBox<String>`
- Label asociado: **Estado**
- Valores seed:
  - **Todos**
  - **Borrador**
  - **Emitida**
  - **En tránsito**
  - **Recibida parcial**
  - **Recibida completa**
  - **Cancelada**
- Tooltip: **Filtrar compras según el estado actual del pedido**

### Filtro de motivo
- Control: `ComboBox<String>`
- Label asociado: **Motivo**
- Valores seed:
  - **Todos**
  - **Reposición comercial**
  - **Repuesto bloqueante**
  - **Stock técnico**
  - **Stock mixto**
  - **Pedido especial**
- Tooltip: **Filtrar compras según la razón principal por la que fueron generadas**

### Filtro de proveedor
- Control: `ComboBox<String>`
- Label asociado: **Proveedor**
- Valores seed:
  - **Todos**
  - **Proveedor USB-C Guayaquil**
  - **Distribuidora Accesorios Centro**
  - **MicroSoldadura Centro**
- Tooltip: **Filtrar compras según el proveedor responsable del abastecimiento**

### Filtro de sucursal
- Control: `ComboBox<String>`
- Label asociado: **Sucursal**
- Valores seed:
  - **Todas**
  - **Matriz Centro**
  - **Norte Mall**
  - **Sur Express**
- Tooltip: **Filtrar compras por sucursal o punto de destino principal**

### Filtro de fecha
- Control: `DatePicker`
- Label asociado: **Fecha**
- Tooltip: **Consultar compras o recepciones en una fecha concreta**

### Opción rápida
- Control: `CheckBox`
- Texto exacto: **Solo pendientes o parciales**
- Tooltip: **Mostrar únicamente pedidos que requieren seguimiento o recepción**

### Botón limpiar
- Control: `Button`
- Texto exacto: **Limpiar filtros**
- Tooltip: **Restablecer la búsqueda y todos los filtros del módulo**

---

## 7. Cuerpo principal del módulo

## Contenedor recomendado
**SplitPane** horizontal en la región `center` del `BorderPane` raíz.

### Distribución principal
- panel izquierdo: bandeja de compras y tabla principal
- panel derecho: resumen persistente de la compra seleccionada

### Proporción sugerida
- panel izquierdo: 68%
- panel derecho: 32%

---

## 8. Panel izquierdo del cuerpo principal

## Contenedor recomendado
**BorderPane**

### Estructura interna
- `top`: resumen ligero de resultados y acciones rápidas
- `center`: `TableView` principal de compras
- `bottom`: pie de paginación y resumen de cantidad

---

## 9. Franja superior del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos recomendados
- `Label`: **Bandeja de compras activas**
- `Label`: **8 compras visibles**
- `Region` expansora para empujar acciones a la derecha
- `Button`: **Abrir ficha de compra**

### Tooltips sugeridos
- Bandeja de compras activas: **Listado principal de pedidos visibles según los filtros actuales**
- 8 compras visibles: **Cantidad visible de compras según la consulta actual**
- Abrir ficha de compra: **Abrir el formulario detallado de la compra seleccionada**

---

## 10. TableView principal de compras

## Función
Ser la pieza dominante del módulo y permitir una lectura rápida de qué se pidió, a quién, por qué motivo y qué falta por recibir.

## Contenedor
`TableView<ComprasRowModel>`

### Columnas oficiales
- Compra
- Proveedor
- Ítem principal
- Motivo
- Estado
- Prioridad
- Fecha solicitud
- Fecha estimada

### Seeds oficiales
1. OC-001 | Proveedor USB-C Guayaquil | Puerto USB-C genérico | Repuesto bloqueante | Emitida | Alta | 16/04/2026 | 18/04/2026
2. OC-002 | Distribuidora Accesorios Centro | Cargador 20W | Reposición comercial | En tránsito | Alta | 15/04/2026 | 17/04/2026
3. OC-003 | Proveedor USB-C Guayaquil | Cable USB-C | Stock mixto | Recibida parcial | Media | 14/04/2026 | 16/04/2026
4. OC-004 | MicroSoldadura Centro | Pieza especial de servicio | Pedido especial | Borrador | Baja | 16/04/2026 | 20/04/2026
5. OC-005 | Distribuidora Accesorios Centro | Mica templada iPhone 11 | Reposición comercial | Recibida completa | Media | 13/04/2026 | 15/04/2026

### Tooltip general de la tabla
**Seleccione una compra para consultar proveedor, ítems, recepción, estado y la siguiente acción sugerida**

### Regla visual
Esta tabla debe ser la pieza dominante del módulo, más importante que cualquier bloque secundario.

---

## 11. Pie del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos sugeridos
- `Label`: **Mostrando 5 de 8 compras**
- `Label`: **Página 1 de 2**
- `Button`: **Anterior**
- `Button`: **Siguiente**

### Tooltips
- Mostrando 5 de 8 compras: **Resumen de resultados visibles según la consulta actual**
- Página 1 de 2: **Página actual dentro de la bandeja de compras**
- Anterior: **Ir a la página anterior de resultados**
- Siguiente: **Ir a la página siguiente de resultados**

### Regla técnica
La paginación debe ser obligatoria si la bandeja tiene suficiente volumen de seeds.

---

## 12. Panel derecho del cuerpo principal

## Contenedor recomendado
**ScrollPane** con un **VBox** interno llamado conceptualmente `comprasSummaryPanel`.

## Función
Mantener visible el contexto del pedido seleccionado y dejar clara su relación con el proveedor, el stock y la recepción.

### Subbloques internos
1. Resumen de la compra
2. Proveedor y motivo
3. Estado y fechas
4. Recepción y conciliación
5. Relación operativa
6. Acciones rápidas

---

## 13. Subbloque: Resumen de la compra

## Contenedor recomendado
**VBox**

### Campos visibles
- Compra
- Proveedor
- Estado actual
- Prioridad

### Seeds sugeridos
- Compra: **OC-001**
- Proveedor: **Proveedor USB-C Guayaquil**
- Estado actual: **Emitida**
- Prioridad: **Alta**

---

## 14. Subbloque: Proveedor y motivo

## Contenedor recomendado
**GridPane**

### Campos visibles
- Proveedor
- Motivo de compra
- Ítem principal
- Observación de compra

### Seeds sugeridos
- Proveedor: **Proveedor USB-C Guayaquil**
- Motivo de compra: **Repuesto bloqueante**
- Ítem principal: **Puerto USB-C genérico**
- Observación de compra: **Necesario para desbloquear caso DG-002**

### Regla visual
Este bloque debe explicar con claridad por qué existe la compra.

---

## 15. Subbloque: Estado y fechas

## Contenedor recomendado
**GridPane**

### Campos visibles
- Fecha de solicitud
- Fecha estimada
- Estado del pedido
- Retraso activo

### Seeds sugeridos
- Fecha de solicitud: **16/04/2026**
- Fecha estimada: **18/04/2026**
- Estado del pedido: **Emitida**
- Retraso activo: **No**

---

## 16. Subbloque: Recepción y conciliación

## Contenedor recomendado
**GridPane**

### Campos visibles
- Cantidad solicitada
- Cantidad recibida
- Recepción parcial
- Observación de recepción

### Seeds sugeridos
- Cantidad solicitada: **3**
- Cantidad recibida: **0**
- Recepción parcial: **No**
- Observación de recepción: **Esperando confirmación del proveedor**

---

## 17. Subbloque: Relación operativa

## Contenedor recomendado
**VBox**

### Campos visibles
- Impacto en stock
- Caso o área afectada
- Siguiente acción sugerida

### Seeds sugeridos
- Impacto en stock: **Desbloquea reparación técnica**
- Caso o área afectada: **DG-002 / Repuestos**
- Siguiente acción sugerida: **Confirmar llegada y reservar para caso bloqueado**

---

## 18. Subbloque: Acciones rápidas

## Contenedor recomendado
**VBox** o `HBox` apilado según el espacio.

### Botones oficiales
- `Button`: **Abrir proveedor**
- `Button`: **Registrar pedido**
- `Button`: **Marcar recibido parcial**
- `Button`: **Marcar recibido completo**
- `Button`: **Abrir inventario**
- `Button`: **Cancelar compra**

### Tooltips
- Abrir proveedor: **Abrir la ficha del proveedor asociado a esta compra**
- Registrar pedido: **Editar o reforzar la orden de compra seleccionada**
- Marcar recibido parcial: **Registrar la recepción parcial del pedido**
- Marcar recibido completo: **Registrar que todo el pedido fue recibido**
- Abrir inventario: **Abrir el módulo Inventario con el ítem principal relacionado**
- Cancelar compra: **Cancelar la orden de compra seleccionada**

---

## 19. Vista o subvista de formulario de compras

Aunque la bandeja sea la vista por defecto, el módulo debe contemplar un formulario principal de orden de compra y recepción.

## Contenedor recomendado del formulario
**ScrollPane** con un **VBox** interno y bloques organizados en `GridPane`.

### Estructura interna del formulario
1. Resumen de la compra
2. Ítems solicitados
3. Selección de proveedor
4. Estado del pedido
5. Recepción y conciliación
6. Cierre o siguiente paso

---

## 20. Bloque 1 del formulario: Resumen de la compra

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Compra
- Fecha
- Motivo
- Prioridad

### Controles sugeridos
- `TextField` para referencia de compra
- `DatePicker` para fecha
- `ComboBox<String>` para motivo
- `ComboBox<String>` para prioridad

### Valores seed sugeridos de motivo
- **Reposición comercial**
- **Repuesto bloqueante**
- **Stock técnico**
- **Stock mixto**
- **Pedido especial**

### Valores seed sugeridos de prioridad
- **Alta**
- **Media**
- **Baja**

### Regla conceptual
Este bloque debe dejar claro por qué se generó el pedido y qué urgencia tiene.

---

## 21. Bloque 2 del formulario: Ítems solicitados

## Contenedor recomendado
**VBox** con una `TableView` interna simple o lista técnica de líneas de compra.

### Campos recomendados por línea
- Ítem
- Cantidad
- Categoría
- Observación

### Controles sugeridos
- `TextField` o `ComboBox<String>` para ítem
- `TextField` para cantidad
- `ComboBox<String>` para categoría
- `TextArea` corta para observación
- `Button` para agregar línea
- `Button` para quitar línea

### Seeds de ítems sugeridos
- **Puerto USB-C genérico**
- **Cable USB-C**
- **Cargador 20W**
- **Batería Samsung A54**
- **Mica templada iPhone 11**

---

## 22. Bloque 3 del formulario: Selección de proveedor

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Proveedor
- Contacto
- Tiempo habitual
- Observación de abastecimiento

### Controles sugeridos
- `ComboBox<String>` para proveedor
- `TextField` para contacto
- `TextField` para tiempo habitual
- `TextArea` para observación de abastecimiento

### Valores seed sugeridos de proveedor
- **Proveedor USB-C Guayaquil**
- **Distribuidora Accesorios Centro**
- **MicroSoldadura Centro**

### Regla conceptual
Este bloque conecta Compras con el módulo Proveedores sin sobrecargar la pantalla.

---

## 23. Bloque 4 del formulario: Estado del pedido

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Estado actual
- Fecha estimada
- Pedido emitido
- Retraso activo

### Controles sugeridos
- `ComboBox<String>` para estado actual
- `DatePicker` para fecha estimada
- `CheckBox` para pedido emitido
- `CheckBox` para retraso activo

### Valores seed sugeridos de estado actual
- **Borrador**
- **Emitida**
- **En tránsito**
- **Recibida parcial**
- **Recibida completa**
- **Cancelada**

---

## 24. Bloque 5 del formulario: Recepción y conciliación

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Cantidad solicitada
- Cantidad recibida
- Recepción parcial
- Ajuste de stock al recibir
- Observación de recepción

### Controles sugeridos
- `TextField` para cantidad solicitada
- `TextField` para cantidad recibida
- `CheckBox` para recepción parcial
- `CheckBox` para ajuste de stock al recibir
- `TextArea` para observación de recepción

### Regla conceptual
Este bloque es el que vuelve seria la compra, porque registra lo que realmente entró al negocio.

---

## 25. Bloque 6 del formulario: Cierre o siguiente paso

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Reponer stock
- Reservar para caso bloqueado
- Cerrar compra
- Nota final

### Controles sugeridos
- `CheckBox` para reponer stock
- `CheckBox` para reservar para caso bloqueado
- `CheckBox` para cerrar compra
- `TextArea` para nota final

### Regla conceptual
Este bloque conecta la compra con la siguiente acción operativa del sistema.

---

## 26. Botones finales del formulario

## Contenedor recomendado
**HBox**

### Botones oficiales
- `Button`: **Guardar compra**
- `Button`: **Guardar y emitir**
- `Button`: **Guardar y registrar recepción**
- `Button`: **Cancelar**

### Tooltips
- Guardar compra: **Registrar la información actual de la compra sin cambiar todavía de etapa**
- Guardar y emitir: **Guardar la orden y marcarla como emitida al proveedor**
- Guardar y registrar recepción: **Guardar la orden y registrar recepción parcial o completa**
- Cancelar: **Cerrar el formulario sin guardar cambios**

---

## 27. Submódulos conceptuales oficiales dentro del módulo Compras

Aunque visualmente viva como un solo módulo, sus áreas conceptuales oficiales son estas:
- Bandeja de compras activas
- Solicitud de compra
- Selección de proveedor
- Pedido y estado
- Recepción y conciliación
- Compras ligadas a operación
- Historial de compras

---

## 28. Controles JavaFX oficiales recomendados

Lista oficial mínima recomendada:
- `BorderPane`
- `VBox`
- `HBox`
- `FlowPane`
- `SplitPane`
- `ScrollPane`
- `GridPane`
- `TableView`
- `TableColumn`
- `Label`
- `TextField`
- `TextArea`
- `ComboBox`
- `DatePicker`
- `CheckBox`
- `Button`
- `Separator`
- `Region`

## Regla importante
No usar `TabPane` ni estructuras más complejas en esta primera versión. La lectura debe ser lineal, administrativa y operativa.

---

## 29. Textos oficiales del módulo Compras

### Labels y títulos
- Compras
- Pedidos a proveedores, reposición de stock, recepción de mercadería y seguimiento de abastecimiento
- Buscar
- Estado
- Motivo
- Proveedor
- Sucursal
- Fecha
- Solo pendientes o parciales
- Bandeja de compras activas
- Compra
- Ítem principal
- Prioridad
- Fecha solicitud
- Fecha estimada
- Observación de compra
- Cantidad solicitada
- Cantidad recibida
- Recepción parcial
- Impacto en stock
- Caso o área afectada
- Siguiente acción sugerida
- Contacto
- Tiempo habitual
- Observación de abastecimiento
- Observación de recepción
- Nota final

### Botones
- Actualizar compras
- Exportar pedidos
- Abrir compra
- Limpiar filtros
- Abrir ficha de compra
- Abrir proveedor
- Registrar pedido
- Marcar recibido parcial
- Marcar recibido completo
- Abrir inventario
- Cancelar compra
- Guardar compra
- Guardar y emitir
- Guardar y registrar recepción
- Cancelar

---

## 30. Reglas visuales específicas del módulo Compras

- la bandeja de compras debe ser la pieza dominante del módulo
- el panel derecho debe mantener contexto del pedido, proveedor y recepción pendiente
- el formulario debe dividirse en bloques claros y secuenciales
- la diferencia entre borrador, emitida, en tránsito y recepción parcial debe verse con claridad
- la prioridad visual debe estar en el abastecimiento útil para el negocio y no en decoración
- no abusar de paneles redondeados ni tarjetas infantiles
- el módulo debe sentirse administrativo, sobrio y útil para trabajo diario

---

## 31. Relación del módulo Compras con otros módulos

Compras debe conectarse conceptualmente con:
- Proveedores
- Inventario
- Repuestos
- Accesorios
- Envíos a tercero
- Reportes

Su trabajo es convertir una necesidad operativa en un pedido claro, trazable y útil para el abastecimiento del negocio.

---

## 32. Decisión escrita en piedra

El módulo Compras de AppDemo debe construirse como una vista administrativo-operativa con `BorderPane` raíz, encabezado superior en `VBox`, filtros en `FlowPane`, un `SplitPane` central con `TableView` de compras a la izquierda y resumen contextual en `ScrollPane/VBox` a la derecha, además de una ficha interna organizada mediante `ScrollPane` y bloques en `GridPane`.

---

## 33. Cierre

Este módulo debe transmitir que AppDemo no compra improvisando cuando algo se acaba. Cada pedido debe tener motivo, proveedor, estado, recepción y conexión clara con la operación del negocio dentro de una aplicación desktop ordenada y autocontenida.