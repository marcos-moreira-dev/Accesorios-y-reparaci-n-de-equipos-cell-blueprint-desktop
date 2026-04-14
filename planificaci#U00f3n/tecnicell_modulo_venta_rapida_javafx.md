# Lienzo del módulo Venta rápida para AppDemo en JavaFX

## 1. Identidad del módulo

### Nombre oficial del módulo en el menú
**Venta rápida**

### Texto visible del botón del sidebar
**Venta rápida**

### Tooltip del botón del sidebar
**Registrar ventas de mostrador, accesorios, descuentos simples y cobro rápido del negocio**

### Ícono conceptual
Carrito, bolsa de compra, ticket o checkout rápido.

### Título visible en pantalla
**Venta rápida**

### Subtítulo visible en pantalla
**Ventas de mostrador, accesorios, cobro ágil y relación opcional con casos técnicos**

### Tipo de módulo
Módulo comercial-operativo de venta inmediata.

### Objetivo del módulo
Permitir que AppDemo venda accesorios de forma rápida y ordenada, registrando productos, cantidades, descuentos simples, forma de pago, cliente opcional y vínculo con un caso técnico cuando corresponda.

---

## 2. Rol del módulo dentro de la arquitectura GUI

Venta rápida no debe sentirse como un POS genérico aislado del resto del negocio. Debe verse como una capa comercial ágil que convive con el servicio técnico y con Caja.

### Regla arquitectónica principal
Cuando el usuario entre al módulo Venta rápida, la región central principal del sistema debe reemplazarse por una vista completa llamada conceptualmente:
**VentaRapidaView**

### Filosofía de diseño
Este módulo debe transmitir:
- rapidez de atención
- claridad de cobro
- control básico del carrito
- relación opcional con el caso técnico
- simplicidad visual sin perder seriedad

### Qué no debe hacer
- no debe reemplazar Caja
- no debe convertirse en e-commerce
- no debe sentirse más complejo que una venta de mostrador real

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
- `Label` principal: **Venta rápida**
- `Label` secundaria: **Ventas de mostrador, accesorios, cobro ágil y relación opcional con casos técnicos**

### Zona derecha
Un **HBox** con:
- `Button` secundario: **Actualizar ventas**
- `Button` secundario: **Exportar ventas**
- `Button` principal: **Abrir venta**

## Controles exactos

### Label principal
- Control: `Label`
- Texto exacto: **Venta rápida**

### Label secundaria
- Control: `Label`
- Texto exacto: **Ventas de mostrador, accesorios, cobro ágil y relación opcional con casos técnicos**

### Botón secundario 1
- Control: `Button`
- Texto exacto: **Actualizar ventas**
- Tooltip: **Recargar las ventas visibles en la bandeja del módulo**

### Botón secundario 2
- Control: `Button`
- Texto exacto: **Exportar ventas**
- Tooltip: **Exportar la vista visible de ventas rápidas**

### Botón principal
- Control: `Button`
- Texto exacto: **Abrir venta**
- Tooltip: **Abrir la ficha o formulario de la venta seleccionada**

---

## 6. Franja inferior del encabezado: filtros principales

## Contenedor recomendado
**FlowPane**

## Función
Permitir localizar ventas rápidas del día, ventas parciales, ventas ligadas a caso y cierres recientes.

## Controles recomendados

### Búsqueda principal
- Control: `TextField`
- Label asociado: **Buscar**
- Placeholder exacto: **Venta, cliente, producto, caso o responsable**
- Tooltip: **Buscar ventas por referencia, cliente, accesorio, caso técnico o texto relacionado**

### Filtro de estado
- Control: `ComboBox<String>`
- Label asociado: **Estado**
- Valores seed:
  - **Todos**
  - **Borrador**
  - **Cobrada**
  - **Parcial**
  - **Cerrada**
  - **Anulada**
- Tooltip: **Filtrar las ventas según su estado actual**

