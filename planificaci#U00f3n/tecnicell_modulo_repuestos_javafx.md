# Lienzo del módulo Repuestos para AppDemo en JavaFX

## 1. Identidad del módulo

### Nombre oficial del módulo en el menú
**Repuestos**

### Texto visible del botón del sidebar
**Repuestos**

### Tooltip del botón del sidebar
**Consultar piezas requeridas, reservas, consumo, faltantes y solicitudes ligadas a los casos técnicos**

### Ícono conceptual
Pieza técnica, componente, repuesto o stock operativo.

### Título visible en pantalla
**Repuestos**

### Subtítulo visible en pantalla
**Piezas requeridas por caso, reservas, consumo, faltantes y solicitud de repuestos**

### Tipo de módulo
Módulo técnico-operativo de piezas y abastecimiento inmediato.

### Objetivo del módulo
Permitir que AppDemo controle con claridad qué repuestos necesita cada caso, cuáles están disponibles, cuáles ya fueron reservados o usados, cuáles están agotados y qué solicitudes deben emitirse para no frenar diagnósticos o reparaciones.

---

## 2. Rol del módulo dentro de la arquitectura GUI

Repuestos no debe sentirse como un inventario genérico ni como una bodega contable. Debe verse como el punto donde el sistema conecta diagnóstico, reparación y abastecimiento real.

### Regla arquitectónica principal
Cuando el usuario entre al módulo Repuestos, la región central principal del sistema debe reemplazarse por una vista completa llamada conceptualmente:
**RepuestosView**

### Filosofía de diseño
Este módulo debe transmitir:
- control técnico del stock útil
- relación directa entre pieza y caso
- claridad entre disponibilidad, reserva, uso y faltante
- visibilidad inmediata de bloqueos por repuesto
- apoyo operativo al taller

### Qué no debe hacer
- no debe reemplazar Inventario comercial
- no debe convertirse en compras formales pesadas
- no debe perder el foco del caso técnico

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
- `Label` principal: **Repuestos**
- `Label` secundaria: **Piezas requeridas por caso, reservas, consumo, faltantes y solicitud de repuestos**

### Zona derecha
Un **HBox** con:
- `Button` secundario: **Actualizar repuestos**
- `Button` secundario: **Exportar piezas**
- `Button` principal: **Abrir repuesto**

## Controles exactos

### Label principal
- Control: `Label`
- Texto exacto: **Repuestos**

### Label secundaria
- Control: `Label`
- Texto exacto: **Piezas requeridas por caso, reservas, consumo, faltantes y solicitud de repuestos**

### Botón secundario 1
- Control: `Button`
- Texto exacto: **Actualizar repuestos**
- Tooltip: **Recargar las piezas visibles en la bandeja del módulo**

### Botón secundario 2
- Control: `Button`
- Texto exacto: **Exportar piezas**
- Tooltip: **Exportar la vista visible de repuestos y movimientos relacionados**

### Botón principal
- Control: `Button`
- Texto exacto: **Abrir repuesto**
- Tooltip: **Abrir la ficha o formulario del repuesto seleccionado**

---

## 6. Franja inferior del encabezado: filtros principales

## Contenedor recomendado
**FlowPane**

## Función
Permitir localizar piezas activas, faltantes, reservadas o asociadas a casos que requieren atención inmediata.

## Controles recomendados

### Búsqueda principal
- Control: `TextField`
- Label asociado: **Buscar**
- Placeholder exacto: **Repuesto, caso, equipo, categoría o compatibilidad**
- Tooltip: **Buscar repuestos por nombre, referencia, caso técnico, equipo o texto relacionado**

### Filtro de estado del repuesto
- Control: `ComboBox<String>`
- Label asociado: **Estado**
- Valores seed:
  - **Todos**
  - **Disponible**
  - **Reservado**
  - **Usado**
  - **Pendiente**
  - **Solicitado**
  - **Sin stock**
  - **Liberado**
- Tooltip: **Filtrar las piezas según su situación operativa actual**

