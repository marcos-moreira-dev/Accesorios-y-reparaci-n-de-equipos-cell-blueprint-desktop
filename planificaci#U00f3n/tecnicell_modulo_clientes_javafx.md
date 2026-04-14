# Lienzo del módulo Clientes para AppDemo en JavaFX

## 1. Identidad del módulo

### Nombre oficial del módulo en el menú
**Clientes**

### Texto visible del botón del sidebar
**Clientes**

### Tooltip del botón del sidebar
**Consultar fichas de clientes, equipos asociados, historial técnico, historial comercial y estado actual de relación con el negocio**

### Ícono conceptual
Persona, libreta de clientes, ficha o relación comercial-técnica.

### Título visible en pantalla
**Clientes**

### Subtítulo visible en pantalla
**Directorio general, equipos asociados, historial técnico, historial comercial y seguimiento activo**

### Tipo de módulo
Módulo administrativo-relacional de clientes.

### Objetivo del módulo
Permitir que AppDemo mantenga una ficha clara de cada cliente, uniendo sus datos de contacto, dispositivos asociados, casos técnicos, compras, preferencias de comunicación y situación activa dentro del negocio.

---

## 2. Rol del módulo dentro de la arquitectura GUI

Clientes no debe sentirse como una agenda simple ni como un formulario de contactos. Debe verse como el punto donde se concentra la relación completa entre la persona y el negocio.

### Regla arquitectónica principal
Cuando el usuario entre al módulo Clientes, la región central principal del sistema debe reemplazarse por una vista completa llamada conceptualmente:
**ClientesView**

### Filosofía de diseño
Este módulo debe transmitir:
- continuidad de relación con el cliente
- memoria operativa del negocio
- claridad entre historial técnico y comercial
- conexión con equipos, notificaciones, caja y entrega
- sobriedad administrativa

### Qué no debe hacer
- no debe reemplazar Recepción técnica
- no debe convertirse en CRM corporativo pesado
- no debe perder el foco del negocio técnico-comercial del local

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
- `Label` principal: **Clientes**
- `Label` secundaria: **Directorio general, equipos asociados, historial técnico, historial comercial y seguimiento activo**

### Zona derecha
Un **HBox** con:
- `Button` secundario: **Actualizar clientes**
- `Button` secundario: **Exportar directorio**
- `Button` principal: **Abrir ficha**

## Controles exactos

### Label principal
- Control: `Label`
- Texto exacto: **Clientes**

### Label secundaria
- Control: `Label`
- Texto exacto: **Directorio general, equipos asociados, historial técnico, historial comercial y seguimiento activo**

### Botón secundario 1
- Control: `Button`
- Texto exacto: **Actualizar clientes**
- Tooltip: **Recargar los clientes visibles en el directorio principal**

### Botón secundario 2
- Control: `Button`
- Texto exacto: **Exportar directorio**
- Tooltip: **Exportar la vista visible del directorio de clientes**

### Botón principal
- Control: `Button`
- Texto exacto: **Abrir ficha**
- Tooltip: **Abrir la ficha detallada del cliente seleccionado**

---

## 6. Franja inferior del encabezado: filtros principales

## Contenedor recomendado
**FlowPane**

## Función
Permitir localizar clientes activos, con casos abiertos, con saldo pendiente o con actividad reciente.

## Controles recomendados

### Búsqueda principal
- Control: `TextField`
- Label asociado: **Buscar**
- Placeholder exacto: **Cliente, teléfono, equipo, caso o contacto**
- Tooltip: **Buscar clientes por nombre, teléfono, equipo, referencia o texto relacionado**

### Filtro de estado general
- Control: `ComboBox<String>`
- Label asociado: **Estado**
- Valores seed:
  - **Todos**
  - **Activo**
  - **Con caso abierto**
  - **Con saldo pendiente**
  - **Pendiente de retiro**
  - **Sin actividad reciente**
