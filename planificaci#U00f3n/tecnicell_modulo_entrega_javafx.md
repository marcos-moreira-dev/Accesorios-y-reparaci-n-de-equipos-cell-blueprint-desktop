# Lienzo del módulo Entrega para AppDemo en JavaFX

## 1. Identidad del módulo

### Nombre oficial del módulo en el menú
**Entrega**

### Texto visible del botón del sidebar
**Entrega**

### Tooltip del botón del sidebar
**Validar el cierre técnico, revisar saldo pendiente y confirmar la salida del equipo al cliente**

### Ícono conceptual
Caja de entrega, equipo listo, salida o liberación del caso.

### Título visible en pantalla
**Entrega**

### Subtítulo visible en pantalla
**Validación final, notificación, saldo pendiente y cierre operativo del caso técnico**

### Tipo de módulo
Módulo técnico-administrativo de liberación y cierre.

### Objetivo del módulo
Permitir que AppDemo controle qué equipos ya están listos para salir, si el cliente fue notificado, si existe saldo pendiente, si la validación final fue correcta y cuándo el caso queda entregado y cerrado.

---

## 2. Rol del módulo dentro de la arquitectura GUI

Entrega no debe sentirse como una lista suelta de equipos terminados. Debe verse como el punto donde el negocio confirma que el trabajo técnico sí puede salir, que el cobro está claro y que el caso queda operativamente cerrado.

### Regla arquitectónica principal
Cuando el usuario entre al módulo Entrega, la región central principal del sistema debe reemplazarse por una vista completa llamada conceptualmente:
**EntregaView**

### Filosofía de diseño
Este módulo debe transmitir:
- cierre ordenado del caso
- liberación controlada del equipo
- claridad entre equipo listo y equipo realmente entregado
- visibilidad del saldo pendiente
- trazabilidad del retiro

### Qué no debe hacer
- no debe reemplazar el módulo Reparaciones
- no debe convertirse en un módulo completo de caja
- no debe sentirse como simple bitácora histórica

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
- `Label` principal: **Entrega**
- `Label` secundaria: **Validación final, notificación, saldo pendiente y cierre operativo del caso técnico**

### Zona derecha
Un **HBox** con:
- `Button` secundario: **Actualizar entregas**
- `Button` secundario: **Exportar entregas**
- `Button` principal: **Abrir caso listo**

## Controles exactos

### Label principal
- Control: `Label`
- Texto exacto: **Entrega**

### Label secundaria
- Control: `Label`
- Texto exacto: **Validación final, notificación, saldo pendiente y cierre operativo del caso técnico**

### Botón secundario 1
- Control: `Button`
- Texto exacto: **Actualizar entregas**
- Tooltip: **Recargar los casos visibles en la bandeja de entrega**

### Botón secundario 2
- Control: `Button`
- Texto exacto: **Exportar entregas**
- Tooltip: **Exportar la vista visible de entregas y retiros**

### Botón principal
- Control: `Button`
- Texto exacto: **Abrir caso listo**
- Tooltip: **Abrir la ficha de entrega del caso seleccionado**

---

## 6. Franja inferior del encabezado: filtros principales

## Contenedor recomendado
**FlowPane**

## Función
Permitir localizar equipos listos, pendientes de retiro, bloqueados por pago o ya entregados.

## Controles recomendados

### Búsqueda principal
- Control: `TextField`
- Label asociado: **Buscar**
- Placeholder exacto: **Caso, cliente, equipo o responsable de entrega**
- Tooltip: **Buscar entregas por referencia, cliente, equipo o texto relacionado**

### Filtro de estado de entrega
- Control: `ComboBox<String>`
- Label asociado: **Estado**
- Valores seed:
  - **Todos**
  - **Listo para entrega**
  - **Notificado**
  - **Pendiente de pago**
  - **Pendiente de retiro**
  - **Entregado**
  - **No retirado**
  - **Cerrado**
  - **Requiere postservicio**
