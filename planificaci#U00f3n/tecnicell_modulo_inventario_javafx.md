# Lienzo del módulo Inventario para AppDemo en JavaFX

## 1. Identidad del módulo

### Nombre oficial del módulo en el menú
**Inventario**

### Texto visible del botón del sidebar
**Inventario**

### Tooltip del botón del sidebar
**Consultar existencias, bajo stock, movimientos, ubicaciones y relación entre inventario técnico y comercial**

### Ícono conceptual
Caja, estantería, stock o control de existencias.

### Título visible en pantalla
**Inventario**

### Subtítulo visible en pantalla
**Existencias generales, stock técnico y comercial, alertas, ajustes y movimientos del inventario**

### Tipo de módulo
Módulo administrativo-operativo de control de existencias.

### Objetivo del módulo
Permitir que AppDemo controle con claridad qué productos y piezas tiene disponibles, cuáles están en bajo stock, cuáles están reservados, vendidos o usados, en qué ubicación se encuentran y qué acciones de ajuste o reposición deben realizarse.

---

## 2. Rol del módulo dentro de la arquitectura GUI

Inventario no debe sentirse como una lista estática de productos ni como una simple bodega digital. Debe verse como la base compartida entre el mostrador comercial y el taller técnico.

### Regla arquitectónica principal
Cuando el usuario entre al módulo Inventario, la región central principal del sistema debe reemplazarse por una vista completa llamada conceptualmente:
**InventarioView**

### Filosofía de diseño
Este módulo debe transmitir:
- control claro de existencias
- distinción entre stock técnico y comercial
- visibilidad de alertas y faltantes
- relación con ventas, reparaciones y repuestos
- orden operativo sin complejidad excesiva

### Qué no debe hacer
- no debe reemplazar Repuestos
- no debe convertirse en ERP de almacén pesado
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
- `Label` principal: **Inventario**
- `Label` secundaria: **Existencias generales, stock técnico y comercial, alertas, ajustes y movimientos del inventario**

### Zona derecha
Un **HBox** con:
- `Button` secundario: **Actualizar inventario**
- `Button` secundario: **Exportar inventario**
- `Button` principal: **Abrir ítem**

## Controles exactos

### Label principal
- Control: `Label`
- Texto exacto: **Inventario**

### Label secundaria
- Control: `Label`
- Texto exacto: **Existencias generales, stock técnico y comercial, alertas, ajustes y movimientos del inventario**

### Botón secundario 1
- Control: `Button`
- Texto exacto: **Actualizar inventario**
- Tooltip: **Recargar los ítems visibles en la bandeja del módulo**

### Botón secundario 2
- Control: `Button`
- Texto exacto: **Exportar inventario**
- Tooltip: **Exportar la vista visible de existencias y movimientos**

### Botón principal
- Control: `Button`
- Texto exacto: **Abrir ítem**
- Tooltip: **Abrir la ficha o formulario del ítem seleccionado**

---

## 6. Franja inferior del encabezado: filtros principales

## Contenedor recomendado
**FlowPane**

## Función
Permitir localizar ítems disponibles, en bajo stock, reservados, usados, vendidos o pendientes de reposición, diferenciando inventario técnico y comercial.

## Controles recomendados

### Búsqueda principal
- Control: `TextField`
- Label asociado: **Buscar**
- Placeholder exacto: **Ítem, categoría, compatibilidad, ubicación o referencia**
- Tooltip: **Buscar ítems por nombre, categoría, ubicación, compatibilidad o texto relacionado**

### Filtro de estado
- Control: `ComboBox<String>`
- Label asociado: **Estado**
- Valores seed:
  - **Todos**
  - **Disponible**
  - **Bajo stock**
  - **Reservado**
  - **Vendido**
  - **Usado**
  - **Ajustado**
  - **Pendiente de reposición**
  - **Sin stock**
- Tooltip: **Filtrar ítems según su estado actual dentro del inventario**