### Filtro de categoría
- Control: `ComboBox<String>`
- Label asociado: **Categoría**
- Valores seed:
  - **Todas**
  - **Pantalla**
  - **Batería**
  - **Puerto**
  - **Cámara**
  - **Flex**
  - **Accesorio técnico**
  - **Otro**
- Tooltip: **Filtrar piezas según categoría técnica**

### Filtro de caso relacionado
- Control: `ComboBox<String>` o `TextField`
- Label asociado: **Caso**
- Valores seed sugeridos:
  - **Todos**
  - **DG-002**
  - **RP-001**
  - **RP-002**
  - **ET-002**
- Tooltip: **Filtrar repuestos por caso técnico relacionado**

### Filtro de sucursal
- Control: `ComboBox<String>`
- Label asociado: **Sucursal**
- Valores seed:
  - **Todas**
  - **Matriz Centro**
  - **Norte Mall**
  - **Sur Express**
- Tooltip: **Filtrar piezas por sucursal o punto de almacenamiento**

### Filtro de fecha
- Control: `DatePicker`
- Label asociado: **Fecha**
- Tooltip: **Consultar movimientos o situación del repuesto en una fecha concreta**

### Opción rápida
- Control: `CheckBox`
- Texto exacto: **Solo faltantes o bloqueantes**
- Tooltip: **Mostrar únicamente piezas que afectan el avance del taller**

### Botón limpiar
- Control: `Button`
- Texto exacto: **Limpiar filtros**
- Tooltip: **Restablecer la búsqueda y todos los filtros del módulo**

---

## 7. Cuerpo principal del módulo

## Contenedor recomendado
**SplitPane** horizontal en la región `center` del `BorderPane` raíz.

### Distribución principal
- panel izquierdo: bandeja de repuestos y tabla principal
- panel derecho: resumen persistente del repuesto seleccionado

### Proporción sugerida
- panel izquierdo: 68%
- panel derecho: 32%

---

## 8. Panel izquierdo del cuerpo principal

## Contenedor recomendado
**BorderPane**

### Estructura interna
- `top`: resumen ligero de resultados y acciones rápidas
- `center`: `TableView` principal de repuestos
- `bottom`: pie de paginación y resumen de cantidad

---

## 9. Franja superior del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos recomendados
- `Label`: **Bandeja de repuestos activos**
- `Label`: **15 piezas visibles**
- `Region` expansora para empujar acciones a la derecha
- `Button`: **Abrir ficha de repuesto**

### Tooltips sugeridos
- Bandeja de repuestos activos: **Listado principal de piezas visibles según los filtros actuales**
- 15 piezas visibles: **Cantidad visible de repuestos según la consulta actual**
- Abrir ficha de repuesto: **Abrir el formulario detallado del repuesto seleccionado**

---

## 10. TableView principal de repuestos

## Función
Ser la pieza dominante del módulo y permitir una lectura rápida de qué piezas están disponibles, cuáles están reservadas y qué casos dependen de ellas.

## Contenedor
`TableView<RepuestosRowModel>`

### Columnas oficiales
- Repuesto
- Categoría
- Compatibilidad
- Estado
- Cantidad
- Caso relacionado
- Responsable
- Siguiente acción

### Seeds oficiales
1. RPZ-001 | Pantalla iPhone 11 | iPhone 11 | Disponible | 2 | RP-001 | Técnico Rivera | Reservar
2. RPZ-002 | Batería Samsung A54 | Samsung A54 | Reservado | 1 | RP-003 | Laura Gómez | Usar en reparación
3. RPZ-003 | Puerto USB-C genérico | Samsung A54 / Redmi | Solicitado | 0 | DG-002 | Caja Matriz | Esperar compra
4. RPZ-004 | Cámara trasera iPhone XR | iPhone XR | Usado | 1 | RP-005 | Ana Vera | Cerrar consumo
5. RPZ-005 | Flex de carga Redmi Note 12 | Redmi Note 12 | Sin stock | 0 | RP-002 | Carlos Mendoza | Generar solicitud