- Tooltip: **Filtrar clientes según su relación actual con el negocio**

### Filtro de canal preferido
- Control: `ComboBox<String>`
- Label asociado: **Canal preferido**
- Valores seed:
  - **Todos**
  - **WhatsApp**
  - **Llamada**
  - **Mensaje interno**
  - **Indistinto**
- Tooltip: **Filtrar clientes según su canal preferido de comunicación**

### Filtro de tipo de relación
- Control: `ComboBox<String>`
- Label asociado: **Relación**
- Valores seed:
  - **Todas**
  - **Solo técnico**
  - **Solo comercial**
  - **Mixta**
- Tooltip: **Filtrar clientes según su relación predominante con el negocio**

### Filtro de sucursal
- Control: `ComboBox<String>`
- Label asociado: **Sucursal**
- Valores seed:
  - **Todas**
  - **Matriz Centro**
  - **Norte Mall**
  - **Sur Express**
- Tooltip: **Filtrar clientes por sucursal o punto de atención**

### Filtro de fecha
- Control: `DatePicker`
- Label asociado: **Fecha**
- Tooltip: **Consultar actividad reciente del cliente en una fecha concreta**

### Opción rápida
- Control: `CheckBox`
- Texto exacto: **Solo con casos o saldos activos**
- Tooltip: **Mostrar únicamente clientes que requieren atención operativa inmediata**

### Botón limpiar
- Control: `Button`
- Texto exacto: **Limpiar filtros**
- Tooltip: **Restablecer la búsqueda y todos los filtros del módulo**

---

## 7. Cuerpo principal del módulo

## Contenedor recomendado
**SplitPane** horizontal en la región `center` del `BorderPane` raíz.

### Distribución principal
- panel izquierdo: directorio de clientes y tabla principal
- panel derecho: resumen persistente del cliente seleccionado

### Proporción sugerida
- panel izquierdo: 68%
- panel derecho: 32%

---

## 8. Panel izquierdo del cuerpo principal

## Contenedor recomendado
**BorderPane**

### Estructura interna
- `top`: resumen ligero de resultados y acciones rápidas
- `center`: `TableView` principal de clientes
- `bottom`: pie de paginación y resumen de cantidad

---

## 9. Franja superior del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos recomendados
- `Label`: **Directorio de clientes**
- `Label`: **18 clientes visibles**
- `Region` expansora para empujar acciones a la derecha
- `Button`: **Abrir ficha completa**

### Tooltips sugeridos
- Directorio de clientes: **Listado principal de clientes visibles según los filtros actuales**
- 18 clientes visibles: **Cantidad visible de clientes según la consulta actual**
- Abrir ficha completa: **Abrir el formulario detallado del cliente seleccionado**

---

## 10. TableView principal de clientes

## Función
Ser la pieza dominante del módulo y permitir una lectura rápida de quién es el cliente y qué relación activa tiene con AppDemo.

## Contenedor
`TableView<ClientesRowModel>`

### Columnas oficiales
- Cliente
- Teléfono
- Último equipo
- Último caso
- Estado
- Canal preferido
- Último movimiento
- Responsable

### Seeds oficiales
1. Sofía Ramírez | 0991234567 | iPhone 11 | RP-001 | Activo | WhatsApp | Reparación en curso | Ana Vera
2. Carlos Mendoza | 0987654321 | Samsung A54 | ET-002 | Con saldo pendiente | WhatsApp | Entrega bloqueada | Caja Matriz
3. Diana Vélez | 0971112233 | Redmi Note 12 | ET-003 | Pendiente de retiro | Llamada | Equipo listo | Carlos Mendoza
4. Ana Vera | 0962223344 | iPad 9 | DG-004 | Con caso abierto | WhatsApp | Diagnóstico activo | Laura Gómez
5. María León | 0953334455 | iPhone XR | VT-005 | Sin actividad reciente | Indistinto | Venta anulada | Ana Vera

