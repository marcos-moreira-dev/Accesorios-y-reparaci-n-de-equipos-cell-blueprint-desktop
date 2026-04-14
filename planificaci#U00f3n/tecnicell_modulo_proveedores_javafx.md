# Lienzo del módulo Proveedores para AppDemo en JavaFX

## 1. Identidad del módulo

### Nombre oficial del módulo en el menú
**Proveedores**

### Texto visible del botón del sidebar
**Proveedores**

### Tooltip del botón del sidebar
**Consultar proveedores, terceros técnicos, relación comercial, tiempos de respuesta y seguimiento de abastecimiento**

### Ícono conceptual
Proveedor, contacto comercial, aliado técnico o abastecimiento externo.

### Título visible en pantalla
**Proveedores**

### Subtítulo visible en pantalla
**Directorio de proveedores, relación comercial y técnica, tiempos de respuesta y seguimiento operativo**

### Tipo de módulo
Módulo administrativo-operativo de relación con proveedores y terceros.

### Objetivo del módulo
Permitir que AppDemo controle con claridad con qué proveedores trabaja, qué le compra, qué servicios externos le deriva, qué tan confiables son, cuánto tardan y qué acciones siguen pendientes con cada uno.

---

## 2. Rol del módulo dentro de la arquitectura GUI

Proveedores no debe sentirse como una libreta de contactos ni como una agenda telefónica simple. Debe verse como el punto donde el sistema ordena la relación externa del negocio con abastecedores y terceros técnicos.

### Regla arquitectónica principal
Cuando el usuario entre al módulo Proveedores, la región central principal del sistema debe reemplazarse por una vista completa llamada conceptualmente:
**ProveedoresView**

### Filosofía de diseño
Este módulo debe transmitir:
- control de relación externa
- claridad entre proveedor comercial y tercero técnico
- visibilidad de tiempos y cumplimiento
- soporte real para compras, repuestos e intervenciones externas
- orden administrativo sobrio

### Qué no debe hacer
- no debe reemplazar Compras
- no debe convertirse en CRM corporativo complejo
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
- `Label` principal: **Proveedores**
- `Label` secundaria: **Directorio de proveedores, relación comercial y técnica, tiempos de respuesta y seguimiento operativo**

### Zona derecha
Un **HBox** con:
- `Button` secundario: **Actualizar proveedores**
- `Button` secundario: **Exportar directorio**
- `Button` principal: **Abrir proveedor**

## Controles exactos

### Label principal
- Control: `Label`
- Texto exacto: **Proveedores**

### Label secundaria
- Control: `Label`
- Texto exacto: **Directorio de proveedores, relación comercial y técnica, tiempos de respuesta y seguimiento operativo**

### Botón secundario 1
- Control: `Button`
- Texto exacto: **Actualizar proveedores**
- Tooltip: **Recargar los proveedores visibles en el directorio principal**

### Botón secundario 2
- Control: `Button`
- Texto exacto: **Exportar directorio**
- Tooltip: **Exportar la vista visible del directorio de proveedores y terceros**

### Botón principal
- Control: `Button`
- Texto exacto: **Abrir proveedor**
- Tooltip: **Abrir la ficha detallada del proveedor seleccionado**

---

## 6. Franja inferior del encabezado: filtros principales

## Contenedor recomendado
**FlowPane**

## Función
Permitir localizar proveedores activos, con pedido abierto, con incidencia o con función técnica específica dentro del negocio.

## Controles recomendados

### Búsqueda principal
- Control: `TextField`
- Label asociado: **Buscar**
- Placeholder exacto: **Proveedor, contacto, rubro, servicio o referencia**
- Tooltip: **Buscar proveedores por nombre, contacto, rubro, servicio o texto relacionado**

### Filtro de estado general
- Control: `ComboBox<String>`
- Label asociado: **Estado**
- Valores seed:
  - **Todos**
  - **Activo**
  - **Frecuente**
  - **Con pedido abierto**
  - **Con incidencia**
  - **Retrasado**
  - **Inactivo**
- Tooltip: **Filtrar proveedores según su situación actual con el negocio**

