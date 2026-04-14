# Lienzo del módulo Reparaciones para AppDemo en JavaFX

## 1. Identidad del módulo

### Nombre oficial del módulo en el menú
**Reparaciones**

### Texto visible del botón del sidebar
**Reparaciones**

### Tooltip del botón del sidebar
**Gestionar trabajos técnicos en curso, piezas usadas, pruebas y cierre técnico de los casos**

### Ícono conceptual
Herramienta, destornillador, reparación o trabajo técnico en curso.

### Título visible en pantalla
**Reparaciones**

### Subtítulo visible en pantalla
**Trabajo técnico en ejecución, piezas, pruebas, bloqueos y pase final a entrega**

### Tipo de módulo
Módulo técnico-operativo de ejecución del trabajo.

### Objetivo del módulo
Permitir que AppDemo controle de forma clara qué casos están siendo reparados, qué técnico los tiene, qué intervención se está haciendo, qué piezas se usaron o faltan, qué pruebas se realizaron y cuándo el equipo queda listo para pasar a entrega.

---

## 2. Rol del módulo dentro de la arquitectura GUI

Reparaciones no debe sentirse como una lista de comentarios técnicos ni como un simple “en proceso”. Debe verse como el lugar donde el caso realmente se trabaja.

### Regla arquitectónica principal
Cuando el usuario entre al módulo Reparaciones, la región central principal del sistema debe reemplazarse por una vista completa llamada conceptualmente:
**ReparacionesView**

### Filosofía de diseño
Este módulo debe transmitir:
- ejecución técnica real
- control de avance
- responsabilidad del técnico
- relación clara con piezas y pruebas
- cierre técnico ordenado

### Qué no debe hacer
- no debe reemplazar el módulo Diagnóstico
- no debe confundirse con Entrega
- no debe convertirse en historial general de toda la app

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
- `Label` principal: **Reparaciones**
- `Label` secundaria: **Trabajo técnico en ejecución, piezas, pruebas, bloqueos y pase final a entrega**

### Zona derecha
Un **HBox** con:
- `Button` secundario: **Actualizar reparaciones**
- `Button` secundario: **Exportar trabajos**
- `Button` principal: **Abrir trabajo técnico**

## Controles exactos

### Label principal
- Control: `Label`
- Texto exacto: **Reparaciones**

### Label secundaria
- Control: `Label`
- Texto exacto: **Trabajo técnico en ejecución, piezas, pruebas, bloqueos y pase final a entrega**

### Botón secundario 1
- Control: `Button`
- Texto exacto: **Actualizar reparaciones**
- Tooltip: **Recargar los trabajos visibles en la bandeja de reparaciones**

### Botón secundario 2
- Control: `Button`
- Texto exacto: **Exportar trabajos**
- Tooltip: **Exportar la vista visible de reparaciones**

### Botón principal
- Control: `Button`
- Texto exacto: **Abrir trabajo técnico**
- Tooltip: **Abrir el formulario o ficha de reparación del caso seleccionado**

---

## 6. Franja inferior del encabezado: filtros principales

## Contenedor recomendado
**FlowPane**

## Función
Permitir localizar reparaciones activas, bloqueadas, en prueba o listas para entrega.

## Controles recomendados

### Búsqueda principal
- Control: `TextField`
- Label asociado: **Buscar**
- Placeholder exacto: **Caso, cliente, equipo, técnico o intervención**
- Tooltip: **Buscar reparaciones por referencia, cliente, equipo, técnico o texto relacionado**

### Filtro de estado de reparación
- Control: `ComboBox<String>`
- Label asociado: **Estado**
- Valores seed:
  - **Todos**
  - **Pendiente de reparación**
  - **Asignado**
  - **En proceso**
  - **Esperando repuesto**
  - **Bloqueado**
  - **En prueba**
  - **Listo para entrega**
  - **Enviar a tercero**
  - **Requiere revisión**
  - **Cancelado**