### Tooltip general de la tabla
**Seleccione un cliente para consultar su ficha, equipos asociados, historial técnico, historial comercial y situación actual**

### Regla visual
Esta tabla debe ser la pieza dominante del módulo, más importante que cualquier bloque secundario.

---

## 11. Pie del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos sugeridos
- `Label`: **Mostrando 5 de 18 clientes**
- `Label`: **Página 1 de 4**
- `Button`: **Anterior**
- `Button`: **Siguiente**

### Tooltips
- Mostrando 5 de 18 clientes: **Resumen de resultados visibles según la consulta actual**
- Página 1 de 4: **Página actual dentro del directorio de clientes**
- Anterior: **Ir a la página anterior de resultados**
- Siguiente: **Ir a la página siguiente de resultados**

### Regla técnica
La paginación debe ser obligatoria si el directorio tiene suficiente volumen de seeds.

---

## 12. Panel derecho del cuerpo principal

## Contenedor recomendado
**ScrollPane** con un **VBox** interno llamado conceptualmente `clientesSummaryPanel`.

## Función
Mantener visible el contexto relacional del cliente seleccionado y dejar clara su situación actual dentro del negocio.

### Subbloques internos
1. Resumen general del cliente
2. Contacto y preferencias
3. Equipo y caso más reciente
4. Historial comercial resumido
5. Estado económico y operativo
6. Acciones rápidas

---

## 13. Subbloque: Resumen general del cliente

## Contenedor recomendado
**VBox**

### Campos visibles
- Cliente
- Estado general
- Última actividad
- Responsable actual

### Seeds sugeridos
- Cliente: **Carlos Mendoza**
- Estado general: **Con saldo pendiente**
- Última actividad: **Entrega bloqueada por saldo**
- Responsable actual: **Caja Matriz**

---

## 14. Subbloque: Contacto y preferencias

## Contenedor recomendado
**GridPane**

### Campos visibles
- Teléfono
- WhatsApp
- Canal preferido
- Observación de trato

### Seeds sugeridos
- Teléfono: **0987654321**
- WhatsApp: **0987654321**
- Canal preferido: **WhatsApp**
- Observación de trato: **Responde mejor en horas de la tarde**

### Regla visual
Este bloque debe sentirse útil para operación diaria, no como libreta decorativa.

---

## 15. Subbloque: Equipo y caso más reciente

## Contenedor recomendado
**GridPane**

### Campos visibles
- Último equipo
- IMEI / Serial
- Último caso técnico
- Estado del caso

### Seeds sugeridos
- Último equipo: **Samsung A54**
- IMEI / Serial: **R58W****442**
- Último caso técnico: **ET-002**
- Estado del caso: **Pendiente de pago antes de entrega**

---

## 16. Subbloque: Historial comercial resumido

## Contenedor recomendado
**VBox**

### Campos visibles
- Última compra
- Producto frecuente
- Último monto
- Venta ligada a caso

### Seeds sugeridos
- Última compra: **Cable USB-C**
- Producto frecuente: **Cargador 20W**
- Último monto: **$ 6.50**
- Venta ligada a caso: **Sí**

---

## 17. Subbloque: Estado económico y operativo

## Contenedor recomendado
**GridPane**

### Campos visibles
- Saldo pendiente
- Caso abierto
- Aviso reciente
- Siguiente acción sugerida

### Seeds sugeridos
- Saldo pendiente: **$ 15.00**
- Caso abierto: **Sí**
- Aviso reciente: **Sin respuesta**
- Siguiente acción sugerida: **Cobrar saldo y confirmar retiro**

---

## 18. Subbloque: Acciones rápidas

## Contenedor recomendado
**VBox** o `HBox` apilado según el espacio.

### Botones oficiales
- `Button`: **Abrir ficha**
- `Button`: **Ver equipos**
- `Button`: **Ver historial técnico**
- `Button`: **Ver compras**
- `Button`: **Abrir notificaciones**
- `Button`: **Abrir caja**

