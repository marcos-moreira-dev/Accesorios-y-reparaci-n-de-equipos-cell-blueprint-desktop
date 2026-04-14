# Lienzo del módulo Caja para AppDemo en JavaFX

## 1. Identidad del módulo

### Nombre oficial del módulo en el menú
**Caja**

### Texto visible del botón del sidebar
**Caja**

### Tooltip del botón del sidebar
**Registrar cobros, anticipos, saldos, ventas rápidas y cierre diario del negocio**

### Ícono conceptual
Caja, dinero, comprobante o cierre operativo.

### Título visible en pantalla
**Caja**

### Subtítulo visible en pantalla
**Cobros del día, anticipos, saldos pendientes, ventas rápidas y cierre económico operativo**

### Tipo de módulo
Módulo administrativo-operativo de control económico diario.

### Objetivo del módulo
Permitir que AppDemo controle con claridad los cobros relacionados con reparaciones y ventas rápidas, registrando anticipos, abonos, saldos pendientes, bloqueos de entrega, movimientos del día y cierre de caja sin mezclar todo de forma informal.

---

## 2. Rol del módulo dentro de la arquitectura GUI

Caja no debe sentirse como una caja genérica de tienda ni como una simple lista de pagos. Debe verse como el punto donde se cruzan servicio técnico, venta rápida y control económico diario.

### Regla arquitectónica principal
Cuando el usuario entre al módulo Caja, la región central principal del sistema debe reemplazarse por una vista completa llamada conceptualmente:
**CajaView**

### Filosofía de diseño
Este módulo debe transmitir:
- control económico claro
- relación entre reparación y cobro
- visibilidad de anticipos y saldos
- capacidad de cierre diario
- orden administrativo sin contabilidad pesada

### Qué no debe hacer
- no debe reemplazar Venta rápida
- no debe convertirse en contabilidad formal
- no debe sentirse desconectado de los casos técnicos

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
- `Label` principal: **Caja**
- `Label` secundaria: **Cobros del día, anticipos, saldos pendientes, ventas rápidas y cierre económico operativo**

### Zona derecha
Un **HBox** con:
- `Button` secundario: **Actualizar caja**
- `Button` secundario: **Exportar movimientos**
- `Button` principal: **Abrir movimiento**

## Controles exactos

### Label principal
- Control: `Label`
- Texto exacto: **Caja**

### Label secundaria
- Control: `Label`
- Texto exacto: **Cobros del día, anticipos, saldos pendientes, ventas rápidas y cierre económico operativo**

### Botón secundario 1
- Control: `Button`
- Texto exacto: **Actualizar caja**
- Tooltip: **Recargar los movimientos visibles del módulo Caja**

### Botón secundario 2
- Control: `Button`
- Texto exacto: **Exportar movimientos**
- Tooltip: **Exportar la vista visible de cobros, abonos y cierres**

### Botón principal
- Control: `Button`
- Texto exacto: **Abrir movimiento**
- Tooltip: **Abrir la ficha de cobro o movimiento seleccionado**

---

## 6. Franja inferior del encabezado: filtros principales

## Contenedor recomendado
**FlowPane**

## Función
Permitir localizar cobros, anticipos, saldos y movimientos relevantes del día sin convertir la cabecera en una zona pesada.

## Controles recomendados

### Búsqueda principal
- Control: `TextField`
- Label asociado: **Buscar**
- Placeholder exacto: **Movimiento, cliente, caso, venta o responsable**
- Tooltip: **Buscar movimientos por referencia, cliente, caso técnico, venta o texto relacionado**

### Filtro de estado económico
- Control: `ComboBox<String>`
- Label asociado: **Estado**
- Valores seed:
  - **Todos**
  - **Pendiente**
  - **Abonado**
  - **Pagado**
  - **Bloquea entrega**
  - **Cerrado**
  - **Anulado**
- Tooltip: **Filtrar los movimientos según su estado económico actual**