- Tooltip: **Filtrar los casos según el estado actual de entrega**

### Filtro de saldo
- Control: `ComboBox<String>`
- Label asociado: **Saldo**
- Valores seed:
  - **Todos**
  - **Sin saldo**
  - **Con saldo pendiente**
  - **Con anticipo**
- Tooltip: **Filtrar los casos según la situación económica antes del retiro**

### Filtro de canal de aviso
- Control: `ComboBox<String>`
- Label asociado: **Notificación**
- Valores seed:
  - **Todos**
  - **WhatsApp**
  - **Llamada**
  - **Interno**
  - **Sin aviso**
- Tooltip: **Filtrar casos según el canal usado para avisar al cliente**

### Filtro de sucursal
- Control: `ComboBox<String>`
- Label asociado: **Sucursal**
- Valores seed:
  - **Todas**
  - **Matriz Centro**
  - **Norte Mall**
  - **Sur Express**
- Tooltip: **Filtrar entregas por sucursal**

### Filtro de fecha
- Control: `DatePicker`
- Label asociado: **Fecha**
- Tooltip: **Consultar entregas en una fecha concreta**

### Opción rápida
- Control: `CheckBox`
- Texto exacto: **Solo listos y no retirados**
- Tooltip: **Mostrar únicamente equipos que requieren gestión inmediata de salida o seguimiento**

### Botón limpiar
- Control: `Button`
- Texto exacto: **Limpiar filtros**
- Tooltip: **Restablecer la búsqueda y todos los filtros del módulo**

---

## 7. Cuerpo principal del módulo

## Contenedor recomendado
**SplitPane** horizontal en la región `center` del `BorderPane` raíz.

### Distribución principal
- panel izquierdo: bandeja de equipos listos y tabla principal
- panel derecho: resumen persistente del caso seleccionado

### Proporción sugerida
- panel izquierdo: 68%
- panel derecho: 32%

---

## 8. Panel izquierdo del cuerpo principal

## Contenedor recomendado
**BorderPane**

### Estructura interna
- `top`: resumen ligero de resultados y acciones rápidas
- `center`: `TableView` principal de entregas
- `bottom`: pie de paginación y resumen de cantidad

---

## 9. Franja superior del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos recomendados
- `Label`: **Bandeja de equipos listos**
- `Label`: **10 casos visibles**
- `Region` expansora para empujar acciones a la derecha
- `Button`: **Abrir ficha de entrega**

### Tooltips sugeridos
- Bandeja de equipos listos: **Listado principal de casos preparados para retiro, entrega o seguimiento**
- 10 casos visibles: **Cantidad visible de casos según los filtros actuales**
- Abrir ficha de entrega: **Abrir el formulario detallado del caso seleccionado**

---

## 10. TableView principal de entregas

## Función
Ser la pieza dominante del módulo y permitir una lectura rápida de qué equipos pueden salir y cuáles tienen bloqueo administrativo.

## Contenedor
`TableView<EntregaRowModel>`

### Columnas oficiales
- Caso
- Cliente
- Equipo
- Estado
- Saldo
- Notificación
- Fecha lista
- Entrega por

### Seeds oficiales
1. ET-001 | Sofía Ramírez | iPhone 11 | Listo para entrega | $ 0.00 | WhatsApp | 16/04/2026 | Ana Vera
2. ET-002 | Carlos Mendoza | Samsung A54 | Pendiente de pago | $ 15.00 | WhatsApp | 16/04/2026 | Caja Matriz
3. ET-003 | Diana Vélez | Redmi Note 12 | Entregado | $ 0.00 | Llamada | 15/04/2026 | Carlos Mendoza
4. ET-004 | Ana Vera | iPad 9 | No retirado | $ 0.00 | WhatsApp | 13/04/2026 | Laura Gómez
5. ET-005 | María León | iPhone XR | Notificado | $ 5.00 | WhatsApp | 16/04/2026 | Ana Vera