### Filtro de tipo de relación
- Control: `ComboBox<String>`
- Label asociado: **Relación**
- Valores seed:
  - **Todas**
  - **Repuestos**
  - **Accesorios**
  - **Servicio externo**
  - **Mixto**
- Tooltip: **Filtrar proveedores según el tipo principal de relación con AppDemo**

### Filtro de servicio o rubro
- Control: `ComboBox<String>`
- Label asociado: **Rubro**
- Valores seed:
  - **Todos**
  - **Microsoldadura**
  - **Accesorios móviles**
  - **Repuestos generales**
  - **Validación especializada**
  - **Distribución USB-C**
- Tooltip: **Filtrar proveedores según rubro o especialidad principal**

### Filtro de sucursal
- Control: `ComboBox<String>`
- Label asociado: **Sucursal**
- Valores seed:
  - **Todas**
  - **Matriz Centro**
  - **Norte Mall**
  - **Sur Express**
- Tooltip: **Filtrar proveedores por relación principal con una sucursal o punto de atención**

### Filtro de fecha
- Control: `DatePicker`
- Label asociado: **Fecha**
- Tooltip: **Consultar actividad o seguimiento reciente del proveedor en una fecha concreta**

### Opción rápida
- Control: `CheckBox`
- Texto exacto: **Solo con pedidos o incidencias activas**
- Tooltip: **Mostrar únicamente proveedores que requieren acción operativa inmediata**

### Botón limpiar
- Control: `Button`
- Texto exacto: **Limpiar filtros**
- Tooltip: **Restablecer la búsqueda y todos los filtros del módulo**

---

## 7. Cuerpo principal del módulo

## Contenedor recomendado
**SplitPane** horizontal en la región `center` del `BorderPane` raíz.

### Distribución principal
- panel izquierdo: directorio de proveedores y tabla principal
- panel derecho: resumen persistente del proveedor seleccionado

### Proporción sugerida
- panel izquierdo: 68%
- panel derecho: 32%

---

## 8. Panel izquierdo del cuerpo principal

## Contenedor recomendado
**BorderPane**

### Estructura interna
- `top`: resumen ligero de resultados y acciones rápidas
- `center`: `TableView` principal de proveedores
- `bottom`: pie de paginación y resumen de cantidad

---

## 9. Franja superior del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos recomendados
- `Label`: **Directorio de proveedores**
- `Label`: **11 proveedores visibles**
- `Region` expansora para empujar acciones a la derecha
- `Button`: **Abrir ficha del proveedor**

### Tooltips sugeridos
- Directorio de proveedores: **Listado principal de proveedores y terceros visibles según los filtros actuales**
- 11 proveedores visibles: **Cantidad visible de proveedores según la consulta actual**
- Abrir ficha del proveedor: **Abrir el formulario detallado del proveedor seleccionado**

---

## 10. TableView principal de proveedores

## Función
Ser la pieza dominante del módulo y permitir una lectura rápida de con quién trabaja AppDemo y qué papel cumple cada proveedor.

## Contenedor
`TableView<ProveedoresRowModel>`

### Columnas oficiales
- Proveedor
- Relación
- Rubro
- Contacto
- Estado
- Tiempo habitual
- Última actividad
- Acción sugerida

### Seeds oficiales
1. MicroSoldadura Centro | Servicio externo | Microsoldadura | 0994445566 | Frecuente | 48 horas | Derivación reciente | Revisar retorno
2. Técnico Externo Norte | Servicio externo | Validación especializada | 0987771122 | Retrasado | 72 horas | Caso externo retrasado | Recontactar
3. Laboratorio Móvil GYE | Mixto | Servicio técnico externo | 0978883344 | Activo | 3 días | Envío vigente | Dar seguimiento
4. Distribuidora Accesorios Centro | Accesorios | Accesorios móviles | 0965556677 | Activo | 24 horas | Última compra comercial | Reponer stock
5. Proveedor USB-C Guayaquil | Repuestos | Distribución USB-C | 0954442233 | Con pedido abierto | 48 horas | Pedido pendiente | Confirmar llegada