- Tooltip: **Filtrar los casos según el estado actual de la reparación**

### Filtro de prioridad
- Control: `ComboBox<String>`
- Label asociado: **Prioridad**
- Valores seed:
  - **Todas**
  - **Alta**
  - **Media**
  - **Baja**
- Tooltip: **Filtrar casos según prioridad operativa**

### Filtro de técnico
- Control: `ComboBox<String>`
- Label asociado: **Técnico**
- Valores seed:
  - **Todos**
  - **Técnico Rivera**
  - **Laura Gómez**
  - **Carlos Mendoza**
  - **Ana Vera**
- Tooltip: **Filtrar reparaciones según el técnico asignado**

### Filtro de sucursal
- Control: `ComboBox<String>`
- Label asociado: **Sucursal**
- Valores seed:
  - **Todas**
  - **Matriz Centro**
  - **Norte Mall**
  - **Sur Express**
- Tooltip: **Filtrar reparaciones por sucursal**

### Filtro de fecha
- Control: `DatePicker`
- Label asociado: **Fecha**
- Tooltip: **Consultar reparaciones en una fecha concreta**

### Opción rápida
- Control: `CheckBox`
- Texto exacto: **Solo bloqueados o con retraso**
- Tooltip: **Mostrar únicamente trabajos que requieren atención inmediata**

### Botón limpiar
- Control: `Button`
- Texto exacto: **Limpiar filtros**
- Tooltip: **Restablecer la búsqueda y todos los filtros del módulo**

---

## 7. Cuerpo principal del módulo

## Contenedor recomendado
**SplitPane** horizontal en la región `center` del `BorderPane` raíz.

### Distribución principal
- panel izquierdo: bandeja de reparaciones y tabla principal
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
- `center`: `TableView` principal de reparaciones
- `bottom`: pie de paginación y resumen de cantidad

---

## 9. Franja superior del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos recomendados
- `Label`: **Bandeja de reparaciones activas**
- `Label`: **11 trabajos visibles**
- `Region` expansora para empujar acciones a la derecha
- `Button`: **Abrir ficha técnica**

### Tooltips sugeridos
- Bandeja de reparaciones activas: **Listado principal de casos que están siendo ejecutados técnicamente**
- 11 trabajos visibles: **Cantidad visible de trabajos según los filtros actuales**
- Abrir ficha técnica: **Abrir el formulario detallado del trabajo seleccionado**

---

## 10. TableView principal de reparaciones

## Función
Ser la pieza dominante del módulo y permitir una lectura rápida del trabajo técnico real.

## Contenedor
`TableView<ReparacionesRowModel>`

### Columnas oficiales
- Caso
- Cliente
- Equipo
- Intervención actual
- Estado
- Técnico
- Fecha promesa
- Bloqueo

### Seeds oficiales
1. RP-001 | Sofía Ramírez | iPhone 11 | Cambio de pantalla | En proceso | Técnico Rivera | 18/04/2026 | Ninguno
2. RP-002 | Carlos Mendoza | Samsung A54 | Reemplazo de puerto | Esperando repuesto | Laura Gómez | 17/04/2026 | Puerto pendiente
3. RP-003 | Diana Vélez | Redmi Note 12 | Cambio de batería | En prueba | Técnico Rivera | 19/04/2026 | Ninguno
4. RP-004 | Ana Vera | iPad 9 | Limpieza técnica | Bloqueado | Carlos Mendoza | 16/04/2026 | Daño adicional encontrado
5. RP-005 | María León | iPhone XR | Cambio de cámara | Listo para entrega | Ana Vera | 20/04/2026 | Ninguno

### Tooltip general de la tabla
**Seleccione un caso para consultar el resumen lateral, la intervención, las piezas, las pruebas y el cierre técnico**

### Regla visual
Esta tabla debe ser la pieza dominante del módulo, más importante que cualquier bloque secundario.

---