### Tooltips
- Abrir ficha: **Abrir la ficha completa del cliente seleccionado**
- Ver equipos: **Consultar los equipos asociados al cliente**
- Ver historial técnico: **Consultar los casos, diagnósticos y reparaciones del cliente**
- Ver compras: **Consultar el historial comercial y ventas relacionadas**
- Abrir notificaciones: **Abrir el módulo Notificaciones con el cliente seleccionado**
- Abrir caja: **Abrir el módulo Caja con los movimientos relacionados al cliente**

---

## 19. Vista o subvista de formulario de clientes

Aunque el directorio sea la vista por defecto, el módulo debe contemplar una ficha principal del cliente.

## Contenedor recomendado del formulario
**ScrollPane** con un **VBox** interno y bloques organizados en `GridPane`.

### Estructura interna del formulario
1. Datos generales
2. Preferencias de contacto
3. Equipos asociados
4. Historial técnico resumido
5. Historial comercial resumido
6. Estado actual y seguimiento

---

## 20. Bloque 1 del formulario: Datos generales

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Nombre completo
- Teléfono
- WhatsApp
- Correo opcional
- Dirección opcional

### Controles sugeridos
- `TextField` para nombre completo
- `TextField` para teléfono
- `TextField` para WhatsApp
- `TextField` para correo opcional
- `TextArea` corta para dirección opcional

### Regla conceptual
Este bloque debe ser simple y útil, sin parecer ficha burocrática pesada.

---

## 21. Bloque 2 del formulario: Preferencias de contacto

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Canal preferido
- Horario sugerido
- Observación de trato

### Controles sugeridos
- `ComboBox<String>` para canal preferido
- `TextField` para horario sugerido
- `TextArea` para observación de trato

### Valores seed sugeridos de canal preferido
- **WhatsApp**
- **Llamada**
- **Mensaje interno**
- **Indistinto**

---

## 22. Bloque 3 del formulario: Equipos asociados

## Contenedor recomendado
**VBox** con una `TableView` interna simple o lista técnica de equipos.

### Campos recomendados por equipo
- Tipo de equipo
- Marca
- Modelo
- IMEI / Serial
- Observación del dispositivo

### Controles sugeridos
- `ComboBox<String>` para tipo de equipo
- `TextField` para marca
- `TextField` para modelo
- `TextField` para IMEI o serial
- `TextArea` corta para observación del dispositivo

### Regla conceptual
Este bloque es lo que diferencia el módulo Clientes de una agenda normal.

---

## 23. Bloque 4 del formulario: Historial técnico resumido

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Último caso
- Último diagnóstico
- Última reparación
- Último retiro

### Controles sugeridos
- `Label` o `TextField` de solo lectura para referencias y estados
- `TextArea` corta para observación técnica resumida

### Regla conceptual
Aquí se debe recordar la relación técnica del cliente sin desplazar al usuario a otros módulos todavía.

---

## 24. Bloque 5 del formulario: Historial comercial resumido

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Última compra
- Producto frecuente
- Último monto
- Venta ligada a caso

### Controles sugeridos
- `Label` o `TextField` de solo lectura para datos resumidos
- `CheckBox` o `Label` para indicar si hubo relación con caso técnico

### Regla conceptual
Este bloque conecta la dimensión comercial con la ficha del cliente.

---

## 25. Bloque 6 del formulario: Estado actual y seguimiento

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Estado actual
- Caso abierto
- Saldo pendiente
- Aviso reciente
- Siguiente paso

### Controles sugeridos
- `ComboBox<String>` para estado actual
- `CheckBox` para caso abierto
- `TextField` para saldo pendiente
- `TextField` o `Label` para aviso reciente
- `TextArea` corta para siguiente paso

### Valores seed sugeridos de estado actual
- **Activo**
- **Con caso abierto**
- **Con saldo pendiente**
- **Pendiente de retiro**
- **Sin actividad reciente**