### Filtro de tipo de venta
- Control: `ComboBox<String>`
- Label asociado: **Tipo**
- Valores seed:
  - **Todos**
  - **Venta libre**
  - **Venta ligada a caso**
  - **Venta mixta**
- Tooltip: **Filtrar ventas según su relación con el caso técnico o el mostrador**

### Filtro de forma de pago
- Control: `ComboBox<String>`
- Label asociado: **Forma de pago**
- Valores seed:
  - **Todas**
  - **Efectivo**
  - **Transferencia**
  - **Tarjeta**
  - **Mixto**
- Tooltip: **Filtrar ventas según el método de pago registrado**

### Filtro de sucursal
- Control: `ComboBox<String>`
- Label asociado: **Sucursal**
- Valores seed:
  - **Todas**
  - **Matriz Centro**
  - **Norte Mall**
  - **Sur Express**
- Tooltip: **Filtrar ventas por sucursal**

### Filtro de fecha
- Control: `DatePicker`
- Label asociado: **Fecha**
- Tooltip: **Consultar ventas rápidas en una fecha concreta**

### Opción rápida
- Control: `CheckBox`
- Texto exacto: **Solo borradores o parciales**
- Tooltip: **Mostrar únicamente ventas que requieren cierre o acción inmediata**

### Botón limpiar
- Control: `Button`
- Texto exacto: **Limpiar filtros**
- Tooltip: **Restablecer la búsqueda y todos los filtros del módulo**

---

## 7. Cuerpo principal del módulo

## Contenedor recomendado
**SplitPane** horizontal en la región `center` del `BorderPane` raíz.

### Distribución principal
- panel izquierdo: bandeja de ventas y tabla principal
- panel derecho: resumen persistente de la venta seleccionada

### Proporción sugerida
- panel izquierdo: 68%
- panel derecho: 32%

---

## 8. Panel izquierdo del cuerpo principal

## Contenedor recomendado
**BorderPane**

### Estructura interna
- `top`: resumen ligero de resultados y acciones rápidas
- `center`: `TableView` principal de ventas rápidas
- `bottom`: pie de paginación y resumen de cantidad

---

## 9. Franja superior del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos recomendados
- `Label`: **Bandeja de ventas rápidas**
- `Label`: **13 ventas visibles**
- `Region` expansora para empujar acciones a la derecha
- `Button`: **Abrir ficha de venta**

### Tooltips sugeridos
- Bandeja de ventas rápidas: **Listado principal de ventas de mostrador visibles según los filtros actuales**
- 13 ventas visibles: **Cantidad visible de ventas según la consulta actual**
- Abrir ficha de venta: **Abrir el formulario detallado de la venta seleccionada**

---

## 10. TableView principal de ventas rápidas

## Función
Ser la pieza dominante del módulo y permitir una lectura rápida de las ventas realizadas o pendientes de cierre.

## Contenedor
`TableView<VentaRapidaRowModel>`

### Columnas oficiales
- Venta
- Cliente
- Producto principal
- Tipo
- Total
- Estado
- Forma de pago
- Responsable

### Seeds oficiales
1. VT-001 | Sofía Ramírez | Mica templada | Venta libre | $ 8.00 | Cobrada | Efectivo | Ana Vera
2. VT-002 | Carlos Mendoza | Cable USB-C | Venta ligada a caso | $ 6.50 | Parcial | Transferencia | Caja Matriz
3. VT-003 | Cliente ocasional | Cargador 20W | Venta libre | $ 12.00 | Cerrada | Efectivo | Laura Gómez
4. VT-004 | Diana Vélez | Audífonos Bluetooth | Venta mixta | $ 25.00 | Borrador | Mixto | Carlos Mendoza
5. VT-005 | María León | Adaptador OTG | Venta libre | $ 5.00 | Anulada | Efectivo | Ana Vera