### Tooltip general de la tabla
**Seleccione un proveedor para consultar su relación con el negocio, su confiabilidad, sus tiempos y la siguiente acción sugerida**

### Regla visual
Esta tabla debe ser la pieza dominante del módulo, más importante que cualquier bloque secundario.

---

## 11. Pie del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos sugeridos
- `Label`: **Mostrando 5 de 11 proveedores**
- `Label`: **Página 1 de 3**
- `Button`: **Anterior**
- `Button`: **Siguiente**

### Tooltips
- Mostrando 5 de 11 proveedores: **Resumen de resultados visibles según la consulta actual**
- Página 1 de 3: **Página actual dentro del directorio de proveedores**
- Anterior: **Ir a la página anterior de resultados**
- Siguiente: **Ir a la página siguiente de resultados**

### Regla técnica
La paginación debe ser obligatoria si el directorio tiene suficiente volumen de seeds.

---

## 12. Panel derecho del cuerpo principal

## Contenedor recomendado
**ScrollPane** con un **VBox** interno llamado conceptually `proveedoresSummaryPanel`.

## Función
Mantener visible el contexto del proveedor seleccionado y dejar clara su utilidad real para AppDemo.

### Subbloques internos
1. Resumen general del proveedor
2. Contacto y rubro
3. Relación comercial y técnica
4. Cumplimiento y tiempos
5. Última actividad y siguiente paso
6. Acciones rápidas

---

## 13. Subbloque: Resumen general del proveedor

## Contenedor recomendado
**VBox**

### Campos visibles
- Proveedor
- Estado general
- Relación principal
- Responsable interno

### Seeds sugeridos
- Proveedor: **Proveedor USB-C Guayaquil**
- Estado general: **Con pedido abierto**
- Relación principal: **Repuestos**
- Responsable interno: **Caja Matriz**

---

## 14. Subbloque: Contacto y rubro

## Contenedor recomendado
**GridPane**

### Campos visibles
- Contacto principal
- Teléfono
- Rubro
- Zona o referencia

### Seeds sugeridos
- Contacto principal: **Marco P.**
- Teléfono: **0954442233**
- Rubro: **Distribución USB-C**
- Zona o referencia: **Centro de Guayaquil**

### Regla visual
Este bloque debe sentirse útil para operación diaria, no como simple libreta.

---

## 15. Subbloque: Relación comercial y técnica

## Contenedor recomendado
**GridPane**

### Campos visibles
- Tipo de relación
- Compra habitual
- Servicio externo
- Observación operativa

### Seeds sugeridos
- Tipo de relación: **Repuestos**
- Compra habitual: **Puertos y cables USB-C**
- Servicio externo: **No**
- Observación operativa: **Útil para reposición rápida de conectores y accesorios compatibles**

---

## 16. Subbloque: Cumplimiento y tiempos

## Contenedor recomendado
**GridPane**

### Campos visibles
- Tiempo habitual
- Entrega reciente
- Incidencia abierta
- Confiabilidad percibida

### Seeds sugeridos
- Tiempo habitual: **48 horas**
- Entrega reciente: **Pendiente**
- Incidencia abierta: **No**
- Confiabilidad percibida: **Buena**

---

## 17. Subbloque: Última actividad y siguiente paso

## Contenedor recomendado
**VBox**

### Campos visibles
- Última compra o derivación
- Estado reciente
- Siguiente acción sugerida

### Seeds sugeridos
- Última compra o derivación: **Pedido abierto de puertos USB-C**
- Estado reciente: **Esperando confirmación**
- Siguiente acción sugerida: **Confirmar llegada antes de cerrar casos dependientes**

---

## 18. Subbloque: Acciones rápidas

## Contenedor recomendado
**VBox** o `HBox` apilado según el espacio.

### Botones oficiales
- `Button`: **Abrir ficha**
- `Button`: **Registrar pedido**
- `Button`: **Abrir envío externo**
- `Button`: **Ver historial**
- `Button`: **Marcar incidencia**
- `Button`: **Abrir compras**

