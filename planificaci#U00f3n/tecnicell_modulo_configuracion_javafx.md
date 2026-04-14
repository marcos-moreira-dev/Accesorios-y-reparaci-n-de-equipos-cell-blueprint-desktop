# Lienzo del módulo Configuración para AppDemo en JavaFX

## 1. Identidad del módulo

### Nombre oficial del módulo en el menú
**Configuración**

### Texto visible del botón del sidebar
**Configuración**

### Tooltip del botón del sidebar
**Gestionar parámetros globales del negocio, prefijos, reglas operativas, apariencia y seguridad básica del sistema**

### Ícono conceptual
Engranaje, ajustes, parámetros globales o control institucional.

### Título visible en pantalla
**Configuración**

### Subtítulo visible en pantalla
**Parámetros globales del negocio, reglas operativas, prefijos, apariencia y seguridad básica**

### Tipo de módulo
Módulo institucional de parámetros generales del sistema.

### Objetivo del módulo
Permitir que AppDemo concentre en un solo lugar los ajustes globales que afectan varios módulos del sistema, incluyendo identidad del negocio, reglas operativas, opciones comerciales, stock, prefijos, apariencia y seguridad básica.

---

## 2. Rol del módulo dentro de la arquitectura GUI

Configuración no debe sentirse como un basurero de opciones ni como una consola técnica abstracta. Debe verse como el lugar donde viven las reglas globales del negocio y de la aplicación.

### Regla arquitectónica principal
Cuando el usuario entre al módulo Configuración, la región central principal del sistema debe reemplazarse por una vista completa llamada conceptualmente:
**ConfiguracionView**

### Filosofía de diseño
Este módulo debe transmitir:
- control global del sistema
- claridad institucional
- parámetros comprensibles
- cambios con impacto real sobre el negocio
- orden visual sin saturación

### Qué no debe hacer
- no debe reemplazar módulos operativos
- no debe convertirse en panel técnico de desarrollo
- no debe mezclar ajustes triviales con datos diarios del negocio

---

## 3. Estructura general del módulo

## Contenedor raíz recomendado
**BorderPane**

### Distribución general
- `top`: encabezado del módulo + acciones principales
- `center`: cuerpo principal del módulo
- `left`: no usar región externa fija del `BorderPane`; las categorías vivirán dentro del cuerpo en `SplitPane`
- `right`: no usar región externa fija del `BorderPane`; el formulario contextual vivirá dentro del cuerpo en `SplitPane`
- `bottom`: no usar barra adicional en esta primera versión

### Decisión oficial
El módulo debe usar un **BorderPane** como raíz y organizar su cuerpo principal con un **SplitPane** horizontal.

---

## 4. Encabezado del módulo

## Contenedor recomendado
**VBox** en la región `top` del `BorderPane` raíz.

### Estructura interna del encabezado
1. franja superior con título y acciones globales
2. franja inferior opcional con un resumen corto del bloque seleccionado

---

## 5. Franja superior del encabezado

## Contenedor recomendado
**HBox**

### Zona izquierda
Un **VBox** con:
- `Label` principal: **Configuración**
- `Label` secundaria: **Parámetros globales del negocio, reglas operativas, prefijos, apariencia y seguridad básica**

### Zona derecha
Un **HBox** con:
- `Button` secundario: **Actualizar configuración**
- `Button` secundario: **Restablecer bloque**
- `Button` principal: **Guardar cambios**

## Controles exactos

### Label principal
- Control: `Label`
- Texto exacto: **Configuración**

### Label secundaria
- Control: `Label`
- Texto exacto: **Parámetros globales del negocio, reglas operativas, prefijos, apariencia y seguridad básica**

### Botón secundario 1
- Control: `Button`
- Texto exacto: **Actualizar configuración**
- Tooltip: **Recargar los valores visibles del módulo Configuración**

### Botón secundario 2
- Control: `Button`
- Texto exacto: **Restablecer bloque**
- Tooltip: **Restaurar los valores sugeridos del bloque actualmente seleccionado**

### Botón principal
- Control: `Button`
- Texto exacto: **Guardar cambios**
- Tooltip: **Guardar los cambios actuales del bloque de configuración visible**

---

## 6. Cuerpo principal del módulo

## Contenedor recomendado
**SplitPane** horizontal en la región `center` del `BorderPane` raíz.

### Distribución principal
- panel izquierdo: catálogo de categorías de configuración
- panel derecho: formulario contextual del bloque seleccionado

### Proporción sugerida
- panel izquierdo: 30%
- panel derecho: 70%

---

## 7. Panel izquierdo del cuerpo principal

## Contenedor recomendado
**BorderPane**

