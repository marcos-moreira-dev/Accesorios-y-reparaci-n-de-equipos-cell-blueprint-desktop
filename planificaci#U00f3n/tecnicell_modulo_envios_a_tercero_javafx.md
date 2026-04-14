# Lienzo del módulo Envíos a tercero para AppDemo en JavaFX

## 1. Identidad del módulo

### Nombre oficial del módulo en el menú
**Envíos a tercero**

### Texto visible del botón del sidebar
**Envíos a tercero**

### Tooltip del botón del sidebar
**Controlar trabajos derivados a técnicos o proveedores externos, su seguimiento, retorno y trazabilidad operativa**

### Ícono conceptual
Envío, derivación externa, proveedor técnico o trabajo fuera del local.

### Título visible en pantalla
**Envíos a tercero**

### Subtítulo visible en pantalla
**Derivación controlada de casos, seguimiento externo, costos y retorno del trabajo al flujo interno**

### Tipo de módulo
Módulo técnico-operativo de derivación y seguimiento externo.

### Objetivo del módulo
Permitir que AppDemo controle con claridad qué casos fueron enviados a terceros, por qué motivo salieron del local, quién los recibió, cuál es su estado actual, cuándo deberían volver, cuánto cuestan y qué debe ocurrir cuando retornan.

---

## 2. Rol del módulo dentro de la arquitectura GUI

Envíos a tercero no debe sentirse como una nota interna improvisada ni como un comentario perdido dentro de Reparaciones. Debe verse como el punto donde la empresa mantiene control sobre los trabajos que salen del entorno interno.

### Regla arquitectónica principal
Cuando el usuario entre al módulo Envíos a tercero, la región central principal del sistema debe reemplazarse por una vista completa llamada conceptualmente:
**EnviosTerceroView**

### Filosofía de diseño
Este módulo debe transmitir:
- trazabilidad del trabajo externo
- claridad de responsabilidad
- control de tiempos y retorno
- visibilidad del impacto sobre el cliente
- orden incluso cuando el trabajo sale del local

### Qué no debe hacer
- no debe reemplazar Reparaciones
- no debe convertirse en módulo contable pesado
- no debe sentirse como CRM completo de proveedores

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
- `Label` principal: **Envíos a tercero**
- `Label` secundaria: **Derivación controlada de casos, seguimiento externo, costos y retorno del trabajo al flujo interno**

### Zona derecha
Un **HBox** con:
- `Button` secundario: **Actualizar envíos**
- `Button` secundario: **Exportar derivaciones**
- `Button` principal: **Abrir derivación**

## Controles exactos

### Label principal
- Control: `Label`
- Texto exacto: **Envíos a tercero**

### Label secundaria
- Control: `Label`
- Texto exacto: **Derivación controlada de casos, seguimiento externo, costos y retorno del trabajo al flujo interno**

### Botón secundario 1
- Control: `Button`
- Texto exacto: **Actualizar envíos**
- Tooltip: **Recargar las derivaciones visibles en la bandeja del módulo**

### Botón secundario 2
- Control: `Button`
- Texto exacto: **Exportar derivaciones**
- Tooltip: **Exportar la vista visible de envíos a tercero y su seguimiento**

### Botón principal
- Control: `Button`
- Texto exacto: **Abrir derivación**
- Tooltip: **Abrir la ficha o formulario del envío externo seleccionado**

---

## 6. Franja inferior del encabezado: filtros principales

## Contenedor recomendado
**FlowPane**

## Función
Permitir localizar casos enviados, retrasados, retornados o pendientes de gestión externa.

## Controles recomendados

### Búsqueda principal
- Control: `TextField`
- Label asociado: **Buscar**
- Placeholder exacto: **Envío, caso, cliente, tercero o motivo**
- Tooltip: **Buscar derivaciones por referencia, caso técnico, cliente, tercero responsable o texto relacionado**

### Filtro de estado
- Control: `ComboBox<String>`
- Label asociado: **Estado**
- Valores seed:
  - **Todos**
  - **Pendiente de envío**
  - **Enviado**
  - **Recibido por tercero**
  - **En proceso externo**
  - **Listo para retorno**
  - **Retornado**
  - **Retrasado**
  - **Cancelado**