### Tooltip general de la tabla
**Seleccione una venta para consultar el carrito, el total, la forma de pago, el vínculo con el caso y la acción siguiente**

### Regla visual
Esta tabla debe ser la pieza dominante del módulo, más importante que cualquier bloque secundario.

---

## 11. Pie del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos sugeridos
- `Label`: **Mostrando 5 de 13 ventas**
- `Label`: **Página 1 de 3**
- `Button`: **Anterior**
- `Button`: **Siguiente**

### Tooltips
- Mostrando 5 de 13 ventas: **Resumen de resultados visibles según la consulta actual**
- Página 1 de 3: **Página actual dentro de la bandeja de ventas rápidas**
- Anterior: **Ir a la página anterior de resultados**
- Siguiente: **Ir a la página siguiente de resultados**

### Regla técnica
La paginación debe ser obligatoria si la bandeja tiene suficiente volumen de seeds.

---

## 12. Panel derecho del cuerpo principal

## Contenedor recomendado
**ScrollPane** con un **VBox** interno llamado conceptualmente `ventaRapidaSummaryPanel`.

## Función
Mantener visible el contexto comercial de la venta seleccionada y dejar claro su cierre o pendiente.

### Subbloques internos
1. Resumen de la venta
2. Producto o carrito principal
3. Relación con caso técnico
4. Total y descuento
5. Forma de pago y cierre
6. Acciones rápidas

---

## 13. Subbloque: Resumen de la venta

## Contenedor recomendado
**VBox**

### Campos visibles
- Venta
- Cliente
- Tipo de venta
- Fecha y hora
- Responsable

### Seeds sugeridos
- Venta: **VT-002**
- Cliente: **Carlos Mendoza**
- Tipo de venta: **Venta ligada a caso**
- Fecha y hora: **16/04/2026 12:05**
- Responsable: **Caja Matriz**

---

## 14. Subbloque: Producto o carrito principal

## Contenedor recomendado
**GridPane**

### Campos visibles
- Producto principal
- Cantidad
- Precio unitario
- Subtotal

### Seeds sugeridos
- Producto principal: **Cable USB-C**
- Cantidad: **1**
- Precio unitario: **$ 6.50**
- Subtotal: **$ 6.50**

### Regla visual
Este bloque debe dejar claro qué se está vendiendo sin necesidad de abrir de inmediato el carrito completo.

---

## 15. Subbloque: Relación con caso técnico

## Contenedor recomendado
**VBox**

### Campos visibles
- Venta libre o ligada
- Caso relacionado
- Observación comercial

### Seeds sugeridos
- Venta libre o ligada: **Ligada a caso técnico**
- Caso relacionado: **ET-002**
- Observación comercial: **Accesorio vendido al momento del retiro del equipo**

---

## 16. Subbloque: Total y descuento

## Contenedor recomendado
**GridPane**

### Campos visibles
- Descuento simple
- Total parcial
- Total final
- Estado de cierre

### Seeds sugeridos
- Descuento simple: **$ 0.00**
- Total parcial: **$ 6.50**
- Total final: **$ 6.50**
- Estado de cierre: **Parcial**

---

## 17. Subbloque: Forma de pago y cierre

## Contenedor recomendado
**VBox**

### Campos visibles
- Forma de pago
- Monto recibido
- Referencia breve
- Cierre de venta

### Seeds sugeridos
- Forma de pago: **Transferencia**
- Monto recibido: **$ 3.00**
- Referencia breve: **Abono inicial confirmado**
- Cierre de venta: **No**

---

## 18. Subbloque: Acciones rápidas

## Contenedor recomendado
**VBox** o `HBox` apilado según el espacio.

### Botones oficiales
- `Button`: **Abrir venta**
- `Button`: **Agregar producto**
- `Button`: **Cobrar**
- `Button`: **Aplicar descuento**
- `Button`: **Vincular a caso**
- `Button`: **Marcar cerrada**