### Estructura interna
- `top`: resumen del panel de categorías
- `center`: `TableView` o `ListView` de categorías
- `bottom`: pie con descripción corta o acción rápida

### Decisión recomendada
Para mantener consistencia con el resto del sistema, puede usarse una **`TableView`** simple de categorías. Si se busca una navegación más limpia, también es válido usar una **`ListView`**. Para este lienzo, se adopta una **`TableView<CategoriaConfiguracionRowModel>`**.

---

## 8. Franja superior del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos recomendados
- `Label`: **Categorías de configuración**
- `Label`: **7 bloques disponibles**

### Tooltips sugeridos
- Categorías de configuración: **Listado principal de bloques globales del sistema**
- 7 bloques disponibles: **Cantidad visible de bloques configurables del sistema**

---

## 9. TableView principal de categorías

## Función
Ser la pieza de navegación del módulo y permitir cambiar rápidamente entre bloques de configuración global.

## Contenedor
`TableView<CategoriaConfiguracionRowModel>`

### Columnas oficiales
- Categoría
- Estado
- Impacto

### Seeds oficiales
1. Perfil del negocio | Activo | Identidad institucional
2. Operación | Activo | Reglas del taller
3. Caja y ventas | Activo | Reglas comerciales
4. Inventario | Activo | Umbrales y alertas
5. Prefijos | Activo | Numeración del sistema
6. Apariencia | Activo | Experiencia visual
7. Seguridad | Activo | Acceso y mantenimiento

### Tooltip general de la tabla
**Seleccione una categoría para abrir su formulario contextual en el panel derecho**

### Regla visual
Esta tabla debe ser sobria y clara. No debe parecer un menú decorativo, sino una navegación funcional del módulo.

---

## 10. Pie del panel izquierdo

## Contenedor recomendado
**VBox**

### Elementos sugeridos
- `Label`: **Bloque seleccionado: Perfil del negocio**
- `Button`: **Abrir categoría**

### Tooltips
- Bloque seleccionado: Perfil del negocio: **Categoría actualmente abierta en el formulario derecho**
- Abrir categoría: **Cargar el formulario del bloque seleccionado**

---

## 11. Panel derecho del cuerpo principal

## Contenedor recomendado
**ScrollPane** con un **VBox** interno llamado conceptualmente `configuracionDetailPanel`.

## Función
Mostrar el formulario contextual del bloque seleccionado con suficiente detalle para editar parámetros reales del sistema.

### Estructura interna general
1. Encabezado del bloque
2. Parámetros principales
3. Comportamiento por defecto
4. Valores visibles en el sistema
5. Seguridad o validación del bloque
6. Acciones finales del bloque

---

## 12. Encabezado del bloque seleccionado

## Contenedor recomendado
**VBox**

### Campos visibles
- Categoría seleccionada
- Descripción breve
- Módulos impactados

### Seeds sugeridos
- Categoría seleccionada: **Perfil del negocio**
- Descripción breve: **Datos institucionales visibles de AppDemo**
- Módulos impactados: **Inicio, Reportes, Caja, Entrega**

### Regla visual
Este encabezado debe cambiar dinámicamente según la categoría, pero mantener la misma estructura.

---

## 13. Bloque 1: Perfil del negocio

## Objetivo del bloque
Guardar la identidad institucional básica de AppDemo.

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Nombre comercial
- Teléfono principal
- Dirección visible
- Horario de atención
- Texto institucional corto

### Controles sugeridos
- `TextField` para nombre comercial
- `TextField` para teléfono principal
- `TextArea` corta para dirección visible
- `TextField` para horario de atención
- `TextArea` para texto institucional corto

### Seeds sugeridos
- Nombre comercial: **AppDemo**
- Teléfono principal: **0990000000**
- Dirección visible: **Centro de Guayaquil, local técnico-comercial**
- Horario de atención: **09:00 a 18:00**
- Texto institucional corto: **Servicio técnico y venta de accesorios móviles**

---

## 14. Bloque 2: Parámetros operativos generales

## Objetivo del bloque
Definir reglas base que afectan el trabajo técnico diario.

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Tiempo diagnóstico por defecto
- Tiempo reparación por defecto
- Días de seguimiento sugerido
- Resaltar casos retrasados
- Bloquear entrega por saldo

### Controles sugeridos
- `ComboBox<String>` o `TextField` para tiempo diagnóstico por defecto
- `ComboBox<String>` o `TextField` para tiempo reparación por defecto
- `TextField` para días de seguimiento sugerido
- `CheckBox` para resaltar casos retrasados
- `CheckBox` para bloquear entrega por saldo