## 11. Pie del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos sugeridos
- `Label`: **Mostrando 5 de 11 reparaciones**
- `Label`: **Página 1 de 3**
- `Button`: **Anterior**
- `Button`: **Siguiente**

### Tooltips
- Mostrando 5 de 11 reparaciones: **Resumen de resultados visibles según la consulta actual**
- Página 1 de 3: **Página actual dentro de la bandeja de reparaciones**
- Anterior: **Ir a la página anterior de resultados**
- Siguiente: **Ir a la página siguiente de resultados**

### Regla técnica
La paginación debe ser obligatoria si la bandeja tiene suficiente volumen de seeds.

---

## 12. Panel derecho del cuerpo principal

## Contenedor recomendado
**ScrollPane** con un **VBox** interno llamado conceptualmente `reparacionesSummaryPanel`.

## Función
Mantener visible el contexto del caso seleccionado y dejar clara la etapa real de ejecución.

### Subbloques internos
1. Resumen del caso
2. Intervención y técnico
3. Piezas y disponibilidad
4. Estado de prueba y calidad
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
- Diagnóstico confirmado
- Técnico asignado

### Seeds sugeridos
- Caso: **RP-002**
- Cliente: **Carlos Mendoza**
- Equipo: **Samsung A54**
- Diagnóstico confirmado: **Puerto de carga con falso contacto**
- Técnico asignado: **Laura Gómez**

---

## 14. Subbloque: Intervención y técnico

## Contenedor recomendado
**GridPane**

### Campos visibles
- Intervención actual
- Estado
- Tiempo estimado
- Carga de trabajo

### Seeds sugeridos
- Intervención actual: **Reemplazo de puerto**
- Estado: **Esperando repuesto**
- Tiempo estimado: **1 día**
- Carga de trabajo: **Media**

### Regla visual
Este bloque debe sentirse técnico y operativo, no narrativo.

---

## 15. Subbloque: Piezas y disponibilidad

## Contenedor recomendado
**VBox**

### Campos visibles
- Repuesto principal
- Cantidad
- Disponibilidad
- Observación

### Seeds sugeridos
- Repuesto principal: **Puerto USB-C genérico**
- Cantidad: **1**
- Disponibilidad: **Pendiente**
- Observación: **Se solicitó desde inventario técnico**

---

## 16. Subbloque: Estado de prueba y calidad

## Contenedor recomendado
**GridPane**

### Campos visibles
- Encendido
- Carga
- Táctil
- Audio
- Observación de prueba

### Seeds sugeridos
- Encendido: **Pendiente**
- Carga: **Pendiente**
- Táctil: **No aplica**
- Audio: **No aplica**
- Observación de prueba: **Aún no se realiza prueba final porque falta pieza**

---

## 17. Subbloque: Próximo paso

## Contenedor recomendado
**VBox**

### Campos visibles
- Bloqueo actual
- Siguiente paso
- Fecha promesa
- Pase a entrega

### Seeds sugeridos
- Bloqueo actual: **Esperando repuesto**
- Siguiente paso: **Registrar pieza y continuar intervención**
- Fecha promesa: **17/04/2026**
- Pase a entrega: **No**

---

## 18. Subbloque: Acciones rápidas

## Contenedor recomendado
**VBox** o `HBox` apilado según el espacio.

### Botones oficiales
- `Button`: **Abrir ficha**
- `Button`: **Registrar intervención**
- `Button`: **Usar repuesto**
- `Button`: **Marcar prueba realizada**
- `Button`: **Marcar listo**
- `Button`: **Bloquear caso**

### Tooltips
- Abrir ficha: **Abrir la ficha completa del trabajo seleccionado**
- Registrar intervención: **Registrar una acción técnica realizada sobre el caso**
- Usar repuesto: **Registrar una pieza usada o reservada para el trabajo**
- Marcar prueba realizada: **Registrar que se ejecutó una prueba técnica o de calidad**
- Marcar listo: **Cerrar la fase técnica y dejar el caso listo para entrega**
- Bloquear caso: **Marcar el caso como bloqueado por alguna incidencia**