### Tooltips
- Abrir venta: **Abrir la ficha completa de la venta seleccionada**
- Agregar producto: **Agregar un producto o accesorio al carrito de esta venta**
- Cobrar: **Registrar el pago correspondiente a la venta actual**
- Aplicar descuento: **Registrar un descuento simple sobre el total de la venta**
- Vincular a caso: **Relacionar esta venta con un caso técnico existente**
- Marcar cerrada: **Cerrar completamente la venta seleccionada**

---

## 19. Vista o subvista de formulario de venta rápida

Aunque la bandeja sea la vista por defecto, el módulo debe contemplar un formulario principal de carrito y checkout.

## Contenedor recomendado del formulario
**ScrollPane** con un **VBox** interno y bloques organizados en `GridPane`.

### Estructura interna del formulario
1. Resumen de la venta
2. Productos agregados
3. Relación con caso técnico
4. Descuento y total
5. Forma de pago
6. Cierre de venta

---

## 20. Bloque 1 del formulario: Resumen de la venta

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Venta
- Cliente
- Fecha
- Responsable

### Controles sugeridos
- `Label` para referencia
- `ComboBox<String>` o `TextField` para cliente
- `DatePicker` o `Label` para fecha
- `ComboBox<String>` para responsable

### Regla conceptual
Este bloque debe dejar claro quién atiende la venta y para quién se registra, sin volver obligatorio el cliente en todas las ventas.

---

## 21. Bloque 2 del formulario: Productos agregados

## Contenedor recomendado
**VBox** con una `TableView` interna simple o una lista de líneas de producto.

### Campos recomendados por línea
- Producto
- Cantidad
- Precio unitario
- Subtotal

### Controles sugeridos
- `ComboBox<String>` o `TextField` para buscar producto
- `TextField` para cantidad
- `TextField` para precio unitario
- `Button` para agregar línea
- `Button` para quitar línea

### Seeds de productos sugeridos
- **Mica templada**
- **Cable USB-C**
- **Cargador 20W**
- **Audífonos Bluetooth**
- **Adaptador OTG**

---

## 22. Bloque 3 del formulario: Relación con caso técnico

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Tipo de venta
- Caso relacionado
- Observación comercial

### Controles sugeridos
- `ComboBox<String>` para tipo de venta
- `TextField` o `ComboBox<String>` para caso relacionado
- `TextArea` corta para observación comercial

### Valores seed sugeridos de tipo de venta
- **Venta libre**
- **Venta ligada a caso**
- **Venta mixta**

### Regla conceptual
Este bloque es lo que le da identidad al sistema frente a un POS común.

---

## 23. Bloque 4 del formulario: Descuento y total

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Descuento simple
- Total parcial
- Total final

### Controles sugeridos
- `TextField` para descuento simple
- `TextField` de solo lectura para total parcial
- `TextField` de solo lectura para total final

### Regla conceptual
No volver esto un motor complejo de promociones. Solo debe resolver ajustes simples y visibles.

---

## 24. Bloque 5 del formulario: Forma de pago

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Forma de pago
- Monto recibido
- Referencia breve
- Confirmado

### Controles sugeridos
- `ComboBox<String>` para forma de pago
- `TextField` para monto recibido
- `TextField` para referencia breve
- `CheckBox` para confirmado

### Valores seed sugeridos de forma de pago
- **Efectivo**
- **Transferencia**
- **Tarjeta**
- **Mixto**

---

## 25. Bloque 6 del formulario: Cierre de venta

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Estado de venta
- Cerrar venta
- Anular venta
- Nota final

### Controles sugeridos
- `ComboBox<String>` para estado
- `CheckBox` para cerrar venta
- `CheckBox` para anular venta
- `TextArea` para nota final

### Valores seed sugeridos de estado
- **Borrador**
- **Cobrada**
- **Parcial**
- **Cerrada**
- **Anulada**

---

