# Lienzo del módulo Notificaciones para AppDemo en JavaFX

## 1. Identidad del módulo

### Nombre oficial del módulo en el menú
**Notificaciones**

### Texto visible del botón del sidebar
**Notificaciones**

### Tooltip del botón del sidebar
**Consultar avisos al cliente, recordatorios, seguimiento de respuesta y trazabilidad de comunicaciones**

### Ícono conceptual
Campana, mensaje, aviso o recordatorio operativo.

### Título visible en pantalla
**Notificaciones**

### Subtítulo visible en pantalla
**Avisos de estado técnico, recordatorios de retiro, seguimiento de respuesta y cierre de comunicaciones**

### Tipo de módulo
Módulo administrativo-operativo de comunicación y seguimiento.

### Objetivo del módulo
Permitir que AppDemo controle con claridad qué clientes deben ser avisados, qué avisos ya fueron enviados, qué casos siguen sin respuesta y qué seguimiento corresponde realizar según el estado técnico, económico o de entrega del caso.

---

## 2. Rol del módulo dentro de la arquitectura GUI

Notificaciones no debe sentirse como un chat ni como una app de mensajería. Debe verse como el punto donde el negocio registra, organiza y controla los avisos ligados a cada caso técnico o venta.

### Regla arquitectónica principal
Cuando el usuario entre al módulo Notificaciones, la región central principal del sistema debe reemplazarse por una vista completa llamada conceptualmente:
**NotificacionesView**

### Filosofía de diseño
Este módulo debe transmitir:
- seguimiento claro
- orden en la comunicación
- relación directa con el caso técnico
- control de respuesta del cliente
- trazabilidad de avisos sin depender de memoria

### Qué no debe hacer
- no debe intentar ser WhatsApp dentro del sistema
- no debe convertirse en bandeja de soporte general
- no debe mezclar toda la lógica del caso técnico dentro del mensaje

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
- `Label` principal: **Notificaciones**
- `Label` secundaria: **Avisos de estado técnico, recordatorios de retiro, seguimiento de respuesta y cierre de comunicaciones**

### Zona derecha
Un **HBox** con:
- `Button` secundario: **Actualizar avisos**
- `Button` secundario: **Exportar historial**
- `Button` principal: **Abrir notificación**

## Controles exactos

### Label principal
- Control: `Label`
- Texto exacto: **Notificaciones**

### Label secundaria
- Control: `Label`
- Texto exacto: **Avisos de estado técnico, recordatorios de retiro, seguimiento de respuesta y cierre de comunicaciones**

### Botón secundario 1
- Control: `Button`
- Texto exacto: **Actualizar avisos**
- Tooltip: **Recargar las notificaciones visibles en la bandeja**

### Botón secundario 2
- Control: `Button`
- Texto exacto: **Exportar historial**
- Tooltip: **Exportar la vista visible de comunicaciones y seguimiento**

### Botón principal
- Control: `Button`
- Texto exacto: **Abrir notificación**
- Tooltip: **Abrir la ficha del aviso o seguimiento seleccionado**

---

## 6. Franja inferior del encabezado: filtros principales

## Contenedor recomendado
**FlowPane**

## Función
Permitir localizar avisos pendientes, enviados, sin respuesta o ligados a retiro, aprobación o pago.

## Controles recomendados

### Búsqueda principal
- Control: `TextField`
- Label asociado: **Buscar**
- Placeholder exacto: **Caso, cliente, motivo, canal o responsable**
- Tooltip: **Buscar notificaciones por referencia, cliente, motivo del aviso o texto relacionado**

### Filtro de estado
- Control: `ComboBox<String>`
- Label asociado: **Estado**
- Valores seed:
  - **Todos**
  - **Pendiente**
  - **Lista para enviar**
  - **Enviada**
  - **Leída**
  - **Sin respuesta**
  - **Atendida**
  - **Reintento**
  - **Cerrada**
- Tooltip: **Filtrar avisos según el estado actual de la comunicación**