---

## 19. Vista o subvista de formulario de reparación

Aunque la bandeja sea la vista por defecto, el módulo debe contemplar un formulario principal de trabajo técnico.

## Contenedor recomendado del formulario
**ScrollPane** con un **VBox** interno y bloques organizados en `GridPane`.

### Estructura interna del formulario
1. Resumen del caso
2. Trabajo técnico en curso
3. Piezas usadas y pendientes
4. Avance y notas técnicas
5. Checklist de reparación y control de calidad
6. Cierre técnico y pase a entrega

---

## 20. Bloque 1 del formulario: Resumen del caso

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Caso
- Cliente
- Equipo
- Diagnóstico confirmado
- Fecha promesa

### Controles sugeridos
- `Label` para referencia
- `Label` para cliente
- `Label` para equipo
- `Label` para diagnóstico confirmado
- `DatePicker` o `Label` para fecha promesa según el contexto

### Regla conceptual
Este bloque debe recordar al técnico qué problema ya fue aprobado para reparación.

---

## 21. Bloque 2 del formulario: Trabajo técnico en curso

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Técnico asignado
- Intervención principal
- Estado de reparación
- Tiempo estimado
- Carga del técnico

### Controles sugeridos
- `ComboBox<String>` para técnico asignado
- `TextField` para intervención principal
- `ComboBox<String>` para estado de reparación
- `ComboBox<String>` para tiempo estimado
- `ComboBox<String>` para carga

### Valores seed sugeridos de carga
- **Baja**
- **Media**
- **Alta**

---

## 22. Bloque 3 del formulario: Piezas usadas y pendientes

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Repuesto principal
- Cantidad requerida
- Disponibilidad interna
- Repuesto usado
- Solicitar a compras
- Observación de compatibilidad

### Controles sugeridos
- `ComboBox<String>` para repuesto
- `TextField` para cantidad
- `CheckBox` para disponibilidad interna
- `CheckBox` para repuesto usado
- `CheckBox` para solicitar a compras
- `TextArea` corta para observación

### Regla conceptual
Aquí se registra la relación directa entre la reparación y la pieza, no un inventario general.

---

## 23. Bloque 4 del formulario: Avance y notas técnicas

## Contenedor recomendado
**VBox** con apoyo de `GridPane` si hace falta.

### Campos recomendados
- Acciones realizadas
- Hallazgo adicional
- Incidencia durante reparación
- Observación del técnico

### Controles sugeridos
- `TextArea` para acciones realizadas
- `TextField` para hallazgo adicional
- `TextArea` para incidencia
- `TextArea` para observación del técnico

### Regla importante
Este bloque debe registrar trabajo real, no comentarios vagos.

---

## 24. Bloque 5 del formulario: Checklist de reparación y control de calidad

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Enciende
- Carga
- Táctil
- Audio
- Cámara
- Red
- Puerto
- Observación final de prueba

### Controles sugeridos
- `CheckBox` o `ComboBox<String>` para estado de prueba
- `TextArea` corta para observación final

### Regla conceptual
Este bloque debe funcionar como validación antes del cierre técnico.

---

## 25. Bloque 6 del formulario: Cierre técnico y pase a entrega

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Resultado técnico
- Estado final de reparación
- Requiere revisión
- Pase a entrega
- Nota de cierre

### Controles sugeridos
- `ComboBox<String>` para resultado técnico
- `ComboBox<String>` para estado final
- `CheckBox` para requiere revisión
- `CheckBox` para pase a entrega
- `TextArea` para nota de cierre

### Valores seed sugeridos de resultado técnico
- **Reparación completada**
- **Reparación parcial**
- **Bloqueado por repuesto**
- **Enviar a tercero**
- **Cancelar reparación**

---

## 26. Botones finales del formulario

## Contenedor recomendado
**HBox**