- Tooltip: **Filtrar envíos según su situación actual en el flujo externo**

### Filtro de motivo
- Control: `ComboBox<String>`
- Label asociado: **Motivo**
- Valores seed:
  - **Todos**
  - **Servicio especializado**
  - **Pieza o proceso externo**
  - **Capacidad insuficiente**
  - **Validación especializada**
  - **Otro**
- Tooltip: **Filtrar derivaciones según la razón principal por la que salieron del local**

### Filtro de tercero
- Control: `ComboBox<String>`
- Label asociado: **Tercero**
- Valores seed:
  - **Todos**
  - **MicroSoldadura Centro**
  - **Técnico Externo Norte**
  - **Laboratorio Móvil GYE**
- Tooltip: **Filtrar los casos según el proveedor o técnico externo responsable**

### Filtro de sucursal
- Control: `ComboBox<String>`
- Label asociado: **Sucursal**
- Valores seed:
  - **Todas**
  - **Matriz Centro**
  - **Norte Mall**
  - **Sur Express**
- Tooltip: **Filtrar derivaciones según la sucursal de origen**

### Filtro de fecha
- Control: `DatePicker`
- Label asociado: **Fecha**
- Tooltip: **Consultar envíos externos en una fecha concreta**

### Opción rápida
- Control: `CheckBox`
- Texto exacto: **Solo retrasados o por retornar**
- Tooltip: **Mostrar únicamente casos externos que requieren atención inmediata**

### Botón limpiar
- Control: `Button`
- Texto exacto: **Limpiar filtros**
- Tooltip: **Restablecer la búsqueda y todos los filtros del módulo**

---

## 7. Cuerpo principal del módulo

## Contenedor recomendado
**SplitPane** horizontal en la región `center` del `BorderPane` raíz.

### Distribución principal
- panel izquierdo: bandeja de envíos y tabla principal
- panel derecho: resumen persistente del envío seleccionado

### Proporción sugerida
- panel izquierdo: 68%
- panel derecho: 32%

---

## 8. Panel izquierdo del cuerpo principal

## Contenedor recomendado
**BorderPane**

### Estructura interna
- `top`: resumen ligero de resultados y acciones rápidas
- `center`: `TableView` principal de envíos a tercero
- `bottom`: pie de paginación y resumen de cantidad

---

## 9. Franja superior del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos recomendados
- `Label`: **Bandeja de envíos activos**
- `Label`: **9 derivaciones visibles**
- `Region` expansora para empujar acciones a la derecha
- `Button`: **Abrir ficha externa**

### Tooltips sugeridos
- Bandeja de envíos activos: **Listado principal de casos derivados visibles según los filtros actuales**
- 9 derivaciones visibles: **Cantidad visible de envíos externos según la consulta actual**
- Abrir ficha externa: **Abrir el formulario detallado del envío externo seleccionado**

---

## 10. TableView principal de envíos a tercero

## Función
Ser la pieza dominante del módulo y permitir una lectura rápida de qué trabajos salieron, con quién están y qué riesgo operativo tienen.

## Contenedor
`TableView<EnviosTerceroRowModel>`

### Columnas oficiales
- Envío
- Caso
- Cliente
- Tercero
- Motivo
- Estado
- Fecha salida
- Retorno estimado

### Seeds oficiales
1. EXT-001 | RP-004 | Ana Vera | MicroSoldadura Centro | Servicio especializado | En proceso externo | 15/04/2026 | 18/04/2026
2. EXT-002 | DG-006 | Carlos Mendoza | Técnico Externo Norte | Validación especializada | Retrasado | 14/04/2026 | 16/04/2026
3. EXT-003 | RP-007 | Sofía Ramírez | Laboratorio Móvil GYE | Pieza o proceso externo | Enviado | 16/04/2026 | 19/04/2026
4. EXT-004 | RP-009 | Diana Vélez | MicroSoldadura Centro | Capacidad insuficiente | Retornado | 13/04/2026 | 15/04/2026
5. EXT-005 | DG-010 | María León | Técnico Externo Norte | Otro | Pendiente de envío | 16/04/2026 | 20/04/2026