### Tooltips
- Abrir ficha: **Abrir la ficha completa del proveedor seleccionado**
- Registrar pedido: **Registrar una compra o solicitud ligada a este proveedor**
- Abrir envío externo: **Abrir una derivación externa usando este tercero como responsable**
- Ver historial: **Consultar compras, incidencias o derivaciones previas del proveedor**
- Marcar incidencia: **Registrar un problema o retraso asociado al proveedor**
- Abrir compras: **Abrir el módulo Compras con el proveedor seleccionado**

---

## 19. Vista o subvista de formulario de proveedores

Aunque el directorio sea la vista por defecto, el módulo debe contemplar una ficha principal del proveedor.

## Contenedor recomendado del formulario
**ScrollPane** con un **VBox** interno y bloques organizados en `GridPane`.

### Estructura interna del formulario
1. Datos generales del proveedor
2. Tipo de relación
3. Condiciones operativas
4. Relación con compras y stock
5. Relación con envíos a tercero
6. Historial y siguiente paso

---

## 20. Bloque 1 del formulario: Datos generales del proveedor

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Nombre del proveedor
- Contacto principal
- Teléfono
- Rubro
- Referencia de zona

### Controles sugeridos
- `TextField` para nombre del proveedor
- `TextField` para contacto principal
- `TextField` para teléfono
- `TextField` o `ComboBox<String>` para rubro
- `TextField` para referencia de zona

### Regla conceptual
Este bloque debe dejar claro quién es el proveedor y cómo ubicarlo rápidamente.

---

## 21. Bloque 2 del formulario: Tipo de relación

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Tipo de relación
- Proveedor frecuente
- Estado actual
- Observación general

### Controles sugeridos
- `ComboBox<String>` para tipo de relación
- `CheckBox` para proveedor frecuente
- `ComboBox<String>` para estado actual
- `TextArea` para observación general

### Valores seed sugeridos de tipo de relación
- **Repuestos**
- **Accesorios**
- **Servicio externo**
- **Mixto**

### Valores seed sugeridos de estado actual
- **Activo**
- **Frecuente**
- **Con pedido abierto**
- **Con incidencia**
- **Retrasado**
- **Inactivo**

---

## 22. Bloque 3 del formulario: Condiciones operativas

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Tiempo habitual
- Disponibilidad
- Sucursal asociada
- Observación de cumplimiento

### Controles sugeridos
- `TextField` para tiempo habitual
- `ComboBox<String>` para disponibilidad
- `ComboBox<String>` para sucursal asociada
- `TextArea` para observación de cumplimiento

### Valores seed sugeridos de disponibilidad
- **Alta**
- **Media**
- **Baja**
- **Variable**

---

## 23. Bloque 4 del formulario: Relación con compras y stock

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Tipo de productos que suministra
- Pedido abierto
- Prioridad de reposición
- Observación de abastecimiento

### Controles sugeridos
- `TextField` para tipo de productos
- `CheckBox` para pedido abierto
- `ComboBox<String>` para prioridad de reposición
- `TextArea` para observación de abastecimiento

### Valores seed sugeridos de prioridad de reposición
- **Alta**
- **Media**
- **Baja**

### Regla conceptual
Este bloque conecta Proveedores con Compras, Inventario y Repuestos.

---

## 24. Bloque 5 del formulario: Relación con envíos a tercero

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Hace trabajo externo
- Tipo de servicio externo
- Última derivación
- Observación técnica

### Controles sugeridos
- `CheckBox` para hace trabajo externo
- `TextField` para tipo de servicio externo
- `TextField` para última derivación
- `TextArea` para observación técnica

### Regla conceptual
Este bloque le da soporte directo al módulo Envíos a tercero.

---

## 25. Bloque 6 del formulario: Historial y siguiente paso

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Última actividad
- Incidencia reciente
- Siguiente acción sugerida
- Nota final

### Controles sugeridos
- `TextField` para última actividad
- `TextField` o `CheckBox` para incidencia reciente
- `TextArea` corta para siguiente acción sugerida
- `TextArea` para nota final