---

## 26. Botones finales del formulario

## Contenedor recomendado
**HBox**

### Botones oficiales
- `Button`: **Guardar ficha**
- `Button`: **Guardar y abrir caso**
- `Button`: **Guardar y abrir caja**
- `Button`: **Cancelar**

### Tooltips
- Guardar ficha: **Guardar la información actual del cliente**
- Guardar y abrir caso: **Guardar la ficha y abrir un flujo técnico relacionado**
- Guardar y abrir caja: **Guardar la ficha y abrir los movimientos económicos del cliente**
- Cancelar: **Cerrar el formulario sin guardar cambios**

---

## 27. Submódulos conceptuales oficiales dentro del módulo Clientes

Aunque visualmente viva como un solo módulo, sus áreas conceptuales oficiales son estas:
- Directorio de clientes
- Ficha general del cliente
- Equipos asociados
- Historial técnico
- Historial comercial
- Comunicación y preferencias
- Resumen económico y relación activa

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
No usar `TabPane` ni estructuras más complejas en esta primera versión. La lectura debe ser lineal, relacional y administrativa.

---

## 29. Textos oficiales del módulo Clientes

### Labels y títulos
- Clientes
- Directorio general, equipos asociados, historial técnico, historial comercial y seguimiento activo
- Buscar
- Estado
- Canal preferido
- Relación
- Sucursal
- Fecha
- Solo con casos o saldos activos
- Directorio de clientes
- Cliente
- Teléfono
- Último equipo
- Último caso
- Último movimiento
- Responsable
- Estado general
- Última actividad
- Observación de trato
- IMEI / Serial
- Estado del caso
- Última compra
- Producto frecuente
- Saldo pendiente
- Aviso reciente
- Siguiente acción sugerida
- Correo opcional
- Dirección opcional
- Horario sugerido

### Botones
- Actualizar clientes
- Exportar directorio
- Abrir ficha
- Limpiar filtros
- Abrir ficha completa
- Ver equipos
- Ver historial técnico
- Ver compras
- Abrir notificaciones
- Abrir caja
- Guardar ficha
- Guardar y abrir caso
- Guardar y abrir caja
- Cancelar

---

## 30. Reglas visuales específicas del módulo Clientes

- el directorio de clientes debe ser la pieza dominante del módulo
- el panel derecho debe mantener contexto relacional, estado actual y siguiente acción del cliente seleccionado
- el formulario debe dividirse en bloques claros y secuenciales
- la diferencia entre historial técnico y comercial debe ser evidente
- el bloque de equipos asociados debe sentirse importante
- la prioridad visual debe estar en la relación activa con el negocio y no en decoración
- no abusar de paneles redondeados ni tarjetas infantiles
- el módulo debe sentirse administrativo, útil y sobrio

---

## 31. Relación del módulo Clientes con otros módulos

Clientes debe conectarse conceptualmente con:
- Recepción técnica
- Diagnóstico
- Reparaciones
- Entrega
- Caja
- Notificaciones
- Venta rápida
- Reportes

Su trabajo es mantener una visión unificada de la persona, sus equipos, sus casos y su relación económica-comercial con AppDemo.

---

## 32. Decisión escrita en piedra

El módulo Clientes de AppDemo debe construirse como una vista administrativo-relacional con `BorderPane` raíz, encabezado superior en `VBox`, filtros en `FlowPane`, un `SplitPane` central con `TableView` de clientes a la izquierda y resumen contextual en `ScrollPane/VBox` a la derecha, además de una ficha interna organizada mediante `ScrollPane` y bloques en `GridPane`.

---

## 33. Cierre

Este módulo debe transmitir que AppDemo no solo guarda teléfonos. Cada cliente debe tener una ficha útil, conectada con equipos, historial técnico, historial comercial, comunicación y estado actual dentro del negocio, todo dentro de una aplicación desktop ordenada y autocontenida.

