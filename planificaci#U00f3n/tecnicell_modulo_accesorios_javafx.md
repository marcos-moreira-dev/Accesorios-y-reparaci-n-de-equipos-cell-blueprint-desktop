# Lienzo del módulo Accesorios para AppDemo en JavaFX

## 1. Identidad del módulo

### Nombre oficial del módulo en el menú
**Accesorios**

### Texto visible del botón del sidebar
**Accesorios**

### Tooltip del botón del sidebar
**Consultar catálogo comercial, variantes, precios, stock visible y sugerencias de venta de accesorios**

### Ícono conceptual
Accesorio, vitrina comercial, producto de mostrador o catálogo de tienda.

### Título visible en pantalla
**Accesorios**

### Subtítulo visible en pantalla
**Catálogo comercial, variantes, precios, stock visible y relación opcional con casos técnicos**

### Tipo de módulo
Módulo comercial-operativo de catálogo de productos.

### Objetivo del módulo
Permitir que AppDemo mantenga un catálogo claro de accesorios listos para venta, mostrando categoría, variante, compatibilidad, precio, stock comercial, rotación y posible relación con casos técnicos o ventas complementarias.

---

## 2. Rol del módulo dentro de la arquitectura GUI

Accesorios no debe sentirse como una tienda online ni como una hoja de cálculo con productos. Debe verse como el catálogo comercial vivo del mostrador, conectado con Venta rápida, Inventario y la atención al cliente.

### Regla arquitectónica principal
Cuando el usuario entre al módulo Accesorios, la región central principal del sistema debe reemplazarse por una vista completa llamada conceptualmente:
**AccesoriosView**

### Filosofía de diseño
Este módulo debe transmitir:
- orden comercial
- claridad visual del catálogo
- facilidad para ubicar productos vendibles
- relación entre accesorio, stock y utilidad comercial
- apoyo a la venta rápida y al upsell técnico

### Qué no debe hacer
- no debe reemplazar Venta rápida
- no debe convertirse en e-commerce
- no debe confundirse con Inventario técnico ni con Repuestos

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
- `Label` principal: **Accesorios**
- `Label` secundaria: **Catálogo comercial, variantes, precios, stock visible y relación opcional con casos técnicos**

### Zona derecha
Un **HBox** con:
- `Button` secundario: **Actualizar catálogo**
- `Button` secundario: **Exportar accesorios**
- `Button` principal: **Abrir accesorio**

## Controles exactos

### Label principal
- Control: `Label`
- Texto exacto: **Accesorios**

### Label secundaria
- Control: `Label`
- Texto exacto: **Catálogo comercial, variantes, precios, stock visible y relación opcional con casos técnicos**

### Botón secundario 1
- Control: `Button`
- Texto exacto: **Actualizar catálogo**
- Tooltip: **Recargar los accesorios visibles en el catálogo principal**

### Botón secundario 2
- Control: `Button`
- Texto exacto: **Exportar accesorios**
- Tooltip: **Exportar la vista visible del catálogo comercial**

### Botón principal
- Control: `Button`
- Texto exacto: **Abrir accesorio**
- Tooltip: **Abrir la ficha o formulario del accesorio seleccionado**

---

## 6. Franja inferior del encabezado: filtros principales

## Contenedor recomendado
**FlowPane**

## Función
Permitir localizar accesorios disponibles, destacados, agotados, compatibles con ciertos equipos o útiles para venta complementaria.

## Controles recomendados

### Búsqueda principal
- Control: `TextField`
- Label asociado: **Buscar**
- Placeholder exacto: **Accesorio, categoría, variante, compatibilidad o referencia**
- Tooltip: **Buscar accesorios por nombre, categoría, compatibilidad, variante o texto relacionado**

### Filtro de estado comercial
- Control: `ComboBox<String>`
- Label asociado: **Estado**
- Valores seed:
  - **Todos**
  - **Disponible**
  - **Bajo stock**
  - **Agotado**
  - **Destacado**
  - **Alta rotación**
  - **Baja rotación**
  - **Pendiente de reposición**
- Tooltip: **Filtrar accesorios según su estado comercial actual**