### Regla conceptual
Este bloque mantiene viva la relación operativa y no deja al proveedor como dato estático.

---

## 26. Botones finales del formulario

## Contenedor recomendado
**HBox**

### Botones oficiales
- `Button`: **Guardar proveedor**
- `Button`: **Guardar y abrir compras**
- `Button`: **Guardar y abrir envío externo**
- `Button`: **Cancelar**

### Tooltips
- Guardar proveedor: **Registrar la información actual del proveedor**
- Guardar y abrir compras: **Guardar la ficha y abrir un flujo de compra con este proveedor**
- Guardar y abrir envío externo: **Guardar la ficha y abrir una derivación externa asociada**
- Cancelar: **Cerrar el formulario sin guardar cambios**

---

## 27. Submódulos conceptuales oficiales dentro del módulo Proveedores

Aunque visualmente viva como un solo módulo, sus áreas conceptuales oficiales son estas:
- Directorio de proveedores
- Ficha general del proveedor
- Relación comercial y técnica
- Pedidos y abastecimiento
- Servicios externos y derivaciones
- Cumplimiento y tiempos
- Historial de relación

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
No usar `TabPane` ni estructuras más complejas en esta primera versión. La lectura debe ser lineal, administrativa y operativa.

---

## 29. Textos oficiales del módulo Proveedores

### Labels y títulos
- Proveedores
- Directorio de proveedores, relación comercial y técnica, tiempos de respuesta y seguimiento operativo
- Buscar
- Estado
- Relación
- Rubro
- Sucursal
- Fecha
- Solo con pedidos o incidencias activas
- Directorio de proveedores
- Proveedor
- Contacto
- Tiempo habitual
- Última actividad
- Acción sugerida
- Estado general
- Relación principal
- Responsable interno
- Contacto principal
- Rubro
- Zona o referencia
- Compra habitual
- Servicio externo
- Confiabilidad percibida
- Última compra o derivación
- Observación general
- Observación de cumplimiento
- Observación de abastecimiento
- Observación técnica
- Nota final

### Botones
- Actualizar proveedores
- Exportar directorio
- Abrir proveedor
- Limpiar filtros
- Abrir ficha del proveedor
- Abrir ficha
- Registrar pedido
- Abrir envío externo
- Ver historial
- Marcar incidencia
- Abrir compras
- Guardar proveedor
- Guardar y abrir compras
- Guardar y abrir envío externo
- Cancelar

---

## 30. Reglas visuales específicas del módulo Proveedores

- el directorio de proveedores debe ser la pieza dominante del módulo
- el panel derecho debe mantener contexto del proveedor, utilidad operativa y siguiente acción sugerida
- el formulario debe dividirse en bloques claros y secuenciales
- la diferencia entre proveedor comercial y tercero técnico debe ser evidente
- los tiempos, incidencias y pedidos abiertos deben verse con claridad
- la prioridad visual debe estar en la confiabilidad y utilidad del proveedor para el negocio
- no abusar de paneles redondeados ni tarjetas infantiles
- el módulo debe sentirse administrativo, sobrio y útil para trabajo diario

---

## 31. Relación del módulo Proveedores con otros módulos

Proveedores debe conectarse conceptualmente con:
- Repuestos
- Inventario
- Compras
- Envíos a tercero
- Reportes
- Accesorios

Su trabajo es sostener la relación externa del negocio con abastecimiento y soporte técnico externo.

---

## 32. Decisión escrita en piedra

El módulo Proveedores de AppDemo debe construirse como una vista administrativo-operativa con `BorderPane` raíz, encabezado superior en `VBox`, filtros en `FlowPane`, un `SplitPane` central con `TableView` de proveedores a la izquierda y resumen contextual en `ScrollPane/VBox` a la derecha, además de una ficha interna organizada mediante `ScrollPane` y bloques en `GridPane`.

---

## 33. Cierre

Este módulo debe transmitir que AppDemo no compra piezas ni deriva trabajos a cualquiera sin control. Cada proveedor debe tener función clara, tiempos visibles, relación definida y trazabilidad suficiente dentro de una aplicación desktop ordenada y autocontenida.