### Filtro de tipo de movimiento
- Control: `ComboBox<String>`
- Label asociado: **Tipo**
- Valores seed:
  - **Todos**
  - **Venta rápida**
  - **Anticipo técnico**
  - **Saldo de reparación**
  - **Pago completo**
  - **Cierre diario**
- Tooltip: **Filtrar movimientos según su naturaleza económica**

### Filtro de forma de pago
- Control: `ComboBox<String>`
- Label asociado: **Forma de pago**
- Valores seed:
  - **Todas**
  - **Efectivo**
  - **Transferencia**
  - **Tarjeta**
  - **Mixto**
- Tooltip: **Filtrar movimientos según el método de pago registrado**

### Filtro de sucursal
- Control: `ComboBox<String>`
- Label asociado: **Sucursal**
- Valores seed:
  - **Todas**
  - **Matriz Centro**
  - **Norte Mall**
  - **Sur Express**
- Tooltip: **Filtrar movimientos por sucursal**

### Filtro de fecha
- Control: `DatePicker`
- Label asociado: **Fecha**
- Tooltip: **Consultar movimientos económicos en una fecha concreta**

### Opción rápida
- Control: `CheckBox`
- Texto exacto: **Solo con saldo o bloqueo**
- Tooltip: **Mostrar únicamente los casos que requieren acción económica inmediata**

### Botón limpiar
- Control: `Button`
- Texto exacto: **Limpiar filtros**
- Tooltip: **Restablecer la búsqueda y todos los filtros del módulo**

---

## 7. Cuerpo principal del módulo

## Contenedor recomendado
**SplitPane** horizontal en la región `center` del `BorderPane` raíz.

### Distribución principal
- panel izquierdo: bandeja de cobros y tabla principal
- panel derecho: resumen persistente del movimiento seleccionado

### Proporción sugerida
- panel izquierdo: 68%
- panel derecho: 32%

---

## 8. Panel izquierdo del cuerpo principal

## Contenedor recomendado
**BorderPane**

### Estructura interna
- `top`: resumen ligero de resultados y acciones rápidas
- `center`: `TableView` principal de caja
- `bottom`: pie de paginación y resumen de cantidad

---

## 9. Franja superior del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos recomendados
- `Label`: **Bandeja de cobros del día**
- `Label`: **14 movimientos visibles**
- `Region` expansora para empujar acciones a la derecha
- `Button`: **Abrir ficha de caja**

### Tooltips sugeridos
- Bandeja de cobros del día: **Listado principal de cobros, anticipos, abonos y movimientos relevantes de caja**
- 14 movimientos visibles: **Cantidad visible de movimientos según los filtros actuales**
- Abrir ficha de caja: **Abrir el formulario detallado del movimiento seleccionado**

---

## 10. TableView principal de caja

## Función
Ser la pieza dominante del módulo y permitir una lectura rápida de qué se cobró, qué sigue pendiente y qué movimientos requieren atención.

## Contenedor
`TableView<CajaRowModel>`

### Columnas oficiales
- Movimiento
- Cliente
- Caso / Venta
- Tipo
- Monto
- Estado
- Fecha y hora
- Responsable

### Seeds oficiales
1. CJ-001 | Sofía Ramírez | RP-001 | Anticipo técnico | $ 10.00 | Abonado | 16/04/2026 09:40 | Caja Matriz
2. CJ-002 | Carlos Mendoza | ET-002 | Saldo de reparación | $ 15.00 | Bloquea entrega | 16/04/2026 10:25 | Caja Matriz
3. CJ-003 | Diana Vélez | VT-003 | Venta rápida | $ 8.00 | Pagado | 16/04/2026 11:05 | Ana Vera
4. CJ-004 | María León | RP-005 | Pago completo | $ 25.00 | Pagado | 16/04/2026 11:20 | Carlos Mendoza
5. CJ-005 | Sistema | Cierre Diario | Cierre diario | $ 243.00 | Cerrado | 15/04/2026 18:00 | Administrador