### Filtro de categoría
- Control: `ComboBox<String>`
- Label asociado: **Categoría**
- Valores seed:
  - **Todas**
  - **Mica**
  - **Cable**
  - **Cargador**
  - **Audífonos**
  - **Adaptador**
  - **Memoria**
  - **Power bank**
  - **Accesorio general**
- Tooltip: **Filtrar accesorios por categoría principal**

### Filtro de compatibilidad
- Control: `ComboBox<String>` o `TextField`
- Label asociado: **Compatibilidad**
- Valores seed sugeridos:
  - **Todas**
  - **iPhone 11**
  - **Samsung A54**
  - **Redmi Note 12**
  - **Universal USB-C**
  - **Lightning**
- Tooltip: **Filtrar accesorios según compatibilidad con equipo o conector**

### Filtro de sucursal
- Control: `ComboBox<String>`
- Label asociado: **Sucursal**
- Valores seed:
  - **Todas**
  - **Matriz Centro**
  - **Norte Mall**
  - **Sur Express**
- Tooltip: **Filtrar accesorios por sucursal o zona comercial**

### Filtro de fecha
- Control: `DatePicker`
- Label asociado: **Fecha**
- Tooltip: **Consultar actividad comercial del accesorio en una fecha concreta**

### Opción rápida
- Control: `CheckBox`
- Texto exacto: **Solo destacados o con baja existencia**
- Tooltip: **Mostrar únicamente accesorios comerciales relevantes para venta o reposición**

### Botón limpiar
- Control: `Button`
- Texto exacto: **Limpiar filtros**
- Tooltip: **Restablecer la búsqueda y todos los filtros del módulo**

---

## 7. Cuerpo principal del módulo

## Contenedor recomendado
**SplitPane** horizontal en la región `center` del `BorderPane` raíz.

### Distribución principal
- panel izquierdo: catálogo de accesorios y tabla principal
- panel derecho: resumen persistente del accesorio seleccionado

### Proporción sugerida
- panel izquierdo: 68%
- panel derecho: 32%

---

## 8. Panel izquierdo del cuerpo principal

## Contenedor recomendado
**BorderPane**

### Estructura interna
- `top`: resumen ligero de resultados y acciones rápidas
- `center`: `TableView` principal de accesorios
- `bottom`: pie de paginación y resumen de cantidad

---

## 9. Franja superior del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos recomendados
- `Label`: **Catálogo de accesorios**
- `Label`: **19 accesorios visibles**
- `Region` expansora para empujar acciones a la derecha
- `Button`: **Abrir ficha comercial**

### Tooltips sugeridos
- Catálogo de accesorios: **Listado principal de accesorios visibles según los filtros actuales**
- 19 accesorios visibles: **Cantidad visible de accesorios según la consulta actual**
- Abrir ficha comercial: **Abrir el formulario detallado del accesorio seleccionado**

---

## 10. TableView principal de accesorios

## Función
Ser la pieza dominante del módulo y permitir una lectura rápida de qué accesorios existen, qué stock comercial tienen y cómo se posicionan dentro de la operación del local.

## Contenedor
`TableView<AccesoriosRowModel>`

### Columnas oficiales
- Accesorio
- Categoría
- Variante
- Compatibilidad
- Precio
- Stock
- Estado
- Sugerencia comercial

### Seeds oficiales
1. Mica templada iPhone 11 | Mica | Transparente | iPhone 11 | $ 8.00 | 6 | Disponible | Venta de mostrador
2. Cable USB-C 1m | Cable | Negro | Universal USB-C | $ 6.50 | 2 | Bajo stock | Venta ligada a caso
3. Cargador 20W | Cargador | Blanco | Universal USB-C | $ 12.00 | 0 | Agotado | Reposición urgente
4. Audífonos Bluetooth | Audífonos | Negro | Universal | $ 25.00 | 3 | Destacado | Alta rotación
5. Adaptador OTG | Adaptador | USB-C a USB | Universal USB-C | $ 5.00 | 4 | Disponible | Complemento de retiro
6. Power bank 10000 mAh | Power bank | Negro | Universal | $ 22.00 | 1 | Pendiente de reposición | Baja existencia