## 26. Botones finales del formulario

## Contenedor recomendado
**HBox**

### Botones oficiales
- `Button`: **Guardar venta**
- `Button`: **Guardar y cobrar**
- `Button`: **Guardar y cerrar**
- `Button`: **Cancelar**

### Tooltips
- Guardar venta: **Registrar la venta sin marcarla todavía como cobrada o cerrada**
- Guardar y cobrar: **Registrar la venta y confirmar el cobro actual**
- Guardar y cerrar: **Cerrar completamente la venta seleccionada**
- Cancelar: **Cerrar el formulario sin guardar cambios**

---

## 27. Submódulos conceptuales oficiales dentro del módulo Venta rápida

Aunque visualmente viva como un solo módulo, sus áreas conceptuales oficiales son estas:
- Bandeja de ventas rápidas
- Carrito rápido de mostrador
- Venta ligada a caso técnico
- Formas de pago
- Descuento simple y ajuste de precio
- Cierre de venta
- Histórico de ventas rápidas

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
- `CheckBox`
- `Button`
- `Separator`
- `Region`

## Regla importante
No usar `TabPane` ni estructuras más complejas en esta primera versión. La lectura debe ser lineal, comercial y operativa.

---

## 29. Textos oficiales del módulo Venta rápida

### Labels y títulos
- Venta rápida
- Ventas de mostrador, accesorios, cobro ágil y relación opcional con casos técnicos
- Buscar
- Estado
- Tipo
- Forma de pago
- Sucursal
- Fecha
- Solo borradores o parciales
- Bandeja de ventas rápidas
- Venta
- Cliente
- Producto principal
- Total
- Responsable
- Venta libre o ligada
- Caso relacionado
- Descuento simple
- Total parcial
- Total final
- Monto recibido
- Referencia breve
- Estado de cierre
- Observación comercial
- Nota final

### Botones
- Actualizar ventas
- Exportar ventas
- Abrir venta
- Limpiar filtros
- Abrir ficha de venta
- Agregar producto
- Cobrar
- Aplicar descuento
- Vincular a caso
- Marcar cerrada
- Guardar venta
- Guardar y cobrar
- Guardar y cerrar
- Cancelar

---

## 30. Reglas visuales específicas del módulo Venta rápida

- la bandeja de ventas debe ser la pieza dominante del módulo
- el panel derecho debe mantener contexto comercial, total y relación con el caso si existe
- el formulario debe dividirse en bloques claros y secuenciales
- el carrito debe sentirse rápido y práctico, no pesado
- la diferencia entre borrador, parcial, cobrada y cerrada debe verse con claridad
- la prioridad visual debe estar en el checkout rápido y el cierre simple de la venta
- no abusar de paneles redondeados ni tarjetas infantiles
- el módulo debe sentirse comercial, sobrio y útil para trabajo diario

---

## 31. Relación del módulo Venta rápida con otros módulos

Venta rápida debe conectarse conceptualmente con:
- Caja
- Inventario
- Clientes
- Entrega
- Reparaciones, cuando la venta acompaña un retiro
- Reportes

Su trabajo es convertir la venta de mostrador en una operación rápida, clara y trazable.

---

## 32. Decisión escrita en piedra

El módulo Venta rápida de AppDemo debe construirse como una vista comercial-operativa con `BorderPane` raíz, encabezado superior en `VBox`, filtros en `FlowPane`, un `SplitPane` central con `TableView` de ventas a la izquierda y resumen contextual en `ScrollPane/VBox` a la derecha, además de un formulario interno de checkout organizado mediante `ScrollPane` y bloques en `GridPane`.

---

## 33. Cierre

Este módulo debe transmitir que AppDemo no solo repara equipos, sino que también puede vender accesorios con rapidez, claridad y orden, registrando productos, cobro, relación con el cliente y vínculo opcional con casos técnicos dentro de una aplicación desktop autocontenida.