### Tooltip general de la tabla
**Seleccione un movimiento para consultar el saldo, el tipo de cobro, su relación con el caso y la acción económica siguiente**

### Regla visual
Esta tabla debe ser la pieza dominante del módulo, más importante que cualquier bloque secundario.

---

## 11. Pie del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos sugeridos
- `Label`: **Mostrando 5 de 14 movimientos**
- `Label`: **Página 1 de 3**
- `Button`: **Anterior**
- `Button`: **Siguiente**

### Tooltips
- Mostrando 5 de 14 movimientos: **Resumen de resultados visibles según la consulta actual**
- Página 1 de 3: **Página actual dentro de la bandeja de caja**
- Anterior: **Ir a la página anterior de resultados**
- Siguiente: **Ir a la página siguiente de resultados**

### Regla técnica
La paginación debe ser obligatoria si la bandeja tiene suficiente volumen de seeds.

---

## 12. Panel derecho del cuerpo principal

## Contenedor recomendado
**ScrollPane** con un **VBox** interno llamado conceptualmente `cajaSummaryPanel`.

## Función
Mantener visible el contexto económico del movimiento seleccionado y dejar claro qué se cobró, qué falta o qué bloquea el cierre.

### Subbloques internos
1. Resumen del movimiento
2. Relación con el caso o venta
3. Estado económico
4. Forma de pago y responsable
5. Próximo paso
6. Acciones rápidas

---

## 13. Subbloque: Resumen del movimiento

## Contenedor recomendado
**VBox**

### Campos visibles
- Movimiento
- Cliente
- Tipo de cobro
- Fecha y hora
- Responsable

### Seeds sugeridos
- Movimiento: **CJ-002**
- Cliente: **Carlos Mendoza**
- Tipo de cobro: **Saldo de reparación**
- Fecha y hora: **16/04/2026 10:25**
- Responsable: **Caja Matriz**

---

## 14. Subbloque: Relación con el caso o venta

## Contenedor recomendado
**GridPane**

### Campos visibles
- Caso / Venta
- Concepto
- Total relacionado
- Observación

### Seeds sugeridos
- Caso / Venta: **ET-002**
- Concepto: **Cobro final por reparación de puerto**
- Total relacionado: **$ 25.00**
- Observación: **El equipo está listo pero mantiene saldo pendiente**

### Regla visual
Este bloque debe explicar claramente qué origina el movimiento económico.

---

## 15. Subbloque: Estado económico

## Contenedor recomendado
**GridPane**

### Campos visibles
- Anticipo
- Saldo pendiente
- Estado actual
- Bloquea entrega

### Seeds sugeridos
- Anticipo: **$ 10.00**
- Saldo pendiente: **$ 15.00**
- Estado actual: **Bloquea entrega**
- Bloquea entrega: **Sí**

---

## 16. Subbloque: Forma de pago y responsable

## Contenedor recomendado
**VBox**

### Campos visibles
- Forma de pago
- Referencia breve
- Responsable del cobro

### Seeds sugeridos
- Forma de pago: **Transferencia**
- Referencia breve: **Pendiente confirmación**
- Responsable del cobro: **Caja Matriz**

---

## 17. Subbloque: Próximo paso

## Contenedor recomendado
**VBox**

### Campos visibles
- Acción sugerida
- Enlace operativo
- Cierre del movimiento

### Seeds sugeridos
- Acción sugerida: **Cobrar saldo antes de liberar equipo**
- Enlace operativo: **Entrega**
- Cierre del movimiento: **No**

---

## 18. Subbloque: Acciones rápidas

## Contenedor recomendado
**VBox** o `HBox` apilado según el espacio.

### Botones oficiales
- `Button`: **Abrir caso**
- `Button`: **Registrar abono**
- `Button`: **Cobrar saldo**
- `Button`: **Abrir venta**
- `Button`: **Confirmar cierre**
- `Button`: **Marcar pagado**