### Tooltip general de la tabla
**Seleccione un accesorio para consultar su variante, precio, stock visible, uso comercial y la siguiente acción sugerida**

### Regla visual
Esta tabla debe ser la pieza dominante del módulo, más importante que cualquier bloque secundario.

---

## 11. Pie del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos sugeridos
- `Label`: **Mostrando 6 de 19 accesorios**
- `Label`: **Página 1 de 4**
- `Button`: **Anterior**
- `Button`: **Siguiente**

### Tooltips
- Mostrando 6 de 19 accesorios: **Resumen de resultados visibles según la consulta actual**
- Página 1 de 4: **Página actual dentro del catálogo de accesorios**
- Anterior: **Ir a la página anterior de resultados**
- Siguiente: **Ir a la página siguiente de resultados**

### Regla técnica
La paginación debe ser obligatoria si el catálogo tiene suficiente volumen de seeds.

---

## 12. Panel derecho del cuerpo principal

## Contenedor recomendado
**ScrollPane** con un **VBox** interno llamado conceptualmente `accesoriosSummaryPanel`.

## Función
Mantener visible el contexto comercial del accesorio seleccionado y dejar clara su disponibilidad, variante y siguiente acción sugerida.

### Subbloques internos
1. Resumen del accesorio
2. Variante y compatibilidad
3. Precio y estado comercial
4. Stock visible y rotación
5. Uso sugerido
6. Acciones rápidas

---

## 13. Subbloque: Resumen del accesorio

## Contenedor recomendado
**VBox**

### Campos visibles
- Accesorio
- Categoría
- Referencia
- Responsable comercial

### Seeds sugeridos
- Accesorio: **Cable USB-C 1m**
- Categoría: **Cable**
- Referencia: **ACC-002**
- Responsable comercial: **Ana Vera**

---

## 14. Subbloque: Variante y compatibilidad

## Contenedor recomendado
**GridPane**

### Campos visibles
- Variante
- Compatibilidad
- Color o presentación
- Observación comercial

### Seeds sugeridos
- Variante: **Negro 1 metro**
- Compatibilidad: **Universal USB-C**
- Color o presentación: **Negro**
- Observación comercial: **Se vende bien junto con cargadores y equipos recién reparados**

### Regla visual
Este bloque debe dejar clara la diferencia entre accesorio base y variante comercial.

---

## 15. Subbloque: Precio y estado comercial

## Contenedor recomendado
**GridPane**

### Campos visibles
- Precio base
- Ajuste simple
- Estado comercial
- Destacado

### Seeds sugeridos
- Precio base: **$ 6.50**
- Ajuste simple: **$ 0.00**
- Estado comercial: **Bajo stock**
- Destacado: **No**

---

## 16. Subbloque: Stock visible y rotación

## Contenedor recomendado
**GridPane**

### Campos visibles
- Stock actual
- Stock mínimo
- Rotación
- Reposición sugerida

### Seeds sugeridos
- Stock actual: **2**
- Stock mínimo: **4**
- Rotación: **Alta**
- Reposición sugerida: **Sí**

---

## 17. Subbloque: Uso sugerido

## Contenedor recomendado
**VBox**

### Campos visibles
- Uso principal
- Venta ligada a caso
- Siguiente oportunidad

### Seeds sugeridos
- Uso principal: **Mostrador comercial**
- Venta ligada a caso: **Sí**
- Siguiente oportunidad: **Ofrecer junto a retiro de Samsung A54**

---

## 18. Subbloque: Acciones rápidas

## Contenedor recomendado
**VBox** o `HBox` apilado según el espacio.

### Botones oficiales
- `Button`: **Abrir ficha**
- `Button`: **Abrir venta rápida**
- `Button`: **Ajustar precio**
- `Button`: **Marcar destacado**
- `Button`: **Mover a inventario**
- `Button`: **Solicitar reposición**