### Seeds sugeridos
- Tiempo diagnóstico por defecto: **1 día**
- Tiempo reparación por defecto: **2 días**
- Días de seguimiento sugerido: **3**
- Resaltar casos retrasados: **Sí**
- Bloquear entrega por saldo: **Sí**

---

## 15. Bloque 3: Parámetros comerciales y de caja

## Objetivo del bloque
Definir reglas globales simples para ventas y cobros.

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Formas de pago habilitadas
- Anticipo sugerido
- Permitir ventas ligadas a caso
- Permitir descuentos simples
- Mostrar saldo pendiente en entrega

### Controles sugeridos
- `CheckBox` por forma de pago: efectivo, transferencia, tarjeta, mixto
- `TextField` para anticipo sugerido
- `CheckBox` para permitir ventas ligadas a caso
- `CheckBox` para permitir descuentos simples
- `CheckBox` para mostrar saldo pendiente en entrega

### Seeds sugeridos
- Efectivo: **Sí**
- Transferencia: **Sí**
- Tarjeta: **Sí**
- Mixto: **Sí**
- Anticipo sugerido: **$10.00**
- Permitir ventas ligadas a caso: **Sí**
- Permitir descuentos simples: **Sí**
- Mostrar saldo pendiente en entrega: **Sí**

---

## 16. Bloque 4: Inventario y stock

## Objetivo del bloque
Definir reglas globales para el control básico de existencias.

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Stock mínimo por defecto
- Activar alertas de bajo stock
- Marcar pendiente de reposición automáticamente
- Mostrar ítems críticos en reportes

### Controles sugeridos
- `TextField` para stock mínimo por defecto
- `CheckBox` para activar alertas de bajo stock
- `CheckBox` para marcar pendiente de reposición automáticamente
- `CheckBox` para mostrar ítems críticos en reportes

### Seeds sugeridos
- Stock mínimo por defecto: **3**
- Activar alertas de bajo stock: **Sí**
- Marcar pendiente de reposición automáticamente: **Sí**
- Mostrar ítems críticos en reportes: **Sí**

---

## 17. Bloque 5: Numeración y prefijos

## Objetivo del bloque
Definir la identidad documental del sistema.

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Prefijo diagnóstico
- Prefijo reparación
- Prefijo entrega
- Prefijo compra
- Prefijo venta
- Prefijo externo

### Controles sugeridos
- `TextField` para cada prefijo

### Seeds sugeridos
- Prefijo diagnóstico: **DG**
- Prefijo reparación: **RP**
- Prefijo entrega: **ET**
- Prefijo compra: **OC**
- Prefijo venta: **VT**
- Prefijo externo: **EXT**

### Regla visual
Este bloque debe ser extremadamente claro y ordenado, porque da identidad visible a todo el sistema.

---

## 18. Bloque 6: Apariencia y experiencia básica

## Objetivo del bloque
Ajustar el comportamiento visual general sin sobrepersonalizar el sistema.

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Color institucional principal
- Mostrar íconos en sidebar
- Densidad visual
- Modo oscuro opcional

### Controles sugeridos
- `ComboBox<String>` para color institucional principal
- `CheckBox` para mostrar íconos en sidebar
- `ComboBox<String>` para densidad visual
- `CheckBox` para modo oscuro opcional

### Seeds sugeridos
- Color institucional principal: **Azul oscuro**
- Mostrar íconos en sidebar: **Sí**
- Densidad visual: **Normal**
- Modo oscuro opcional: **No**

### Regla conceptual
Este bloque no debe crecer demasiado. Su función es apoyar la experiencia, no dominar el módulo.

---

## 19. Bloque 7: Seguridad, respaldo y mantenimiento básico

## Objetivo del bloque
Definir reglas institucionales mínimas de control y mantenimiento.

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Confirmación en acciones críticas
- Cierre automático de sesión opcional
- Bloquear módulos sensibles
- Etiqueta de respaldo local
- Mensaje de mantenimiento interno

### Controles sugeridos
- `CheckBox` para confirmación en acciones críticas
- `CheckBox` para cierre automático de sesión opcional
- `CheckBox` para bloquear módulos sensibles
- `TextField` para etiqueta de respaldo local
- `TextArea` para mensaje de mantenimiento interno

### Seeds sugeridos
- Confirmación en acciones críticas: **Sí**
- Cierre automático de sesión opcional: **No**
- Bloquear módulos sensibles: **Sí**
- Etiqueta de respaldo local: **Respaldo local AppDemo**
- Mensaje de mantenimiento interno: **Realizar revisión semanal de respaldo y usuarios**

---

## 20. Panel de impacto resumido del bloque

## Contenedor recomendado
**VBox**

### Campos visibles
- Valor actual resumido
- Impacto principal
- Recomendación sugerida