### Tooltip general de la tabla
**Seleccione un caso para consultar la validación final, el saldo, la notificación y la confirmación de entrega**

### Regla visual
Esta tabla debe ser la pieza dominante del módulo, más importante que cualquier bloque secundario.

---

## 11. Pie del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos sugeridos
- `Label`: **Mostrando 5 de 10 entregas**
- `Label`: **Página 1 de 2**
- `Button`: **Anterior**
- `Button`: **Siguiente**

### Tooltips
- Mostrando 5 de 10 entregas: **Resumen de resultados visibles según la consulta actual**
- Página 1 de 2: **Página actual dentro de la bandeja de entregas**
- Anterior: **Ir a la página anterior de resultados**
- Siguiente: **Ir a la página siguiente de resultados**

### Regla técnica
La paginación debe ser obligatoria si la bandeja tiene suficiente volumen de seeds.

---

## 12. Panel derecho del cuerpo principal

## Contenedor recomendado
**ScrollPane** con un **VBox** interno llamado conceptualmente `entregaSummaryPanel`.

## Función
Mantener visible el contexto del caso seleccionado y dejar clara la liberación del equipo.

### Subbloques internos
1. Resumen del caso
2. Validación final
3. Notificación y retiro
4. Cobro y saldo
5. Próximo paso
6. Acciones rápidas

---

## 13. Subbloque: Resumen del caso

## Contenedor recomendado
**VBox**

### Campos visibles
- Caso
- Cliente
- Equipo
- Reparación cerrada
- Fecha lista

### Seeds sugeridos
- Caso: **ET-002**
- Cliente: **Carlos Mendoza**
- Equipo: **Samsung A54**
- Reparación cerrada: **Sí**
- Fecha lista: **16/04/2026**

---

## 14. Subbloque: Validación final

## Contenedor recomendado
**GridPane**

### Campos visibles
- Prueba final
- Accesorios a devolver
- Estado físico de salida
- Observación técnica final

### Seeds sugeridos
- Prueba final: **Completa**
- Accesorios a devolver: **Equipo + funda**
- Estado físico de salida: **Correcto**
- Observación técnica final: **El equipo carga correctamente tras reemplazo de puerto**

### Regla visual
Este bloque debe sentirse como control de salida, no como simple comentario.

---

## 15. Subbloque: Notificación y retiro

## Contenedor recomendado
**VBox**

### Campos visibles
- Cliente avisado
- Canal
- Fecha del aviso
- Respuesta del cliente

### Seeds sugeridos
- Cliente avisado: **Sí**
- Canal: **WhatsApp**
- Fecha del aviso: **16/04/2026 10:35**
- Respuesta del cliente: **Retira hoy en la tarde**

---

## 16. Subbloque: Cobro y saldo

## Contenedor recomendado
**GridPane**

### Campos visibles
- Total del caso
- Anticipo
- Saldo pendiente
- Bloquea entrega

### Seeds sugeridos
- Total del caso: **$ 25.00**
- Anticipo: **$ 10.00**
- Saldo pendiente: **$ 15.00**
- Bloquea entrega: **Sí**

---

## 17. Subbloque: Próximo paso

## Contenedor recomendado
**VBox**

### Campos visibles
- Estado actual
- Siguiente paso
- Responsable
- Cierre del caso

### Seeds sugeridos
- Estado actual: **Pendiente de pago**
- Siguiente paso: **Completar cobro antes de entregar**
- Responsable: **Caja Matriz**
- Cierre del caso: **No**

---

## 18. Subbloque: Acciones rápidas

## Contenedor recomendado
**VBox** o `HBox` apilado según el espacio.

### Botones oficiales
- `Button`: **Abrir ficha**
- `Button`: **Notificar cliente**
- `Button`: **Validar entrega**
- `Button`: **Abrir caja**
- `Button`: **Confirmar entrega**
- `Button`: **Marcar no retirado**