### Filtro de tipo de aviso
- Control: `ComboBox<String>`
- Label asociado: **Tipo**
- Valores seed:
  - **Todos**
  - **Estado técnico**
  - **Aprobación**
  - **Equipo listo**
  - **Saldo pendiente**
  - **Recordatorio de retiro**
- Tooltip: **Filtrar según el motivo principal de la notificación**

### Filtro de canal
- Control: `ComboBox<String>`
- Label asociado: **Canal**
- Valores seed:
  - **Todos**
  - **WhatsApp**
  - **Llamada**
  - **Interno**
  - **Sin aviso**
- Tooltip: **Filtrar notificaciones según el canal utilizado o previsto**

### Filtro de sucursal
- Control: `ComboBox<String>`
- Label asociado: **Sucursal**
- Valores seed:
  - **Todas**
  - **Matriz Centro**
  - **Norte Mall**
  - **Sur Express**
- Tooltip: **Filtrar avisos por sucursal**

### Filtro de fecha
- Control: `DatePicker`
- Label asociado: **Fecha**
- Tooltip: **Consultar notificaciones en una fecha concreta**

### Opción rápida
- Control: `CheckBox`
- Texto exacto: **Solo sin respuesta o con reintento**
- Tooltip: **Mostrar únicamente avisos que requieren seguimiento inmediato**

### Botón limpiar
- Control: `Button`
- Texto exacto: **Limpiar filtros**
- Tooltip: **Restablecer la búsqueda y todos los filtros del módulo**

---

## 7. Cuerpo principal del módulo

## Contenedor recomendado
**SplitPane** horizontal en la región `center` del `BorderPane` raíz.

### Distribución principal
- panel izquierdo: bandeja de notificaciones y tabla principal
- panel derecho: resumen persistente de la notificación seleccionada

### Proporción sugerida
- panel izquierdo: 68%
- panel derecho: 32%

---

## 8. Panel izquierdo del cuerpo principal

## Contenedor recomendado
**BorderPane**

### Estructura interna
- `top`: resumen ligero de resultados y acciones rápidas
- `center`: `TableView` principal de notificaciones
- `bottom`: pie de paginación y resumen de cantidad

---

## 9. Franja superior del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos recomendados
- `Label`: **Bandeja de notificaciones**
- `Label`: **16 avisos visibles**
- `Region` expansora para empujar acciones a la derecha
- `Button`: **Abrir ficha de aviso**

### Tooltips sugeridos
- Bandeja de notificaciones: **Listado principal de avisos, recordatorios y seguimientos visibles**
- 16 avisos visibles: **Cantidad visible de notificaciones según los filtros actuales**
- Abrir ficha de aviso: **Abrir el formulario detallado del aviso seleccionado**

---

## 10. TableView principal de notificaciones

## Función
Ser la pieza dominante del módulo y permitir una lectura rápida de qué clientes deben ser contactados, qué avisos fueron enviados y qué seguimiento falta.

## Contenedor
`TableView<NotificacionesRowModel>`

### Columnas oficiales
- Aviso
- Cliente
- Caso
- Tipo
- Canal
- Estado
- Fecha y hora
- Responsable

### Seeds oficiales
1. NT-001 | Sofía Ramírez | DG-001 | Estado técnico | WhatsApp | Enviada | 16/04/2026 09:30 | Ana Vera
2. NT-002 | Carlos Mendoza | ET-002 | Saldo pendiente | WhatsApp | Sin respuesta | 16/04/2026 10:15 | Caja Matriz
3. NT-003 | Diana Vélez | ET-003 | Equipo listo | Llamada | Atendida | 15/04/2026 17:40 | Carlos Mendoza
4. NT-004 | María León | DG-005 | Aprobación | WhatsApp | Pendiente | 16/04/2026 11:00 | Laura Gómez
5. NT-005 | Ana Vera | ET-004 | Recordatorio de retiro | WhatsApp | Reintento | 16/04/2026 11:20 | Ana Vera