### Tooltip general de la tabla
**Seleccione un repuesto para consultar su estado, compatibilidad, relación con el caso y la siguiente acción sugerida**

### Regla visual
Esta tabla debe ser la pieza dominante del módulo, más importante que cualquier bloque secundario.

---

## 11. Pie del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos sugeridos
- `Label`: **Mostrando 5 de 15 repuestos**
- `Label`: **Página 1 de 3**
- `Button`: **Anterior**
- `Button`: **Siguiente**

### Tooltips
- Mostrando 5 de 15 repuestos: **Resumen de resultados visibles según la consulta actual**
- Página 1 de 3: **Página actual dentro de la bandeja de repuestos**
- Anterior: **Ir a la página anterior de resultados**
- Siguiente: **Ir a la página siguiente de resultados**

### Regla técnica
La paginación debe ser obligatoria si la bandeja tiene suficiente volumen de seeds.

---

## 12. Panel derecho del cuerpo principal

## Contenedor recomendado
**ScrollPane** con un **VBox** interno llamado conceptualmente `repuestosSummaryPanel`.

## Función
Mantener visible el contexto técnico del repuesto seleccionado y dejar clara su relación con el caso y su siguiente movimiento.

### Subbloques internos
1. Resumen del repuesto
2. Disponibilidad y estado
3. Relación con caso técnico
4. Compatibilidad y observaciones
5. Próximo paso
6. Acciones rápidas

---

## 13. Subbloque: Resumen del repuesto

## Contenedor recomendado
**VBox**

### Campos visibles
- Repuesto
- Categoría
- Referencia
- Responsable

### Seeds sugeridos
- Repuesto: **Puerto USB-C genérico**
- Categoría: **Puerto**
- Referencia: **RPZ-003**
- Responsable: **Caja Matriz**

---

## 14. Subbloque: Disponibilidad y estado

## Contenedor recomendado
**GridPane**

### Campos visibles
- Estado actual
- Cantidad disponible
- Reserva activa
- Uso pendiente

### Seeds sugeridos
- Estado actual: **Solicitado**
- Cantidad disponible: **0**
- Reserva activa: **Sí**
- Uso pendiente: **Sí**

### Regla visual
Este bloque debe leerse como estado operativo inmediato de la pieza.

---

## 15. Subbloque: Relación con caso técnico

## Contenedor recomendado
**GridPane**

### Campos visibles
- Caso relacionado
- Equipo
- Técnico asociado
- Impacto en el caso

### Seeds sugeridos
- Caso relacionado: **DG-002**
- Equipo: **Samsung A54**
- Técnico asociado: **Laura Gómez**
- Impacto en el caso: **Bloquea pase a reparación completa**

---

## 16. Subbloque: Compatibilidad y observaciones

## Contenedor recomendado
**VBox**

### Campos visibles
- Compatibilidad
- Observación técnica
- Variante sugerida

### Seeds sugeridos
- Compatibilidad: **Samsung A54 / Redmi compatible parcial**
- Observación técnica: **Confirmar pinaje antes de instalar**
- Variante sugerida: **Genérico Tipo-C modelo corto**

---

## 17. Subbloque: Próximo paso

## Contenedor recomendado
**VBox**

### Campos visibles
- Acción sugerida
- Prioridad
- Cierre del movimiento

### Seeds sugeridos
- Acción sugerida: **Solicitar pieza y mantener caso en espera**
- Prioridad: **Alta**
- Cierre del movimiento: **No**

---

## 18. Subbloque: Acciones rápidas

## Contenedor recomendado
**VBox** o `HBox` apilado según el espacio.

### Botones oficiales
- `Button`: **Abrir caso**
- `Button`: **Reservar pieza**
- `Button`: **Marcar usada**
- `Button`: **Solicitar repuesto**
- `Button`: **Abrir inventario**
- `Button`: **Liberar reserva**