### Tooltips
- Abrir caso: **Abrir el caso técnico o la entrega relacionada con este movimiento**
- Registrar abono: **Registrar un pago parcial o anticipo sobre el movimiento**
- Cobrar saldo: **Registrar el cobro restante del caso seleccionado**
- Abrir venta: **Abrir la venta rápida asociada al movimiento, si aplica**
- Confirmar cierre: **Cerrar económicamente el movimiento o el cierre diario seleccionado**
- Marcar pagado: **Actualizar el movimiento como completamente pagado**

---

## 19. Vista o subvista de formulario de caja

Aunque la bandeja sea la vista por defecto, el módulo debe contemplar un formulario principal de cobro y movimiento económico.

## Contenedor recomendado del formulario
**ScrollPane** con un **VBox** interno y bloques organizados en `GridPane`.

### Estructura interna del formulario
1. Resumen del movimiento
2. Cobro del servicio o venta
3. Método de pago
4. Estado económico
5. Responsable y observaciones
6. Cierre o siguiente paso

---

## 20. Bloque 1 del formulario: Resumen del movimiento

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Movimiento
- Cliente
- Caso o venta
- Tipo de cobro
- Fecha

### Controles sugeridos
- `Label` para referencia
- `Label` para cliente
- `Label` para caso o venta
- `ComboBox<String>` para tipo de cobro
- `DatePicker` o `Label` para fecha según el contexto

### Valores seed sugeridos de tipo de cobro
- **Venta rápida**
- **Anticipo técnico**
- **Saldo de reparación**
- **Pago completo**
- **Cierre diario**

### Regla conceptual
Este bloque debe dejar clarísimo de qué movimiento se está hablando y a qué parte del negocio pertenece.

---

## 21. Bloque 2 del formulario: Cobro del servicio o venta

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Total
- Descuento simple
- Anticipo
- Saldo
- Monto recibido

### Controles sugeridos
- `TextField` para total
- `TextField` para descuento simple
- `TextField` para anticipo
- `TextField` para saldo
- `TextField` para monto recibido

### Regla conceptual
Aquí se debe ver con claridad el peso económico del movimiento, no solo el pago puntual.

---

## 22. Bloque 3 del formulario: Método de pago

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Forma de pago
- Referencia de pago
- Confirmado

### Controles sugeridos
- `ComboBox<String>` para forma de pago
- `TextField` para referencia de pago
- `CheckBox` para confirmado

### Valores seed sugeridos de forma de pago
- **Efectivo**
- **Transferencia**
- **Tarjeta**
- **Mixto**

---

## 23. Bloque 4 del formulario: Estado económico

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Estado actual
- Bloquea entrega
- Cierre automático
- Observación económica

### Controles sugeridos
- `ComboBox<String>` para estado actual
- `CheckBox` para bloquea entrega
- `CheckBox` para cierre automático
- `TextArea` corta para observación económica

### Valores seed sugeridos de estado
- **Pendiente**
- **Abonado**
- **Pagado**
- **Bloquea entrega**
- **Cerrado**
- **Anulado**

---

## 24. Bloque 5 del formulario: Responsable y observaciones

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Responsable del cobro
- Sucursal
- Observación de caja

### Controles sugeridos
- `ComboBox<String>` para responsable
- `ComboBox<String>` para sucursal
- `TextArea` para observación de caja

### Regla conceptual
Este bloque debe dejar trazabilidad básica del movimiento sin volverlo auditoría pesada.

---

## 25. Bloque 6 del formulario: Cierre o siguiente paso

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Cerrar movimiento
- Dejar saldo pendiente
- Enlazar con entrega
- Programar abono futuro
- Nota final

### Controles sugeridos
- `CheckBox` para cerrar movimiento
- `CheckBox` para dejar saldo pendiente
- `CheckBox` para enlazar con entrega
- `CheckBox` para programar abono futuro
- `TextArea` para nota final

### Regla conceptual
Este bloque conecta Caja con el siguiente movimiento operativo del caso o lo cierra completamente.