### Tooltips
- Abrir ficha: **Abrir la ficha completa del accesorio seleccionado**
- Abrir venta rápida: **Abrir el módulo Venta rápida con este accesorio como referencia inicial**
- Ajustar precio: **Registrar un ajuste simple sobre el precio del accesorio**
- Marcar destacado: **Resaltar el accesorio como recomendado o prioritario para venta**
- Mover a inventario: **Abrir o relacionar el accesorio con el módulo Inventario**
- Solicitar reposición: **Registrar la necesidad de reponer este accesorio**

---

## 19. Vista o subvista de formulario de accesorios

Aunque el catálogo sea la vista por defecto, el módulo debe contemplar un formulario principal de ficha comercial del accesorio.

## Contenedor recomendado del formulario
**ScrollPane** con un **VBox** interno y bloques organizados en `GridPane`.

### Estructura interna del formulario
1. Resumen del accesorio
2. Variante y compatibilidad
3. Precio y estado comercial
4. Stock visible
5. Relación de venta
6. Cierre o siguiente paso

---

## 20. Bloque 1 del formulario: Resumen del accesorio

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Nombre del accesorio
- Referencia
- Categoría
- Tipo comercial

### Controles sugeridos
- `TextField` para nombre del accesorio
- `TextField` para referencia
- `ComboBox<String>` para categoría
- `ComboBox<String>` para tipo comercial

### Valores seed sugeridos de categoría
- **Mica**
- **Cable**
- **Cargador**
- **Audífonos**
- **Adaptador**
- **Memoria**
- **Power bank**
- **Accesorio general**

### Valores seed sugeridos de tipo comercial
- **Venta libre**
- **Complementario**
- **Mixto**

### Regla conceptual
Este bloque debe dejar claro qué producto es y cómo se posiciona comercialmente.

---

## 21. Bloque 2 del formulario: Variante y compatibilidad

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Variante
- Compatibilidad
- Color o presentación
- Observación de compatibilidad

### Controles sugeridos
- `TextField` para variante
- `TextField` o `ComboBox<String>` para compatibilidad
- `TextField` para color o presentación
- `TextArea` corta para observación de compatibilidad

### Regla conceptual
Este bloque es el que evita que el catálogo se vea simplón o poco realista.

---

## 22. Bloque 3 del formulario: Precio y estado comercial

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Precio base
- Ajuste simple
- Estado comercial
- Destacado

### Controles sugeridos
- `TextField` para precio base
- `TextField` para ajuste simple
- `ComboBox<String>` para estado comercial
- `CheckBox` para destacado

### Valores seed sugeridos de estado comercial
- **Disponible**
- **Bajo stock**
- **Agotado**
- **Destacado**
- **Alta rotación**
- **Baja rotación**
- **Pendiente de reposición**

---

## 23. Bloque 4 del formulario: Stock visible

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Stock actual
- Stock mínimo
- Ubicación comercial
- Alerta crítica

### Controles sugeridos
- `TextField` para stock actual
- `TextField` para stock mínimo
- `ComboBox<String>` para ubicación comercial
- `CheckBox` para alerta crítica

### Valores seed sugeridos de ubicación comercial
- **Mostrador**
- **Matriz Centro**
- **Norte Mall**
- **Sur Express**

---

## 24. Bloque 5 del formulario: Relación de venta

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Venta sugerida con caso
- Tipo de oportunidad
- Última venta
- Observación comercial

### Controles sugeridos
- `CheckBox` para venta sugerida con caso
- `ComboBox<String>` para tipo de oportunidad
- `TextField` para última venta
- `TextArea` para observación comercial

### Valores seed sugeridos de tipo de oportunidad
- **Mostrador**
- **Retiro de equipo**
- **Complemento de reparación**
- **Venta recomendada**

### Regla conceptual
Este bloque conecta Accesorios con el flujo real de atención y upsell del negocio.

---

## 25. Bloque 6 del formulario: Cierre o siguiente paso

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Acción sugerida
- Solicitar reposición
- Mover a venta rápida
- Nota final

### Controles sugeridos
- `TextArea` corta para acción sugerida
- `CheckBox` para solicitar reposición
- `CheckBox` para mover a venta rápida
- `TextArea` para nota final