### Tooltip general de la tabla
**Seleccione un aviso para consultar el motivo, el caso relacionado, la respuesta del cliente y la siguiente acción sugerida**

### Regla visual
Esta tabla debe ser la pieza dominante del módulo, más importante que cualquier bloque secundario.

---

## 11. Pie del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos sugeridos
- `Label`: **Mostrando 5 de 16 notificaciones**
- `Label`: **Página 1 de 4**
- `Button`: **Anterior**
- `Button`: **Siguiente**

### Tooltips
- Mostrando 5 de 16 notificaciones: **Resumen de resultados visibles según la consulta actual**
- Página 1 de 4: **Página actual dentro de la bandeja de notificaciones**
- Anterior: **Ir a la página anterior de resultados**
- Siguiente: **Ir a la página siguiente de resultados**

### Regla técnica
La paginación debe ser obligatoria si la bandeja tiene suficiente volumen de seeds.

---

## 12. Panel derecho del cuerpo principal

## Contenedor recomendado
**ScrollPane** con un **VBox** interno llamado conceptualmente `notificacionesSummaryPanel`.

## Función
Mantener visible el contexto del aviso seleccionado y dejar clara la acción comunicacional pendiente o realizada.

### Subbloques internos
1. Resumen del aviso
2. Relación con el caso
3. Canal y envío
4. Respuesta del cliente
5. Próximo paso
6. Acciones rápidas

---

## 13. Subbloque: Resumen del aviso

## Contenedor recomendado
**VBox**

### Campos visibles
- Aviso
- Cliente
- Tipo de notificación
- Estado
- Responsable

### Seeds sugeridos
- Aviso: **NT-002**
- Cliente: **Carlos Mendoza**
- Tipo de notificación: **Saldo pendiente**
- Estado: **Sin respuesta**
- Responsable: **Caja Matriz**

---

## 14. Subbloque: Relación con el caso

## Contenedor recomendado
**GridPane**

### Campos visibles
- Caso relacionado
- Estado del caso
- Motivo del aviso
- Observación interna

### Seeds sugeridos
- Caso relacionado: **ET-002**
- Estado del caso: **Pendiente de pago**
- Motivo del aviso: **Saldo pendiente antes de entregar**
- Observación interna: **Cliente aún no confirma hora de retiro**

### Regla visual
Este bloque debe explicar claramente por qué existe la notificación.

---

## 15. Subbloque: Canal y envío

## Contenedor recomendado
**GridPane**

### Campos visibles
- Canal
- Fecha y hora de envío
- Plantilla usada
- Intento actual

### Seeds sugeridos
- Canal: **WhatsApp**
- Fecha y hora de envío: **16/04/2026 10:15**
- Plantilla usada: **Saldo pendiente**
- Intento actual: **2**

---

## 16. Subbloque: Respuesta del cliente

## Contenedor recomendado
**VBox**

### Campos visibles
- Respondió
- Respuesta breve
- Fecha de respuesta
- Seguimiento requerido

### Seeds sugeridos
- Respondió: **No**
- Respuesta breve: **Sin respuesta aún**
- Fecha de respuesta: **No aplica**
- Seguimiento requerido: **Sí**

---

## 17. Subbloque: Próximo paso

## Contenedor recomendado
**VBox**

### Campos visibles
- Acción sugerida
- Prioridad
- Cierre del aviso

### Seeds sugeridos
- Acción sugerida: **Reintentar aviso y revisar caja antes de liberar equipo**
- Prioridad: **Alta**
- Cierre del aviso: **No**

---

## 18. Subbloque: Acciones rápidas

## Contenedor recomendado
**VBox** o `HBox` apilado según el espacio.

### Botones oficiales
- `Button`: **Abrir caso**
- `Button`: **Enviar aviso**
- `Button`: **Reintentar**
- `Button`: **Marcar atendido**
- `Button`: **Marcar sin respuesta**
- `Button`: **Abrir plantilla**