### Tooltip general de la tabla
**Seleccione una derivación para consultar el tercero responsable, el motivo del envío, el costo, el seguimiento y la acción siguiente**

### Regla visual
Esta tabla debe ser la pieza dominante del módulo, más importante que cualquier bloque secundario.

---

## 11. Pie del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos sugeridos
- `Label`: **Mostrando 5 de 9 envíos**
- `Label`: **Página 1 de 2**
- `Button`: **Anterior**
- `Button`: **Siguiente**

### Tooltips
- Mostrando 5 de 9 envíos: **Resumen de resultados visibles según la consulta actual**
- Página 1 de 2: **Página actual dentro de la bandeja de envíos externos**
- Anterior: **Ir a la página anterior de resultados**
- Siguiente: **Ir a la página siguiente de resultados**

### Regla técnica
La paginación debe ser obligatoria si la bandeja tiene suficiente volumen de seeds.

---

## 12. Panel derecho del cuerpo principal

## Contenedor recomendado
**ScrollPane** con un **VBox** interno llamado conceptualmente `enviosTerceroSummaryPanel`.

## Función
Mantener visible el contexto del envío seleccionado y dejar clara su situación externa, costo y siguiente paso.

### Subbloques internos
1. Resumen del envío
2. Tercero responsable
3. Estado y fechas
4. Costos y acuerdo
5. Seguimiento y retorno
6. Acciones rápidas

---

## 13. Subbloque: Resumen del envío

## Contenedor recomendado
**VBox**

### Campos visibles
- Envío
- Caso relacionado
- Cliente
- Equipo

### Seeds sugeridos
- Envío: **EXT-002**
- Caso relacionado: **DG-006**
- Cliente: **Carlos Mendoza**
- Equipo: **Samsung A54**

---

## 14. Subbloque: Tercero responsable

## Contenedor recomendado
**GridPane**

### Campos visibles
- Tercero
- Contacto
- Tipo de servicio
- Observación de confianza

### Seeds sugeridos
- Tercero: **Técnico Externo Norte**
- Contacto: **0994445566**
- Tipo de servicio: **Validación especializada**
- Observación de confianza: **Normalmente responde en 24 horas**

### Regla visual
Este bloque debe dar entidad al tercero sin volverlo un CRM complejo.

---

## 15. Subbloque: Estado y fechas

## Contenedor recomendado
**GridPane**

### Campos visibles
- Estado actual
- Fecha de salida
- Retorno estimado
- Retraso activo

### Seeds sugeridos
- Estado actual: **Retrasado**
- Fecha de salida: **14/04/2026**
- Retorno estimado: **16/04/2026**
- Retraso activo: **Sí**

---

## 16. Subbloque: Costos y acuerdo

## Contenedor recomendado
**GridPane**

### Campos visibles
- Costo estimado externo
- Costo final externo
- Observación económica
- Impacto al cliente

### Seeds sugeridos
- Costo estimado externo: **$ 18.00**
- Costo final externo: **Pendiente**
- Observación económica: **Esperando confirmación del tercero**
- Impacto al cliente: **Puede aumentar tiempo y costo final**

---

## 17. Subbloque: Seguimiento y retorno

## Contenedor recomendado
**VBox**

### Campos visibles
- Seguimiento reciente
- Fecha de retorno
- Validación al volver
- Siguiente paso interno

### Seeds sugeridos
- Seguimiento reciente: **Sin actualización desde ayer**
- Fecha de retorno: **Pendiente**
- Validación al volver: **No aplica todavía**
- Siguiente paso interno: **Recontactar tercero y actualizar promesa al cliente**

---

## 18. Subbloque: Acciones rápidas

## Contenedor recomendado
**VBox** o `HBox` apilado según el espacio.

### Botones oficiales
- `Button`: **Abrir caso**
- `Button`: **Abrir tercero**
- `Button`: **Registrar seguimiento**
- `Button`: **Marcar retornado**
- `Button`: **Marcar retraso**
- `Button`: **Cancelar envío**