### Regla conceptual
Este bloque conecta la ficha del accesorio con la siguiente acción comercial u operativa.

---

## 26. Botones finales del formulario

## Contenedor recomendado
**HBox**

### Botones oficiales
- `Button`: **Guardar accesorio**
- `Button`: **Guardar y abrir venta rápida**
- `Button`: **Guardar y solicitar reposición**
- `Button`: **Cancelar**

### Tooltips
- Guardar accesorio: **Registrar la información actual del accesorio sin ejecutar otra acción adicional**
- Guardar y abrir venta rápida: **Guardar la ficha y abrir el flujo de venta con este accesorio**
- Guardar y solicitar reposición: **Guardar la ficha y marcar el accesorio para reabastecimiento**
- Cancelar: **Cerrar el formulario sin guardar cambios**

---

## 27. Submódulos conceptuales oficiales dentro del módulo Accesorios

Aunque visualmente viva como un solo módulo, sus áreas conceptuales oficiales son estas:
- Catálogo de accesorios
- Categorías y variantes
- Precios y oferta comercial
- Stock comercial
- Accesorios vinculables a casos
- Rotación y destacados
- Historial comercial del accesorio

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

## 29. Textos oficiales del módulo Accesorios

### Labels y títulos
- Accesorios
- Catálogo comercial, variantes, precios, stock visible y relación opcional con casos técnicos
- Buscar
- Estado
- Categoría
- Compatibilidad
- Sucursal
- Fecha
- Solo destacados o con baja existencia
- Catálogo de accesorios
- Accesorio
- Variante
- Precio
- Stock
- Estado comercial
- Sugerencia comercial
- Referencia
- Responsable comercial
- Precio base
- Ajuste simple
- Stock actual
- Stock mínimo
- Rotación
- Reposición sugerida
- Uso principal
- Venta ligada a caso
- Siguiente oportunidad
- Observación comercial
- Nota final

### Botones
- Actualizar catálogo
- Exportar accesorios
- Abrir accesorio
- Limpiar filtros
- Abrir ficha comercial
- Abrir ficha
- Abrir venta rápida
- Ajustar precio
- Marcar destacado
- Mover a inventario
- Solicitar reposición
- Guardar accesorio
- Guardar y abrir venta rápida
- Guardar y solicitar reposición
- Cancelar

---

## 30. Reglas visuales específicas del módulo Accesorios

- el catálogo de accesorios debe ser la pieza dominante del módulo
- el panel derecho debe mantener contexto comercial, variante, stock y siguiente acción sugerida del accesorio seleccionado
- el formulario debe dividirse en bloques claros y secuenciales
- la diferencia entre categoría, variante y compatibilidad debe ser evidente
- bajo stock, agotado y pendiente de reposición deben verse con mucha claridad
- la prioridad visual debe estar en la utilidad comercial del accesorio y no en decoración
- no abusar de paneles redondeados ni tarjetas infantiles
- el módulo debe sentirse comercial, claro y útil para trabajo diario

---

## 31. Relación del módulo Accesorios con otros módulos

Accesorios debe conectarse conceptualmente con:
- Venta rápida
- Inventario
- Caja
- Clientes
- Entrega
- Reportes

Su trabajo es mantener una cara comercial ordenada de los productos que AppDemo ofrece desde mostrador o como complemento de su operación técnica.

---

## 32. Decisión escrita en piedra

El módulo Accesorios de AppDemo debe construirse como una vista comercial-operativa con `BorderPane` raíz, encabezado superior en `VBox`, filtros en `FlowPane`, un `SplitPane` central con `TableView` de accesorios a la izquierda y resumen contextual en `ScrollPane/VBox` a la derecha, además de un formulario interno de ficha comercial organizado mediante `ScrollPane` y bloques en `GridPane`.

---

## 33. Cierre

Este módulo debe transmitir que AppDemo no vende accesorios de memoria ni con criterios sueltos. Cada accesorio debe tener variante, precio, stock visible, estado comercial y relación clara con la operación del negocio dentro de una aplicación desktop ordenada y autocontenida.