### Botones oficiales
- `Button`: **Guardar trabajo**
- `Button`: **Guardar y pasar a prueba**
- `Button`: **Guardar y marcar listo**
- `Button`: **Cancelar**

### Tooltips
- Guardar trabajo: **Registrar el estado actual del trabajo técnico sin cambiar de etapa**
- Guardar y pasar a prueba: **Guardar la reparación y mover el caso a validación o prueba**
- Guardar y marcar listo: **Cerrar la fase técnica y dejar listo el equipo para entrega**
- Cancelar: **Cerrar el formulario sin guardar cambios**

---

## 27. Submódulos conceptuales oficiales dentro del módulo Reparaciones

Aunque visualmente viva como un solo módulo, sus áreas conceptuales oficiales son estas:
- Bandeja de reparaciones activas
- Intervención técnica
- Asignación y carga de trabajo
- Piezas usadas y pendientes
- Checklist de reparación y control de calidad
- Bloqueos e incidencias
- Cierre técnico y pase a entrega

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

## 29. Textos oficiales del módulo Reparaciones

### Labels y títulos
- Reparaciones
- Trabajo técnico en ejecución, piezas, pruebas, bloqueos y pase final a entrega
- Buscar
- Estado
- Prioridad
- Técnico
- Sucursal
- Fecha
- Solo bloqueados o con retraso
- Bandeja de reparaciones activas
- Caso
- Cliente
- Equipo
- Intervención actual
- Fecha promesa
- Diagnóstico confirmado
- Repuesto principal
- Disponibilidad
- Observación de prueba
- Bloqueo actual
- Siguiente paso
- Resultado técnico
- Nota de cierre

### Botones
- Actualizar reparaciones
- Exportar trabajos
- Abrir trabajo técnico
- Limpiar filtros
- Abrir ficha técnica
- Abrir ficha
- Registrar intervención
- Usar repuesto
- Marcar prueba realizada
- Marcar listo
- Bloquear caso
- Guardar trabajo
- Guardar y pasar a prueba
- Guardar y marcar listo
- Cancelar

---

## 30. Reglas visuales específicas del módulo Reparaciones

- la bandeja de reparaciones debe ser la pieza dominante del módulo
- el panel derecho debe mantener contexto técnico, pieza y siguiente paso del caso seleccionado
- el formulario debe dividirse en bloques muy claros y secuenciales
- la intervención actual y el estado de reparación deben verse como información crítica
- las pruebas deben leerse rápido y sin ambigüedad
- los bloqueos deben ser visibles pero no caóticos
- la prioridad visual debe estar en la ejecución técnica y el cierre del trabajo
- no abusar de paneles redondeados ni tarjetas infantiles
- el módulo debe sentirse técnico, sobrio y confiable

---

## 31. Relación del módulo Reparaciones con otros módulos

Reparaciones debe conectarse conceptualmente con:
- Diagnóstico
- Repuestos
- Envíos a tercero
- Entrega
- Notificaciones
- Inventario
- Caja, si el caso requiere cobro adicional o actualización económica

Su trabajo es convertir una decisión diagnóstica en una ejecución técnica controlada.

---

## 32. Decisión escrita en piedra

El módulo Reparaciones de AppDemo debe construirse como una vista técnico-administrativa con `BorderPane` raíz, encabezado superior en `VBox`, filtros en `FlowPane`, un `SplitPane` central con `TableView` de reparaciones a la izquierda y resumen contextual en `ScrollPane/VBox` a la derecha, además de un formulario interno de trabajo organizado mediante `ScrollPane` y bloques en `GridPane`.

---

## 33. Cierre

Este módulo debe transmitir que AppDemo no solo diagnostica, sino que ejecuta los trabajos con orden real. Cada caso debe mostrar técnico responsable, intervención en curso, piezas asociadas, pruebas realizadas, bloqueos e información suficiente para cerrar técnicamente el trabajo y pasarlo a entrega con trazabilidad clara.