### Tooltips
- Abrir caso: **Abrir el caso técnico relacionado con esta derivación**
- Abrir tercero: **Abrir la ficha resumida del tercero responsable**
- Registrar seguimiento: **Registrar una nueva novedad sobre el trabajo externo**
- Marcar retornado: **Registrar que el caso volvió al flujo interno del taller**
- Marcar retraso: **Marcar el envío como retrasado y dejar trazabilidad de la incidencia**
- Cancelar envío: **Cancelar la derivación externa seleccionada**

---

## 19. Vista o subvista de formulario de envío a tercero

Aunque la bandeja sea la vista por defecto, el módulo debe contemplar un formulario principal de derivación y seguimiento externo.

## Contenedor recomendado del formulario
**ScrollPane** con un **VBox** interno y bloques organizados en `GridPane`.

### Estructura interna del formulario
1. Resumen del envío
2. Tercero responsable
3. Estado y fechas
4. Costos y acuerdo
5. Seguimiento y retorno
6. Cierre o siguiente paso

---

## 20. Bloque 1 del formulario: Resumen del envío

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Envío
- Caso
- Cliente
- Equipo
- Motivo general

### Controles sugeridos
- `TextField` para referencia de envío
- `TextField` o `ComboBox<String>` para caso
- `TextField` para cliente
- `TextField` para equipo
- `ComboBox<String>` para motivo general

### Valores seed sugeridos de motivo general
- **Servicio especializado**
- **Pieza o proceso externo**
- **Capacidad insuficiente**
- **Validación especializada**
- **Otro**

### Regla conceptual
Este bloque debe dejar claro por qué el caso sale del entorno interno.

---

## 21. Bloque 2 del formulario: Tercero responsable

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Proveedor o técnico externo
- Contacto
- Tipo de servicio
- Observación

### Controles sugeridos
- `ComboBox<String>` o `TextField` para tercero
- `TextField` para contacto
- `TextField` para tipo de servicio
- `TextArea` para observación

### Valores seed sugeridos de tercero
- **MicroSoldadura Centro**
- **Técnico Externo Norte**
- **Laboratorio Móvil GYE**

### Regla conceptual
Este bloque le da identidad al responsable externo sin sobrediseñarlo.

---

## 22. Bloque 3 del formulario: Estado y fechas

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Estado actual
- Fecha de salida
- Fecha estimada de retorno
- Retraso activo

### Controles sugeridos
- `ComboBox<String>` para estado actual
- `DatePicker` para fecha de salida
- `DatePicker` para fecha estimada de retorno
- `CheckBox` para retraso activo

### Valores seed sugeridos de estado actual
- **Pendiente de envío**
- **Enviado**
- **Recibido por tercero**
- **En proceso externo**
- **Listo para retorno**
- **Retornado**
- **Retrasado**
- **Cancelado**

---

## 23. Bloque 4 del formulario: Costos y acuerdo

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Costo estimado externo
- Costo final externo
- Observación económica
- Impacto en el caso

### Controles sugeridos
- `TextField` para costo estimado externo
- `TextField` para costo final externo
- `TextArea` corta para observación económica
- `TextArea` corta para impacto en el caso

### Regla conceptual
No volver este bloque contabilidad pesada; solo darle transparencia operativa al costo externo.

---

## 24. Bloque 5 del formulario: Seguimiento y retorno

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Seguimiento reciente
- Fecha de retorno
- Validación al volver
- Siguiente paso interno

### Controles sugeridos
- `TextArea` para seguimiento reciente
- `DatePicker` para fecha de retorno
- `CheckBox` para validación al volver
- `TextArea` corta para siguiente paso interno

### Regla conceptual
Este bloque conecta el mundo externo con el regreso del caso al flujo interno.

---

## 25. Bloque 6 del formulario: Cierre o siguiente paso

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Cerrar derivación
- Reabrir trabajo interno
- Pasar a entrega
- Nota final

### Controles sugeridos
- `CheckBox` para cerrar derivación
- `CheckBox` para reabrir trabajo interno
- `CheckBox` para pasar a entrega
- `TextArea` para nota final