### Tooltips
- Abrir ficha: **Abrir la ficha completa del caso seleccionado**
- Notificar cliente: **Registrar o reenviar el aviso de equipo listo**
- Validar entrega: **Registrar que el caso pasó la verificación final previa a salida**
- Abrir caja: **Abrir el módulo Caja con el saldo del caso seleccionado**
- Confirmar entrega: **Registrar la entrega efectiva del equipo al cliente**
- Marcar no retirado: **Marcar el caso como pendiente prolongado de retiro**

---

## 19. Vista o subvista de formulario de entrega

Aunque la bandeja sea la vista por defecto, el módulo debe contemplar un formulario principal de entrega y cierre.

## Contenedor recomendado del formulario
**ScrollPane** con un **VBox** interno y bloques organizados en `GridPane`.

### Estructura interna del formulario
1. Resumen del caso listo
2. Validación final antes de entrega
3. Notificación de equipo listo
4. Cobro y cierre económico
5. Entrega confirmada
6. Cierre o postservicio

---

## 20. Bloque 1 del formulario: Resumen del caso listo

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Caso
- Cliente
- Equipo
- Reparación cerrada
- Fecha lista

### Controles sugeridos
- `Label` para referencia
- `Label` para cliente
- `Label` para equipo
- `Label` para estado técnico final
- `DatePicker` o `Label` para fecha lista según el contexto

### Regla conceptual
Este bloque debe recordar qué caso ya está en condiciones de salir.

---

## 21. Bloque 2 del formulario: Validación final antes de entrega

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Prueba final completa
- Accesorios a devolver
- Estado físico de salida
- Observación técnica final

### Controles sugeridos
- `CheckBox` para prueba final completa
- `TextField` para accesorios a devolver
- `ComboBox<String>` para estado físico de salida
- `TextArea` para observación técnica final

### Valores seed sugeridos de estado físico de salida
- **Correcto**
- **Con observación menor**
- **Pendiente de revisión**

---

## 22. Bloque 3 del formulario: Notificación de equipo listo

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Cliente avisado
- Canal
- Fecha y hora del aviso
- Respuesta del cliente

### Controles sugeridos
- `CheckBox` para cliente avisado
- `ComboBox<String>` para canal
- `TextField` o `Label` para fecha y hora
- `TextArea` corta para respuesta del cliente

### Valores seed sugeridos de canal
- **WhatsApp**
- **Llamada**
- **Interno**
- **Sin aviso**

---

## 23. Bloque 4 del formulario: Cobro y cierre económico

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Total del caso
- Anticipo
- Saldo pendiente
- Bloquea entrega
- Observación de cobro

### Controles sugeridos
- `TextField` para total
- `TextField` para anticipo
- `TextField` para saldo
- `CheckBox` para bloquea entrega
- `TextArea` corta para observación de cobro

### Regla conceptual
Este bloque deja claro si el equipo puede salir o no desde el punto de vista económico.

---

## 24. Bloque 5 del formulario: Entrega confirmada

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Fecha y hora de entrega
- Responsable de entrega
- Cliente conforme
- Observación del cliente

### Controles sugeridos
- `DatePicker` para fecha
- `TextField` o `Label` para hora
- `ComboBox<String>` para responsable
- `CheckBox` para cliente conforme
- `TextArea` para observación del cliente

---

## 25. Bloque 6 del formulario: Cierre o postservicio

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Caso cerrado
- Requiere postservicio
- Seguimiento sugerido
- Marcar no retirado
- Nota de cierre

### Controles sugeridos
- `CheckBox` para caso cerrado
- `CheckBox` para requiere postservicio
- `TextArea` corta para seguimiento sugerido
- `CheckBox` para marcar no retirado
- `TextArea` para nota de cierre

### Regla conceptual
Este bloque conecta la salida del equipo con el cierre real del caso o con una posible gestión posterior.

---

## 26. Botones finales del formulario