### Seeds sugeridos
- Valor actual resumido: **Bloqueo de entrega por saldo activo**
- Impacto principal: **Entrega y Caja**
- Recomendación sugerida: **Mantener activo para evitar salidas sin cobro**

### Regla visual
Este panel debe ayudar a entender qué cambia al tocar la configuración seleccionada.

---

## 21. Acciones finales del bloque

## Contenedor recomendado
**HBox**

### Botones oficiales
- `Button`: **Abrir categoría**
- `Button`: **Restaurar valor sugerido**
- `Button`: **Guardar cambios**
- `Button`: **Cancelar edición**

### Tooltips
- Abrir categoría: **Abrir o reenfocar la categoría seleccionada en el panel izquierdo**
- Restaurar valor sugerido: **Recuperar los valores recomendados del bloque actual**
- Guardar cambios: **Guardar la configuración actual del bloque visible**
- Cancelar edición: **Descartar la edición actual del bloque**

---

## 22. Submódulos conceptuales oficiales dentro del módulo Configuración

Aunque visualmente viva como un solo módulo, sus áreas conceptuales oficiales son estas:
- Perfil del negocio
- Parámetros operativos generales
- Parámetros comerciales y de caja
- Inventario y stock
- Numeración y prefijos
- Apariencia y experiencia básica
- Seguridad, respaldo y mantenimiento básico

---

## 23. Controles JavaFX oficiales recomendados

Lista oficial mínima recomendada:
- `BorderPane`
- `VBox`
- `HBox`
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
No usar navegación compleja ni estructuras raras. El módulo debe sentirse claro, institucional y muy directo.

---

## 24. Textos oficiales del módulo Configuración

### Labels y títulos
- Configuración
- Parámetros globales del negocio, reglas operativas, prefijos, apariencia y seguridad básica
- Categorías de configuración
- Categoría seleccionada
- Descripción breve
- Módulos impactados
- Nombre comercial
- Teléfono principal
- Dirección visible
- Horario de atención
- Texto institucional corto
- Tiempo diagnóstico por defecto
- Tiempo reparación por defecto
- Días de seguimiento sugerido
- Resaltar casos retrasados
- Bloquear entrega por saldo
- Anticipo sugerido
- Permitir ventas ligadas a caso
- Permitir descuentos simples
- Stock mínimo por defecto
- Activar alertas de bajo stock
- Prefijo diagnóstico
- Prefijo reparación
- Prefijo entrega
- Prefijo compra
- Prefijo venta
- Prefijo externo
- Color institucional principal
- Mostrar íconos en sidebar
- Densidad visual
- Modo oscuro opcional
- Confirmación en acciones críticas
- Cierre automático de sesión opcional
- Bloquear módulos sensibles
- Etiqueta de respaldo local
- Mensaje de mantenimiento interno
- Valor actual resumido
- Impacto principal
- Recomendación sugerida

### Botones
- Actualizar configuración
- Restablecer bloque
- Guardar cambios
- Abrir categoría
- Restaurar valor sugerido
- Cancelar edición

---

## 25. Reglas visuales específicas del módulo Configuración

- el panel izquierdo de categorías debe ser claro y estable
- el panel derecho debe cambiar por categoría sin romper la estructura general
- cada bloque debe sentirse institucional y útil, no decorativo
- la diferencia entre parámetros operativos, comerciales, stock y seguridad debe ser evidente
- los prefijos y reglas críticas deben ser muy visibles
- la prioridad visual debe estar en el control global del sistema y no en personalización superficial
- no abusar de paneles redondeados ni tarjetas infantiles
- el módulo debe sentirse sobrio, final y de cierre institucional del sistema

---

## 26. Relación del módulo Configuración con otros módulos

Configuración debe conectarse conceptualmente con:
- Inicio
- Recepción técnica
- Diagnóstico
- Reparaciones
- Entrega
- Caja
- Venta rápida
- Inventario
- Repuestos
- Compras
- Reportes
- Usuarios y roles

Su trabajo es definir las reglas globales que dan coherencia institucional a todo el sistema.

---

## 27. Decisión escrita en piedra

El módulo Configuración de AppDemo debe construirse como una vista institucional con `BorderPane` raíz, encabezado superior en `VBox` y un `SplitPane` central con categorías a la izquierda y formulario contextual en `ScrollPane` a la derecha, manteniendo una estructura fija y bloques internos en `GridPane` para cada categoría.

---

## 28. Cierre

Este módulo debe transmitir que AppDemo no depende de cambiar cosas a mano por todos lados. El sistema concentra aquí sus reglas globales, su identidad institucional y sus parámetros operativos en una sola zona clara, ordenada y autocontenida.