### Filtro de tipo de ítem
- Control: `ComboBox<String>`
- Label asociado: **Tipo**
- Valores seed:
  - **Todos**
  - **Técnico**
  - **Comercial**
  - **Mixto**
- Tooltip: **Filtrar ítems según su uso técnico, comercial o mixto**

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
  - **Cable**
  - **Cargador**
  - **Mica**
  - **Accesorio**
  - **Otro**
- Tooltip: **Filtrar ítems según su categoría principal**

### Filtro de ubicación
- Control: `ComboBox<String>`
- Label asociado: **Ubicación**
- Valores seed:
  - **Todas**
  - **Mostrador**
  - **Bodega técnica**
  - **Matriz Centro**
  - **Norte Mall**
  - **Sur Express**
- Tooltip: **Filtrar ítems según su ubicación física principal**

### Filtro de fecha
- Control: `DatePicker`
- Label asociado: **Fecha**
- Tooltip: **Consultar movimientos o actividad del inventario en una fecha concreta**

### Opción rápida
- Control: `CheckBox`
- Texto exacto: **Solo bajo stock o sin stock**
- Tooltip: **Mostrar únicamente ítems que requieren atención inmediata o reposición**

### Botón limpiar
- Control: `Button`
- Texto exacto: **Limpiar filtros**
- Tooltip: **Restablecer la búsqueda y todos los filtros del módulo**

---

## 7. Cuerpo principal del módulo

## Contenedor recomendado
**SplitPane** horizontal en la región `center` del `BorderPane` raíz.

### Distribución principal
- panel izquierdo: bandeja de inventario y tabla principal
- panel derecho: resumen persistente del ítem seleccionado

### Proporción sugerida
- panel izquierdo: 68%
- panel derecho: 32%

---

## 8. Panel izquierdo del cuerpo principal

## Contenedor recomendado
**BorderPane**

### Estructura interna
- `top`: resumen ligero de resultados y acciones rápidas
- `center`: `TableView` principal de inventario
- `bottom`: pie de paginación y resumen de cantidad

---

## 9. Franja superior del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos recomendados
- `Label`: **Bandeja de inventario general**
- `Label`: **22 ítems visibles**
- `Region` expansora para empujar acciones a la derecha
- `Button`: **Abrir ficha de inventario**

### Tooltips sugeridos
- Bandeja de inventario general: **Listado principal de existencias visibles según los filtros actuales**
- 22 ítems visibles: **Cantidad visible de ítems según la consulta actual**
- Abrir ficha de inventario: **Abrir el formulario detallado del ítem seleccionado**

---

## 10. TableView principal de inventario

## Función
Ser la pieza dominante del módulo y permitir una lectura rápida de qué existe, qué se está agotando y qué ítems están siendo usados o vendidos.

## Contenedor
`TableView<InventarioRowModel>`

### Columnas oficiales
- Ítem
- Tipo
- Categoría
- Stock actual
- Stock mínimo
- Ubicación
- Estado
- Última actividad

### Seeds oficiales
1. Mica templada iPhone 11 | Comercial | Mica | 6 | 3 | Mostrador | Disponible | Venta rápida reciente
2. Cable USB-C | Comercial | Cable | 2 | 4 | Mostrador | Bajo stock | Venta ligada a caso
3. Cargador 20W | Comercial | Cargador | 0 | 2 | Mostrador | Sin stock | Reposición pendiente
4. Pantalla iPhone 11 | Técnico | Pantalla | 2 | 1 | Bodega técnica | Disponible | Reservada parcialmente
5. Batería Samsung A54 | Técnico | Batería | 1 | 2 | Bodega técnica | Bajo stock | Uso en reparación
6. Puerto USB-C genérico | Mixto | Puerto | 0 | 3 | Matriz Centro | Pendiente de reposición | Solicitud generada

### Tooltip general de la tabla
**Seleccione un ítem para consultar su stock, ubicación, relación operativa y la acción sugerida sobre el inventario**