## Contenedor recomendado
**HBox**

### Botones oficiales
- `Button`: **Guardar entrega**
- `Button`: **Guardar y confirmar retiro**
- `Button`: **Guardar y cerrar caso**
- `Button`: **Cancelar**

### Tooltips
- Guardar entrega: **Registrar el estado actual del caso sin marcarlo como retirado**
- Guardar y confirmar retiro: **Registrar la entrega efectiva del equipo al cliente**
- Guardar y cerrar caso: **Cerrar completamente el caso una vez entregado**
- Cancelar: **Cerrar el formulario sin guardar cambios**

---

## 27. Submódulos conceptuales oficiales dentro del módulo Entrega

Aunque visualmente viva como un solo módulo, sus áreas conceptuales oficiales son estas:
- Bandeja de equipos listos
- Validación final antes de entrega
- Notificación de equipo listo
- Cobro previo o saldo pendiente
- Entrega confirmada
- No retirados y pendientes
- Histórico de entregas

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
No usar `TabPane` ni estructuras más complejas en esta primera versión. La lectura debe ser lineal, técnica y administrativa.

---

## 29. Textos oficiales del módulo Entrega

### Labels y títulos
- Entrega
- Validación final, notificación, saldo pendiente y cierre operativo del caso técnico
- Buscar
- Estado
- Saldo
- Notificación
- Sucursal
- Fecha
- Solo listos y no retirados
- Bandeja de equipos listos
- Caso
- Cliente
- Equipo
- Fecha lista
- Reparación cerrada
- Prueba final
- Accesorios a devolver
- Estado físico de salida
- Cliente avisado
- Canal
- Respuesta del cliente
- Total del caso
- Anticipo
- Saldo pendiente
- Bloquea entrega
- Caso cerrado
- Requiere postservicio
- Nota de cierre

### Botones
- Actualizar entregas
- Exportar entregas
- Abrir caso listo
- Limpiar filtros
- Abrir ficha de entrega
- Abrir ficha
- Notificar cliente
- Validar entrega
- Abrir caja
- Confirmar entrega
- Marcar no retirado
- Guardar entrega
- Guardar y confirmar retiro
- Guardar y cerrar caso
- Cancelar

---

## 30. Reglas visuales específicas del módulo Entrega

- la bandeja de entregas debe ser la pieza dominante del módulo
- el panel derecho debe mantener contexto del caso, saldo y validación final
- el formulario debe dividirse en bloques claros y secuenciales
- la diferencia entre listo, notificado, pendiente de pago y entregado debe verse con mucha claridad
- el saldo pendiente debe ser visible sin invadir visualmente toda la pantalla
- la prioridad visual debe estar en la liberación correcta del equipo
- no abusar de paneles redondeados ni tarjetas infantiles
- el módulo debe sentirse técnico, administrativo y confiable

---

## 31. Relación del módulo Entrega con otros módulos

Entrega debe conectarse conceptualmente con:
- Reparaciones
- Notificaciones
- Caja
- Clientes
- Reportes
- Inventario, si se requiere devolución o cierre asociado

Su trabajo es convertir un trabajo ya terminado en una salida real y trazable del equipo.

---

## 32. Decisión escrita en piedra

El módulo Entrega de AppDemo debe construirse como una vista técnico-administrativa con `BorderPane` raíz, encabezado superior en `VBox`, filtros en `FlowPane`, un `SplitPane` central con `TableView` de entregas a la izquierda y resumen contextual en `ScrollPane/VBox` a la derecha, además de un formulario interno de salida organizado mediante `ScrollPane` y bloques en `GridPane`.

---

## 33. Cierre

Este módulo debe transmitir que AppDemo no termina una reparación y se olvida del equipo. Cada caso pasa por validación final, revisión del saldo, aviso al cliente y confirmación de entrega, dejando un cierre operativo claro dentro de una aplicación desktop ordenada y autocontenida.