### Tooltips
- Abrir caso: **Abrir el caso técnico relacionado con este repuesto**
- Reservar pieza: **Reservar la pieza seleccionada para un caso o trabajo técnico**
- Marcar usada: **Registrar la pieza como consumida en la reparación**
- Solicitar repuesto: **Generar o registrar la necesidad de pedir esta pieza**
- Abrir inventario: **Abrir el módulo Inventario con la pieza seleccionada**
- Liberar reserva: **Liberar la pieza reservada si ya no se requiere para el caso**

---

## 19. Vista o subvista de formulario de repuestos

Aunque la bandeja sea la vista por defecto, el módulo debe contemplar un formulario principal de pieza y movimiento operativo.

## Contenedor recomendado del formulario
**ScrollPane** con un **VBox** interno y bloques organizados en `GridPane`.

### Estructura interna del formulario
1. Resumen del repuesto
2. Disponibilidad y estado
3. Relación con caso técnico
4. Solicitud o abastecimiento
5. Movimiento del repuesto
6. Cierre o siguiente paso

---

## 20. Bloque 1 del formulario: Resumen del repuesto

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Repuesto
- Referencia
- Categoría
- Compatibilidad

### Controles sugeridos
- `TextField` para nombre del repuesto
- `TextField` para referencia
- `ComboBox<String>` para categoría
- `TextField` para compatibilidad

### Valores seed sugeridos de categoría
- **Pantalla**
- **Batería**
- **Puerto**
- **Cámara**
- **Flex**
- **Accesorio técnico**
- **Otro**

### Regla conceptual
Este bloque debe dejar claro qué pieza es y para qué sirve técnicamente.

---

## 21. Bloque 2 del formulario: Disponibilidad y estado

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Estado actual
- Cantidad disponible
- Stock mínimo
- Falta crítica

### Controles sugeridos
- `ComboBox<String>` para estado actual
- `TextField` para cantidad disponible
- `TextField` para stock mínimo
- `CheckBox` para falta crítica

### Valores seed sugeridos de estado
- **Disponible**
- **Reservado**
- **Usado**
- **Pendiente**
- **Solicitado**
- **Sin stock**
- **Liberado**

---

## 22. Bloque 3 del formulario: Relación con caso técnico

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Caso relacionado
- Equipo
- Técnico asociado
- Observación técnica

### Controles sugeridos
- `TextField` o `ComboBox<String>` para caso relacionado
- `TextField` para equipo
- `ComboBox<String>` para técnico asociado
- `TextArea` para observación técnica

### Regla conceptual
Este bloque es lo que diferencia Repuestos de un inventario genérico.

---

## 23. Bloque 4 del formulario: Solicitud o abastecimiento

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Solicitar repuesto
- Prioridad de compra
- Proveedor sugerido
- Nota de solicitud

### Controles sugeridos
- `CheckBox` para solicitar repuesto
- `ComboBox<String>` para prioridad de compra
- `TextField` para proveedor sugerido
- `TextArea` corta para nota de solicitud

### Valores seed sugeridos de prioridad de compra
- **Alta**
- **Media**
- **Baja**

---

## 24. Bloque 5 del formulario: Movimiento del repuesto

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Reservar pieza
- Marcar usada
- Liberar reserva
- Fecha de movimiento
- Responsable del movimiento

### Controles sugeridos
- `CheckBox` para reservar pieza
- `CheckBox` para marcar usada
- `CheckBox` para liberar reserva
- `DatePicker` para fecha de movimiento
- `ComboBox<String>` para responsable del movimiento

### Regla conceptual
Este bloque registra la acción operativa principal que el sistema necesita sobre la pieza.

---

## 25. Bloque 6 del formulario: Cierre o siguiente paso

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Siguiente acción
- Cerrar movimiento
- Nota final

### Controles sugeridos
- `TextArea` corta para siguiente acción
- `CheckBox` para cerrar movimiento
- `TextArea` para nota final

### Regla conceptual
Este bloque conecta la pieza con la siguiente tarea del taller o deja resuelto el movimiento actual.

---

## 26. Botones finales del formulario

## Contenedor recomendado
**HBox**