### Regla visual
Esta tabla debe ser la pieza dominante del módulo, más importante que cualquier bloque secundario.

---

## 11. Pie del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos sugeridos
- `Label`: **Mostrando 6 de 22 ítems**
- `Label`: **Página 1 de 4**
- `Button`: **Anterior**
- `Button`: **Siguiente**

### Tooltips
- Mostrando 6 de 22 ítems: **Resumen de resultados visibles según la consulta actual**
- Página 1 de 4: **Página actual dentro de la bandeja de inventario**
- Anterior: **Ir a la página anterior de resultados**
- Siguiente: **Ir a la página siguiente de resultados**

### Regla técnica
La paginación debe ser obligatoria si la bandeja tiene suficiente volumen de seeds.

---

## 12. Panel derecho del cuerpo principal

## Contenedor recomendado
**ScrollPane** con un **VBox** interno llamado conceptualmente `inventarioSummaryPanel`.

## Función
Mantener visible el contexto operativo del ítem seleccionado y dejar clara su disponibilidad, ubicación y siguiente acción sugerida.

### Subbloques internos
1. Resumen del ítem
2. Stock y estado
3. Ubicación y variante
4. Relación operativa
5. Próximo paso
6. Acciones rápidas

---

## 13. Subbloque: Resumen del ítem

## Contenedor recomendado
**VBox**

### Campos visibles
- Ítem
- Tipo
- Categoría
- Referencia

### Seeds sugeridos
- Ítem: **Cable USB-C**
- Tipo: **Comercial**
- Categoría: **Cable**
- Referencia: **INV-002**

---

## 14. Subbloque: Stock y estado

## Contenedor recomendado
**GridPane**

### Campos visibles
- Stock actual
- Stock mínimo
- Estado actual
- Alerta crítica

### Seeds sugeridos
- Stock actual: **2**
- Stock mínimo: **4**
- Estado actual: **Bajo stock**
- Alerta crítica: **Sí**

### Regla visual
Este bloque debe leerse como situación operativa inmediata del ítem.

---

## 15. Subbloque: Ubicación y variante

## Contenedor recomendado
**GridPane**

### Campos visibles
- Ubicación principal
- Variante
- Compatibilidad
- Sucursal

### Seeds sugeridos
- Ubicación principal: **Mostrador**
- Variante: **Cable negro 1m**
- Compatibilidad: **USB-C estándar**
- Sucursal: **Matriz Centro**

---

## 16. Subbloque: Relación operativa

## Contenedor recomendado
**VBox**

### Campos visibles
- Uso principal
- Última venta o caso
- Movimiento más reciente

### Seeds sugeridos
- Uso principal: **Venta rápida**
- Última venta o caso: **VT-002**
- Movimiento más reciente: **Venta ligada a caso de retiro**

---

## 17. Subbloque: Próximo paso

## Contenedor recomendado
**VBox**

### Campos visibles
- Acción sugerida
- Prioridad
- Cierre del movimiento

### Seeds sugeridos
- Acción sugerida: **Reponer stock comercial**
- Prioridad: **Alta**
- Cierre del movimiento: **No**

---

## 18. Subbloque: Acciones rápidas

## Contenedor recomendado
**VBox** o `HBox` apilado según el espacio.

### Botones oficiales
- `Button`: **Abrir ficha**
- `Button`: **Ajustar stock**
- `Button`: **Reservar**
- `Button`: **Marcar vendido**
- `Button`: **Mover ubicación**
- `Button`: **Solicitar reposición**

### Tooltips
- Abrir ficha: **Abrir la ficha completa del ítem seleccionado**
- Ajustar stock: **Registrar un ajuste manual o corrección del stock actual**
- Reservar: **Reservar el ítem para un caso técnico o una venta prevista**
- Marcar vendido: **Registrar la salida comercial del ítem**
- Mover ubicación: **Actualizar la ubicación principal del ítem dentro del negocio**
- Solicitar reposición: **Registrar la necesidad de reponer este ítem**