### Regla conceptual
Este bloque define qué ocurre cuando el caso deja de depender del tercero.

---

## 26. Botones finales del formulario

## Contenedor recomendado
**HBox**

### Botones oficiales
- `Button`: **Guardar derivación**
- `Button`: **Guardar y registrar seguimiento**
- `Button`: **Guardar y marcar retornado**
- `Button`: **Cancelar**

### Tooltips
- Guardar derivación: **Registrar la información actual del envío externo sin cambiar de etapa**
- Guardar y registrar seguimiento: **Guardar la ficha y añadir una novedad del tercero**
- Guardar y marcar retornado: **Guardar la ficha y registrar que el caso volvió al flujo interno**
- Cancelar: **Cerrar el formulario sin guardar cambios**

---

## 27. Submódulos conceptuales oficiales dentro del módulo Envíos a tercero

Aunque visualmente viva como un solo módulo, sus áreas conceptuales oficiales son estas:
- Bandeja de envíos activos
- Derivación del caso
- Tercero responsable
- Seguimiento del envío
- Costos y compromisos externos
- Retorno y validación
- Historial de derivaciones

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
No usar `TabPane` ni estructuras más complejas en esta primera versión. La lectura debe ser lineal, técnica y operativa.

---

## 29. Textos oficiales del módulo Envíos a tercero

### Labels y títulos
- Envíos a tercero
- Derivación controlada de casos, seguimiento externo, costos y retorno del trabajo al flujo interno
- Buscar
- Estado
- Motivo
- Tercero
- Sucursal
- Fecha
- Solo retrasados o por retornar
- Bandeja de envíos activos
- Envío
- Caso
- Cliente
- Fecha salida
- Retorno estimado
- Contacto
- Tipo de servicio
- Observación de confianza
- Costo estimado externo
- Costo final externo
- Impacto al cliente
- Seguimiento reciente
- Fecha de retorno
- Validación al volver
- Siguiente paso interno
- Nota final

### Botones
- Actualizar envíos
- Exportar derivaciones
- Abrir derivación
- Limpiar filtros
- Abrir ficha externa
- Abrir caso
- Abrir tercero
- Registrar seguimiento
- Marcar retornado
- Marcar retraso
- Cancelar envío
- Guardar derivación
- Guardar y registrar seguimiento
- Guardar y marcar retornado
- Cancelar

---

## 30. Reglas visuales específicas del módulo Envíos a tercero

- la bandeja de envíos debe ser la pieza dominante del módulo
- el panel derecho debe mantener contexto del caso, tercero responsable y siguiente acción sugerida
- el formulario debe dividirse en bloques claros y secuenciales
- la diferencia entre enviado, en proceso externo, retrasado y retornado debe verse con mucha claridad
- el costo externo y el retorno estimado deben ser visibles sin volver la pantalla densa
- la prioridad visual debe estar en la trazabilidad del trabajo externo y no en decoración
- no abusar de paneles redondeados ni tarjetas infantiles
- el módulo debe sentirse técnico, sobrio y útil para trabajo diario

---

## 31. Relación del módulo Envíos a tercero con otros módulos

Envíos a tercero debe conectarse conceptualmente con:
- Diagnóstico
- Reparaciones
- Entrega
- Notificaciones
- Proveedores
- Compras
- Reportes

Su trabajo es mantener el control del caso cuando este sale del local y depende de un tercero.

---

## 32. Decisión escrita en piedra

El módulo Envíos a tercero de AppDemo debe construirse como una vista técnico-operativa con `BorderPane` raíz, encabezado superior en `VBox`, filtros en `FlowPane`, un `SplitPane` central con `TableView` de derivaciones a la izquierda y resumen contextual en `ScrollPane/VBox` a la derecha, además de un formulario interno de seguimiento organizado mediante `ScrollPane` y bloques en `GridPane`.

---

## 33. Cierre

Este módulo debe transmitir que AppDemo no pierde control cuando un trabajo sale del local. Cada derivación externa debe quedar clara, trazable y conectada con el caso, el tercero responsable, el costo, el tiempo de retorno y la acción siguiente dentro de una aplicación desktop ordenada y autocontenida.