### Botones oficiales
- `Button`: **Guardar repuesto**
- `Button`: **Guardar y reservar**
- `Button`: **Guardar y solicitar**
- `Button`: **Cancelar**

### Tooltips
- Guardar repuesto: **Registrar la información actual del repuesto sin cambiar todavía de etapa**
- Guardar y reservar: **Guardar la ficha y reservar la pieza para el caso asociado**
- Guardar y solicitar: **Guardar la ficha y registrar la necesidad de pedir la pieza**
- Cancelar: **Cerrar el formulario sin guardar cambios**

---

## 27. Submódulos conceptuales oficiales dentro del módulo Repuestos

Aunque visualmente viva como un solo módulo, sus áreas conceptuales oficiales son estas:
- Bandeja de repuestos activos
- Piezas requeridas por caso
- Reservas y consumo
- Bajo stock y faltantes
- Solicitud de repuesto
- Compatibilidad y observaciones técnicas
- Historial de movimientos de repuesto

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
No usar `TabPane` ni estructuras más complejas en esta primera versión. La lectura debe ser lineal, técnica y operativa.

---

## 29. Textos oficiales del módulo Repuestos

### Labels y títulos
- Repuestos
- Piezas requeridas por caso, reservas, consumo, faltantes y solicitud de repuestos
- Buscar
- Estado
- Categoría
- Caso
- Sucursal
- Fecha
- Solo faltantes o bloqueantes
- Bandeja de repuestos activos
- Repuesto
- Compatibilidad
- Cantidad
- Caso relacionado
- Responsable
- Siguiente acción
- Referencia
- Cantidad disponible
- Reserva activa
- Uso pendiente
- Equipo
- Impacto en el caso
- Observación técnica
- Variante sugerida
- Acción sugerida
- Prioridad
- Proveedor sugerido
- Nota de solicitud
- Nota final

### Botones
- Actualizar repuestos
- Exportar piezas
- Abrir repuesto
- Limpiar filtros
- Abrir ficha de repuesto
- Abrir caso
- Reservar pieza
- Marcar usada
- Solicitar repuesto
- Abrir inventario
- Liberar reserva
- Guardar repuesto
- Guardar y reservar
- Guardar y solicitar
- Cancelar

---

## 30. Reglas visuales específicas del módulo Repuestos

- la bandeja de repuestos debe ser la pieza dominante del módulo
- el panel derecho debe mantener contexto técnico, caso asociado y siguiente acción de la pieza seleccionada
- el formulario debe dividirse en bloques claros y secuenciales
- la diferencia entre disponible, reservado, usado, solicitado y sin stock debe verse con mucha claridad
- la compatibilidad debe ser visible sin volver el módulo demasiado denso
- la prioridad visual debe estar en el apoyo al taller y no en decoración
- no abusar de paneles redondeados ni tarjetas infantiles
- el módulo debe sentirse técnico, sobrio y útil para trabajo diario

---

## 31. Relación del módulo Repuestos con otros módulos

Repuestos debe conectarse conceptualmente con:
- Diagnóstico
- Reparaciones
- Inventario
- Proveedores
- Compras
- Entrega
- Reportes

Su trabajo es convertir la necesidad de una pieza en una operación clara, trazable y útil para que el taller no se frene.

---

## 32. Decisión escrita en piedra

El módulo Repuestos de AppDemo debe construirse como una vista técnico-operativa con `BorderPane` raíz, encabezado superior en `VBox`, filtros en `FlowPane`, un `SplitPane` central con `TableView` de piezas a la izquierda y resumen contextual en `ScrollPane/VBox` a la derecha, además de un formulario interno de movimiento organizado mediante `ScrollPane` y bloques en `GridPane`.

---

## 33. Cierre

Este módulo debe transmitir que AppDemo no pierde repuestos entre diagnósticos y reparaciones. Cada pieza debe poder relacionarse con un caso, reservarse, usarse, solicitarse o marcarse como faltante dentro de una aplicación desktop ordenada y autocontenida.