---

## 19. Vista o subvista de formulario de inventario

Aunque la bandeja sea la vista por defecto, el módulo debe contemplar un formulario principal de ítem y movimiento de inventario.

## Contenedor recomendado del formulario
**ScrollPane** con un **VBox** interno y bloques organizados en `GridPane`.

### Estructura interna del formulario
1. Resumen del ítem
2. Stock y estado
3. Ubicación y variante
4. Relación operativa
5. Movimiento del inventario
6. Cierre o siguiente paso

---

## 20. Bloque 1 del formulario: Resumen del ítem

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Nombre del ítem
- Referencia
- Tipo
- Categoría
- Compatibilidad

### Controles sugeridos
- `TextField` para nombre del ítem
- `TextField` para referencia
- `ComboBox<String>` para tipo
- `ComboBox<String>` para categoría
- `TextField` para compatibilidad

### Valores seed sugeridos de tipo
- **Técnico**
- **Comercial**
- **Mixto**

### Valores seed sugeridos de categoría
- **Pantalla**
- **Batería**
- **Puerto**
- **Cámara**
- **Flex**
- **Cable**
- **Cargador**
- **Mica**
- **Accesorio**
- **Otro**

### Regla conceptual
Este bloque debe dejar claro qué es el ítem y en qué universo del negocio vive.

---

## 21. Bloque 2 del formulario: Stock y estado

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Stock actual
- Stock mínimo
- Estado actual
- Bajo stock crítico
- Disponible para venta o uso

### Controles sugeridos
- `TextField` para stock actual
- `TextField` para stock mínimo
- `ComboBox<String>` para estado actual
- `CheckBox` para bajo stock crítico
- `CheckBox` para disponible para venta o uso

### Valores seed sugeridos de estado
- **Disponible**
- **Bajo stock**
- **Reservado**
- **Vendido**
- **Usado**
- **Ajustado**
- **Pendiente de reposición**
- **Sin stock**

---

## 22. Bloque 3 del formulario: Ubicación y variante

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Ubicación principal
- Variante
- Sucursal
- Observación logística

### Controles sugeridos
- `ComboBox<String>` para ubicación principal
- `TextField` para variante
- `ComboBox<String>` para sucursal
- `TextArea` corta para observación logística

### Valores seed sugeridos de ubicación
- **Mostrador**
- **Bodega técnica**
- **Matriz Centro**
- **Norte Mall**
- **Sur Express**

---

## 23. Bloque 4 del formulario: Relación operativa

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Uso principal
- Último caso relacionado
- Última venta relacionada
- Observación operativa

### Controles sugeridos
- `ComboBox<String>` para uso principal
- `TextField` para último caso relacionado
- `TextField` para última venta relacionada
- `TextArea` para observación operativa

### Valores seed sugeridos de uso principal
- **Taller técnico**
- **Mostrador comercial**
- **Mixto**

### Regla conceptual
Este bloque es el que conecta Inventario con los demás módulos del sistema.

---

## 24. Bloque 5 del formulario: Movimiento del inventario

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Entrada
- Salida
- Ajuste manual
- Reserva
- Fecha de movimiento
- Responsable del movimiento

### Controles sugeridos
- `CheckBox` para entrada
- `CheckBox` para salida
- `CheckBox` para ajuste manual
- `CheckBox` para reserva
- `DatePicker` para fecha de movimiento
- `ComboBox<String>` para responsable del movimiento

### Regla conceptual
Aquí se registra la acción principal que modifica la situación del ítem.

---

## 25. Bloque 6 del formulario: Cierre o siguiente paso

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Acción sugerida
- Solicitar reposición
- Cerrar movimiento
- Nota final

### Controles sugeridos
- `TextArea` corta para acción sugerida
- `CheckBox` para solicitar reposición
- `CheckBox` para cerrar movimiento
- `TextArea` para nota final