---

## 26. Botones finales del formulario

## Contenedor recomendado
**HBox**

### Botones oficiales
- `Button`: **Guardar movimiento**
- `Button`: **Guardar y registrar pago**
- `Button`: **Guardar y cerrar**
- `Button`: **Cancelar**

### Tooltips
- Guardar movimiento: **Registrar el movimiento sin cerrar todavía el estado económico**
- Guardar y registrar pago: **Guardar la información actual y confirmar el pago ingresado**
- Guardar y cerrar: **Cerrar completamente el movimiento seleccionado**
- Cancelar: **Cerrar el formulario sin guardar cambios**

---

## 27. Submódulos conceptuales oficiales dentro del módulo Caja

Aunque visualmente viva como un solo módulo, sus áreas conceptuales oficiales son estas:
- Bandeja de cobros del día
- Cobro de servicio técnico
- Venta rápida y cobro de accesorios
- Anticipos y abonos
- Saldos pendientes y bloqueos
- Cierre de caja
- Histórico de movimientos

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
No usar `TabPane` ni estructuras más complejas en esta primera versión. La lectura debe ser lineal, operativa y administrativa.

---

## 29. Textos oficiales del módulo Caja

### Labels y títulos
- Caja
- Cobros del día, anticipos, saldos pendientes, ventas rápidas y cierre económico operativo
- Buscar
- Estado
- Tipo
- Forma de pago
- Sucursal
- Fecha
- Solo con saldo o bloqueo
- Bandeja de cobros del día
- Movimiento
- Cliente
- Caso / Venta
- Monto
- Estado económico
- Anticipo
- Saldo pendiente
- Bloquea entrega
- Forma de pago
- Referencia breve
- Responsable del cobro
- Acción sugerida
- Observación económica
- Observación de caja
- Nota final

### Botones
- Actualizar caja
- Exportar movimientos
- Abrir movimiento
- Limpiar filtros
- Abrir ficha de caja
- Abrir caso
- Registrar abono
- Cobrar saldo
- Abrir venta
- Confirmar cierre
- Marcar pagado
- Guardar movimiento
- Guardar y registrar pago
- Guardar y cerrar
- Cancelar

---

## 30. Reglas visuales específicas del módulo Caja

- la bandeja de caja debe ser la pieza dominante del módulo
- el panel derecho debe mantener contexto económico, saldo y siguiente paso del movimiento seleccionado
- el formulario debe dividirse en bloques claros y secuenciales
- la diferencia entre anticipo, abono, saldo y pago completo debe verse con mucha claridad
- el estado que bloquea entrega debe ser visible sin volver caótica la pantalla
- la prioridad visual debe estar en el control del cobro y del cierre operativo
- no abusar de paneles redondeados ni tarjetas infantiles
- el módulo debe sentirse administrativo, sobrio y útil para trabajo diario

---

## 31. Relación del módulo Caja con otros módulos

Caja debe conectarse conceptualmente con:
- Venta rápida
- Entrega
- Reparaciones
- Clientes
- Reportes
- Inventario, si el movimiento comercial afecta salida de producto

Su trabajo es convertir los eventos económicos del negocio en movimientos claros, controlados y trazables.

---

## 32. Decisión escrita en piedra

El módulo Caja de AppDemo debe construirse como una vista administrativo-operativa con `BorderPane` raíz, encabezado superior en `VBox`, filtros en `FlowPane`, un `SplitPane` central con `TableView` de movimientos a la izquierda y resumen contextual en `ScrollPane/VBox` a la derecha, además de un formulario interno de cobro organizado mediante `ScrollPane` y bloques en `GridPane`.

---

## 33. Cierre

Este módulo debe transmitir que AppDemo no cobra de memoria ni mezcla ventas, anticipos y reparaciones sin control. Cada movimiento económico debe poder entenderse, revisarse y cerrarse con claridad dentro de una aplicación desktop ordenada y autocontenida.