### Tooltips
- Abrir caso: **Abrir el caso técnico o económico relacionado con esta notificación**
- Enviar aviso: **Registrar el envío del aviso seleccionado**
- Reintentar: **Registrar un nuevo intento de contacto para este aviso**
- Marcar atendido: **Marcar la comunicación como respondida o resuelta**
- Marcar sin respuesta: **Actualizar el aviso como pendiente de seguimiento**
- Abrir plantilla: **Abrir o consultar la plantilla asociada al aviso seleccionado**

---

## 19. Vista o subvista de formulario de notificación

Aunque la bandeja sea la vista por defecto, el módulo debe contemplar un formulario principal de aviso y seguimiento.

## Contenedor recomendado del formulario
**ScrollPane** con un **VBox** interno y bloques organizados en `GridPane`.

### Estructura interna del formulario
1. Resumen del caso
2. Motivo del aviso
3. Canal y envío
4. Contenido del mensaje
5. Respuesta o seguimiento
6. Cierre de notificación

---

## 20. Bloque 1 del formulario: Resumen del caso

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Aviso
- Cliente
- Caso
- Equipo
- Estado actual del caso

### Controles sugeridos
- `Label` para referencia
- `Label` para cliente
- `Label` para caso
- `Label` para equipo
- `Label` para estado actual del caso

### Regla conceptual
Este bloque debe dejar claro a qué historia del negocio pertenece el aviso.

---

## 21. Bloque 2 del formulario: Motivo del aviso

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Tipo de notificación
- Prioridad
- Gatillo del aviso
- Observación interna

### Controles sugeridos
- `ComboBox<String>` para tipo de notificación
- `ComboBox<String>` para prioridad
- `TextField` para gatillo del aviso
- `TextArea` para observación interna

### Valores seed sugeridos de tipo de notificación
- **Estado técnico**
- **Aprobación**
- **Equipo listo**
- **Saldo pendiente**
- **Recordatorio de retiro**

### Valores seed sugeridos de prioridad
- **Alta**
- **Media**
- **Baja**

---

## 22. Bloque 3 del formulario: Canal y envío

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Canal
- Fecha y hora de envío
- Responsable
- Plantilla usada

### Controles sugeridos
- `ComboBox<String>` para canal
- `DatePicker` para fecha
- `TextField` o `Label` para hora
- `ComboBox<String>` para responsable
- `ComboBox<String>` para plantilla usada

### Valores seed sugeridos de canal
- **WhatsApp**
- **Llamada**
- **Interno**
- **Sin aviso**

---

## 23. Bloque 4 del formulario: Contenido del mensaje

## Contenedor recomendado
**VBox**

### Campos recomendados
- Plantilla base
- Mensaje final visible
- Observación del operador

### Controles sugeridos
- `TextArea` para plantilla base
- `TextArea` para mensaje final visible
- `TextArea` corta para observación del operador

### Regla conceptual
Este bloque debe sentirse como trazabilidad del contenido, no como editor de mensajería complejo.

---

## 24. Bloque 5 del formulario: Respuesta o seguimiento

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Respondió
- Respuesta breve
- Reintento requerido
- Fecha de seguimiento

### Controles sugeridos
- `CheckBox` para respondió
- `TextArea` corta para respuesta breve
- `CheckBox` para reintento requerido
- `DatePicker` para fecha de seguimiento

### Regla conceptual
Aquí se registra si el aviso cumplió su función o si requiere nueva acción.

---

## 25. Bloque 6 del formulario: Cierre de notificación

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Estado final del aviso
- Atendida
- Sin respuesta
- Cerrada
- Ligada a retiro o pago
- Nota final

### Controles sugeridos
- `ComboBox<String>` para estado final
- `CheckBox` para atendida
- `CheckBox` para sin respuesta
- `CheckBox` para cerrada
- `CheckBox` para ligada a retiro o pago
- `TextArea` para nota final