### Regla conceptual
Este bloque conecta el movimiento actual del inventario con la siguiente tarea operativa del negocio.

---

## 26. Botones finales del formulario

## Contenedor recomendado
**HBox**

### Botones oficiales
- `Button`: **Guardar ítem**
- `Button`: **Guardar y ajustar**
- `Button`: **Guardar y solicitar reposición**
- `Button`: **Cancelar**

### Tooltips
- Guardar ítem: **Registrar la información actual del ítem sin ejecutar otra acción adicional**
- Guardar y ajustar: **Guardar la ficha y registrar de inmediato un ajuste o movimiento**
- Guardar y solicitar reposición: **Guardar la ficha y marcar el ítem para reabastecimiento**
- Cancelar: **Cerrar el formulario sin guardar cambios**

---

## 27. Submódulos conceptuales oficiales dentro del módulo Inventario

Aunque visualmente viva como un solo módulo, sus áreas conceptuales oficiales son estas:
- Bandeja de inventario general
- Inventario técnico
- Inventario comercial
- Bajo stock y alertas
- Ajustes y conteo
- Ubicación y variantes
- Historial de movimientos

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
No usar `TabPane` ni estructuras más complejas en esta primera versión. La lectura debe ser lineal, operativa y administrativa.

---

## 29. Textos oficiales del módulo Inventario

### Labels y títulos
- Inventario
- Existencias generales, stock técnico y comercial, alertas, ajustes y movimientos del inventario
- Buscar
- Estado
- Tipo
- Categoría
- Ubicación
- Fecha
- Solo bajo stock o sin stock
- Bandeja de inventario general
- Ítem
- Stock actual
- Stock mínimo
- Última actividad
- Referencia
- Alerta crítica
- Variante
- Compatibilidad
- Uso principal
- Último caso relacionado
- Última venta relacionada
- Observación operativa
- Acción sugerida
- Solicitar reposición
- Nota final

### Botones
- Actualizar inventario
- Exportar inventario
- Abrir ítem
- Limpiar filtros
- Abrir ficha de inventario
- Ajustar stock
- Reservar
- Marcar vendido
- Mover ubicación
- Solicitar reposición
- Guardar ítem
- Guardar y ajustar
- Guardar y solicitar reposición
- Cancelar

---

## 30. Reglas visuales específicas del módulo Inventario

- la bandeja de inventario debe ser la pieza dominante del módulo
- el panel derecho debe mantener contexto del ítem, stock y siguiente acción sugerida
- el formulario debe dividirse en bloques claros y secuenciales
- la diferencia entre inventario técnico y comercial debe ser evidente
- bajo stock, pendiente de reposición y sin stock deben verse con mucha claridad
- la prioridad visual debe estar en el control operativo de existencias y no en decoración
- no abusar de paneles redondeados ni tarjetas infantiles
- el módulo debe sentirse administrativo, claro y útil para trabajo diario

---

## 31. Relación del módulo Inventario con otros módulos

Inventario debe conectarse conceptualmente con:
- Repuestos
- Venta rápida
- Caja
- Reparaciones
- Compras
- Proveedores
- Reportes

Su trabajo es mantener una base ordenada de existencias que sirva tanto al taller como al mostrador.

---

## 32. Decisión escrita en piedra

El módulo Inventario de AppDemo debe construirse como una vista administrativo-operativa con `BorderPane` raíz, encabezado superior en `VBox`, filtros en `FlowPane`, un `SplitPane` central con `TableView` de ítems a la izquierda y resumen contextual en `ScrollPane/VBox` a la derecha, además de un formulario interno de control de existencias organizado mediante `ScrollPane` y bloques en `GridPane`.

---

## 33. Cierre

Este módulo debe transmitir que AppDemo no mezcla productos de mostrador y piezas técnicas sin criterio. Cada ítem debe tener stock claro, ubicación, estado, relación operativa y una acción sugerida dentro de una aplicación desktop ordenada y autocontenida.