### Valores seed sugeridos de estado final
- **Pendiente**
- **Enviada**
- **Leída**
- **Sin respuesta**
- **Atendida**
- **Reintento**
- **Cerrada**

---

## 26. Botones finales del formulario

## Contenedor recomendado
**HBox**

### Botones oficiales
- `Button`: **Guardar aviso**
- `Button`: **Guardar y enviar**
- `Button`: **Guardar y cerrar**
- `Button`: **Cancelar**

### Tooltips
- Guardar aviso: **Registrar la notificación sin marcarla aún como enviada**
- Guardar y enviar: **Registrar la notificación y marcarla como enviada**
- Guardar y cerrar: **Cerrar completamente la notificación seleccionada**
- Cancelar: **Cerrar el formulario sin guardar cambios**

---

## 27. Submódulos conceptuales oficiales dentro del módulo Notificaciones

Aunque visualmente viva como un solo módulo, sus áreas conceptuales oficiales son estas:
- Bandeja de notificaciones
- Avisos de estado técnico
- Avisos de retiro y recordatorios
- Avisos económicos
- Plantillas de mensajes
- Seguimiento y reintentos
- Historial de comunicaciones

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

## 29. Textos oficiales del módulo Notificaciones

### Labels y títulos
- Notificaciones
- Avisos de estado técnico, recordatorios de retiro, seguimiento de respuesta y cierre de comunicaciones
- Buscar
- Estado
- Tipo
- Canal
- Sucursal
- Fecha
- Solo sin respuesta o con reintento
- Bandeja de notificaciones
- Aviso
- Cliente
- Caso
- Fecha y hora
- Responsable
- Tipo de notificación
- Estado actual del caso
- Motivo del aviso
- Plantilla usada
- Respuesta breve
- Seguimiento requerido
- Acción sugerida
- Observación interna
- Nota final

### Botones
- Actualizar avisos
- Exportar historial
- Abrir notificación
- Limpiar filtros
- Abrir ficha de aviso
- Abrir caso
- Enviar aviso
- Reintentar
- Marcar atendido
- Marcar sin respuesta
- Abrir plantilla
- Guardar aviso
- Guardar y enviar
- Guardar y cerrar
- Cancelar

---

## 30. Reglas visuales específicas del módulo Notificaciones

- la bandeja de notificaciones debe ser la pieza dominante del módulo
- el panel derecho debe mantener contexto del aviso, el caso relacionado y la respuesta del cliente
- el formulario debe dividirse en bloques claros y secuenciales
- la diferencia entre pendiente, enviada, sin respuesta y cerrada debe verse con mucha claridad
- el motivo del aviso debe sentirse relevante para el negocio y no genérico
- la prioridad visual debe estar en el seguimiento operativo y no en decoración
- no abusar de paneles redondeados ni tarjetas infantiles
- el módulo debe sentirse administrativo, claro y útil para trabajo diario

---

## 31. Relación del módulo Notificaciones con otros módulos

Notificaciones debe conectarse conceptualmente con:
- Recepción técnica
- Diagnóstico
- Entrega
- Caja
- Clientes
- Reportes

Su trabajo es convertir eventos del negocio en avisos claros, trazables y operativamente útiles.

---

## 32. Decisión escrita en piedra

El módulo Notificaciones de AppDemo debe construirse como una vista administrativo-operativa con `BorderPane` raíz, encabezado superior en `VBox`, filtros en `FlowPane`, un `SplitPane` central con `TableView` de avisos a la izquierda y resumen contextual en `ScrollPane/VBox` a la derecha, además de un formulario interno de seguimiento organizado mediante `ScrollPane` y bloques en `GridPane`.

---

## 33. Cierre

Este módulo debe transmitir que AppDemo no depende de acordarse después a quién había que avisarle. Cada caso puede generar avisos claros, con motivo, canal, estado, seguimiento y cierre, todo dentro de una aplicación desktop ordenada y autocontenida.