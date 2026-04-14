# Lienzo del módulo Recepción técnica para AppDemo en JavaFX

## 1. Identidad del módulo

### Nombre oficial del módulo en el menú
**Recepción técnica**

### Texto visible del botón del sidebar
**Recepción técnica**

### Tooltip del botón del sidebar
**Registrar el ingreso formal de equipos, su estado inicial y la apertura del caso técnico**

### Ícono conceptual
Equipo recibido, ticket técnico o admisión de dispositivo.

### Título visible en pantalla
**Recepción técnica**

### Subtítulo visible en pantalla
**Ingreso formal del equipo, estado inicial, accesorios recibidos y apertura del caso técnico**

### Tipo de módulo
Módulo técnico-operativo de admisión de equipos.

### Objetivo del módulo
Permitir que AppDemo convierta la recepción verbal o informal de un dispositivo en un caso técnico claro, trazable y ordenado, registrando cliente, equipo, estado físico inicial, accesorios entregados, problema reportado y siguiente paso.

---

## 2. Rol del módulo dentro de la arquitectura GUI

Recepción técnica no debe sentirse como una libreta improvisada ni como un simple formulario suelto. Debe verse como el punto oficial donde nace el caso técnico.

### Regla arquitectónica principal
Cuando el usuario entre al módulo Recepción técnica, la región central principal del sistema debe reemplazarse por una vista completa llamada conceptualmente:
**RecepcionTecnicaView**

### Filosofía de diseño
Este módulo debe transmitir:
- orden
- responsabilidad operativa
- control del estado inicial del equipo
- profesionalización del servicio técnico

### Qué no debe hacer
- no debe parecer un módulo de diagnóstico profundo
- no debe convertirse en historial técnico completo
- no debe mezclar demasiada lógica de reparación posterior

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
- `Label` principal: **Recepción técnica**
- `Label` secundaria: **Ingreso formal del equipo, estado inicial, accesorios recibidos y apertura del caso técnico**

### Zona derecha
Un **HBox** con:
- `Button` secundario: **Actualizar ingresos**
- `Button` secundario: **Exportar recepciones**
- `Button` principal: **Nuevo ingreso técnico**

## Controles exactos

### Label principal
- Control: `Label`
- Texto exacto: **Recepción técnica**

### Label secundaria
- Control: `Label`
- Texto exacto: **Ingreso formal del equipo, estado inicial, accesorios recibidos y apertura del caso técnico**

### Botón secundario 1
- Control: `Button`
- Texto exacto: **Actualizar ingresos**
- Tooltip: **Recargar los casos técnicos visibles en la bandeja de recepción**

### Botón secundario 2
- Control: `Button`
- Texto exacto: **Exportar recepciones**
- Tooltip: **Exportar la vista visible de ingresos técnicos**

### Botón principal
- Control: `Button`
- Texto exacto: **Nuevo ingreso técnico**
- Tooltip: **Registrar un nuevo equipo recibido y abrir un caso técnico**

---

## 6. Franja inferior del encabezado: filtros principales

## Contenedor recomendado
**FlowPane**

## Función
Permitir localizar y consultar ingresos técnicos sin convertir la cabecera en una zona pesada.

## Controles recomendados

### Búsqueda principal
- Control: `TextField`
- Label asociado: **Buscar**
- Placeholder exacto: **Caso, cliente, equipo, IMEI o serial**
- Tooltip: **Buscar ingresos por referencia, cliente, equipo o identificación**

### Filtro de estado
- Control: `ComboBox<String>`
- Label asociado: **Estado**
- Valores seed:
  - **Todos**
  - **Ingresado**
  - **Pendiente de revisión**
  - **En diagnóstico**
  - **Pendiente de aprobación**
  - **Cancelado**
- Tooltip: **Filtrar los ingresos según el estado actual del caso técnico**

### Filtro de prioridad
- Control: `ComboBox<String>`
- Label asociado: **Prioridad**
- Valores seed:
  - **Todas**
  - **Alta**
  - **Media**
  - **Baja**
- Tooltip: **Filtrar casos según prioridad operativa**

### Filtro de recepcionista o técnico
- Control: `ComboBox<String>`
- Label asociado: **Recibido por**
- Valores seed:
  - **Todos**
  - **Técnico Rivera**
  - **Laura Gómez**
  - **Carlos Mendoza**
  - **Ana Vera**
- Tooltip: **Filtrar según quién recibió o abrió el caso**

### Filtro de sucursal
- Control: `ComboBox<String>`
- Label asociado: **Sucursal**
- Valores seed:
  - **Todas**
  - **Matriz Centro**
  - **Norte Mall**
  - **Sur Express**
- Tooltip: **Filtrar ingresos por sucursal de recepción**

### Filtro de fecha
- Control: `DatePicker`
- Label asociado: **Fecha**
- Tooltip: **Consultar ingresos técnicos en una fecha concreta**

### Opción rápida
- Control: `CheckBox`
- Texto exacto: **Solo pendientes de revisión**
- Tooltip: **Mostrar únicamente ingresos que requieren revisión o avance inmediato**

### Botón limpiar
- Control: `Button`
- Texto exacto: **Limpiar filtros**
- Tooltip: **Restablecer la búsqueda y todos los filtros de recepción**

---

## 7. Cuerpo principal del módulo

## Contenedor recomendado
**SplitPane** horizontal en la región `center` del `BorderPane` raíz.

### Distribución principal
- panel izquierdo: bandeja de ingresos y tabla principal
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
- `center`: `TableView` principal de ingresos técnicos
- `bottom`: pie de paginación y resumen de cantidad

---

## 9. Franja superior del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos recomendados
- `Label`: **Bandeja de ingresos**
- `Label`: **12 ingresos visibles**
- `Region` expansora para empujar acciones a la derecha
- `Button`: **Abrir formulario**

### Tooltips sugeridos
- Bandeja de ingresos: **Listado principal de equipos recibidos y casos abiertos**
- 12 ingresos visibles: **Cantidad visible de ingresos técnicos según los filtros actuales**
- Abrir formulario: **Abrir la vista de registro para un nuevo ingreso técnico**

---

## 10. TableView principal de ingresos técnicos

## Función
Ser la pieza dominante del módulo y permitir una lectura rápida de los casos abiertos.

## Contenedor
`TableView<RecepcionTecnicaRowModel>`

### Columnas oficiales
- Caso
- Cliente
- Equipo
- IMEI / Serial
- Estado
- Prioridad
- Fecha ingreso
- Recibido por

### Seeds oficiales
1. CT-001 | Sofía Ramírez | iPhone 11 | 3567******120 | Ingresado | Media | 16/04/2026 | Técnico Rivera
2. CT-002 | Carlos Mendoza | Samsung A54 | R58W****442 | Pendiente de revisión | Alta | 16/04/2026 | Laura Gómez
3. CT-003 | Diana Vélez | Redmi Note 12 | 8645******903 | En diagnóstico | Media | 15/04/2026 | Técnico Rivera
4. CT-004 | Ana Vera | iPad 9 | SN-IP9-0012 | Pendiente de aprobación | Alta | 15/04/2026 | Carlos Mendoza
5. CT-005 | María León | iPhone XR | 3538******774 | Cancelado | Baja | 14/04/2026 | Ana Vera

### Tooltip general de la tabla
**Seleccione un caso para consultar el resumen lateral, checklist, observaciones y siguiente paso**

### Regla visual
Esta tabla debe ser la pieza dominante del módulo, más importante que cualquier panel decorativo.

---

## 11. Pie del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos sugeridos
- `Label`: **Mostrando 5 de 12 ingresos**
- `Label`: **Página 1 de 3**
- `Button`: **Anterior**
- `Button`: **Siguiente**

### Tooltips
- Mostrando 5 de 12 ingresos: **Resumen de resultados visibles según la consulta actual**
- Página 1 de 3: **Página actual dentro de la bandeja de ingresos técnicos**
- Anterior: **Ir a la página anterior de resultados**
- Siguiente: **Ir a la página siguiente de resultados**

### Regla técnica
La paginación debe ser obligatoria si la bandeja tiene suficiente volumen de seeds.

---

## 12. Panel derecho del cuerpo principal

## Contenedor recomendado
**ScrollPane** con un **VBox** interno llamado conceptualmente `recepcionSummaryPanel`.

## Función
Mantener visible el contexto del caso seleccionado sin obligar al usuario a abrir formularios grandes.

### Subbloques internos
1. Resumen del caso
2. Estado inicial del equipo
3. Accesorios recibidos
4. Próximo paso
5. Acciones rápidas

---

## 13. Subbloque: Resumen del caso

## Contenedor recomendado
**VBox**

### Campos visibles
- Caso
- Cliente
- Equipo
- Estado
- Prioridad
- Recibido por

### Seeds sugeridos
- Caso: **CT-002**
- Cliente: **Carlos Mendoza**
- Equipo: **Samsung A54**
- Estado: **Pendiente de revisión**
- Prioridad: **Alta**
- Recibido por: **Laura Gómez**

---

## 14. Subbloque: Estado inicial del equipo

## Contenedor recomendado
**GridPane**

### Campos visibles
- Enciende
- Carga
- Pantalla rota
- Golpes visibles
- Humedad visible
- Bloqueado

### Seeds sugeridos
- Enciende: **Sí**
- Carga: **Intermitente**
- Pantalla rota: **No**
- Golpes visibles: **Sí**
- Humedad visible: **No**
- Bloqueado: **Sí**

### Regla visual
Este bloque debe leerse como checklist técnico resumido, no como simple párrafo de texto.

---

## 15. Subbloque: Accesorios recibidos

## Contenedor recomendado
**VBox**

### Campos visibles
- Equipo solo
- Cargador
- Funda
- Chip
- Otros

### Seed sugerido
**Accesorios recibidos: equipo + funda + cargador**

---

## 16. Subbloque: Próximo paso

## Contenedor recomendado
**VBox**

### Campos visibles
- Siguiente etapa
- Técnico sugerido
- Fecha promesa
- Observación operativa

### Seeds sugeridos
- Siguiente etapa: **Pasar a diagnóstico**
- Técnico sugerido: **Técnico Rivera**
- Fecha promesa: **18/04/2026**
- Observación operativa: **Cliente reporta fallas intermitentes al cargar**

---

## 17. Subbloque: Acciones rápidas

## Contenedor recomendado
**VBox** o `HBox` apilado según el espacio.

### Botones oficiales
- `Button`: **Abrir ficha**
- `Button`: **Editar ingreso**
- `Button`: **Registrar checklist**
- `Button`: **Pasar a diagnóstico**
- `Button`: **Cancelar caso**

### Tooltips
- Abrir ficha: **Abrir el detalle completo del caso técnico seleccionado**
- Editar ingreso: **Modificar los datos iniciales del ingreso técnico**
- Registrar checklist: **Registrar o actualizar el estado inicial del equipo**
- Pasar a diagnóstico: **Mover el caso a la etapa de diagnóstico técnico**
- Cancelar caso: **Cancelar el caso técnico seleccionado**

---

## 18. Vista o subvista de formulario de ingreso

Aunque la bandeja sea la vista por defecto, el módulo debe contemplar un formulario principal de ingreso.

## Contenedor recomendado del formulario
**ScrollPane** con un **VBox** interno y bloques organizados en `GridPane`.

### Estructura interna del formulario
1. Datos del cliente
2. Identificación del equipo
3. Checklist de recepción
4. Problema reportado y observaciones
5. Gestión inicial
6. Consentimiento y condiciones

---

## 19. Bloque 1 del formulario: Datos del cliente

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Cliente
- Teléfono
- WhatsApp
- Observación de contacto

### Controles sugeridos
- `ComboBox<String>` o `TextField` con selección de cliente
- `TextField` para teléfono
- `TextField` para WhatsApp
- `TextArea` corta para observación de contacto

---

## 20. Bloque 2 del formulario: Identificación del equipo

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Tipo de equipo
- Marca
- Modelo
- Color
- IMEI
- Serial
- Patrón / PIN informado

### Controles sugeridos
- `ComboBox<String>` para tipo de equipo
- `TextField` para marca
- `TextField` para modelo
- `TextField` para color
- `TextField` para IMEI
- `TextField` para serial
- `TextField` para PIN o patrón informado

### Regla conceptual
Aquí se formaliza la identidad física del dispositivo.

---

## 21. Bloque 3 del formulario: Checklist de recepción

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Enciende
- Carga
- Pantalla rota
- Golpes visibles
- Humedad visible
- Bloqueado
- Accesorios recibidos

### Controles sugeridos
- `CheckBox` para condiciones booleanas
- `TextField` o `TextArea` corta para accesorios recibidos

### Regla importante
El checklist debe ser legible y muy concreto. No debe perderse entre texto libre.

---

## 22. Bloque 4 del formulario: Problema reportado y observaciones

## Contenedor recomendado
**VBox** con apoyo de `GridPane` si hace falta.

### Campos recomendados
- Falla reportada por el cliente
- Antecedente breve
- Observación inicial del recepcionista

### Controles sugeridos
- `TextArea` para falla reportada
- `TextArea` para antecedente breve
- `TextArea` para observación inicial

### Regla conceptual
Aquí se registra la versión del cliente antes del diagnóstico técnico real.

---

## 23. Bloque 5 del formulario: Gestión inicial

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Estado inicial del caso
- Prioridad
- Técnico sugerido
- Fecha promesa
- Siguiente paso

### Controles sugeridos
- `ComboBox<String>` para estado inicial
- `ComboBox<String>` para prioridad
- `ComboBox<String>` para técnico sugerido
- `DatePicker` para fecha promesa
- `ComboBox<String>` para siguiente paso

### Valores seed sugeridos para siguiente paso
- **Pasar a diagnóstico**
- **Esperar aprobación**
- **Solicitar revisión externa**
- **Cancelar recepción**

---

## 24. Bloque 6 del formulario: Consentimiento y condiciones

## Contenedor recomendado
**VBox**

### Campos recomendados
- Acepta revisión técnica
- Autoriza apertura si aplica
- Reconoce estado físico de ingreso
- Observación administrativa

### Controles sugeridos
- `CheckBox` para aceptaciones
- `TextArea` para observación administrativa

### Regla visual
Este bloque debe sentirse serio y administrativo, no jurídico pesado.

---

## 25. Botones finales del formulario

## Contenedor recomendado
**HBox**

### Botones oficiales
- `Button`: **Guardar ingreso**
- `Button`: **Guardar y pasar a diagnóstico**
- `Button`: **Cancelar**

### Tooltips
- Guardar ingreso: **Registrar el caso técnico con la información actual**
- Guardar y pasar a diagnóstico: **Registrar el ingreso y moverlo inmediatamente a diagnóstico**
- Cancelar: **Cerrar el formulario sin guardar cambios**

---

## 26. Submódulos conceptuales oficiales dentro del módulo Recepción técnica

Aunque visualmente viva como un solo módulo, sus áreas conceptuales oficiales son estas:
- Bandeja de ingresos
- Registro rápido de ingreso
- Checklist de recepción
- Identificación del equipo
- Observación inicial y relato del cliente
- Consentimiento y condiciones de recepción
- Promesa inicial y enrutamiento

---

## 27. Controles JavaFX oficiales recomendados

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
No usar `TabPane` ni estructuras más complejas en esta primera versión. La lectura debe ser lineal y administrativa.

---

## 28. Textos oficiales del módulo Recepción técnica

### Labels y títulos
- Recepción técnica
- Ingreso formal del equipo, estado inicial, accesorios recibidos y apertura del caso técnico
- Buscar
- Estado
- Prioridad
- Recibido por
- Sucursal
- Fecha
- Solo pendientes de revisión
- Bandeja de ingresos
- Caso
- Cliente
- Equipo
- IMEI / Serial
- Fecha ingreso
- Accesorios recibidos
- Siguiente etapa
- Fecha promesa
- Falla reportada por el cliente
- Observación inicial
- Consentimiento y condiciones

### Botones
- Actualizar ingresos
- Exportar recepciones
- Nuevo ingreso técnico
- Limpiar filtros
- Abrir formulario
- Abrir ficha
- Editar ingreso
- Registrar checklist
- Pasar a diagnóstico
- Cancelar caso
- Guardar ingreso
- Guardar y pasar a diagnóstico
- Cancelar

---

## 29. Reglas visuales específicas del módulo Recepción técnica

- la bandeja de ingresos debe ser la pieza dominante del módulo
- el panel derecho debe mantener contexto técnico del caso seleccionado
- el formulario debe dividirse en bloques muy claros
- la identificación del equipo debe sentirse formal y específica
- el checklist debe leerse rápido
- los consentimientos no deben verse jurídicos ni pesados
- la prioridad visual debe estar en el control del ingreso, no en decoración
- no abusar de paneles redondeados ni de tarjetas infantiles
- el módulo debe sentirse técnico, administrativo y confiable

---

## 30. Relación del módulo Recepción técnica con otros módulos

Recepción técnica debe conectarse conceptualmente con:
- Clientes
- Diagnóstico
- Reparaciones
- Repuestos
- Entrega
- Notificaciones
- Caja, si existe anticipo al ingreso

Su trabajo es abrir formalmente la historia del caso técnico.

---

## 31. Decisión escrita en piedra

El módulo Recepción técnica de AppDemo debe construirse como una vista técnico-administrativa con `BorderPane` raíz, encabezado superior en `VBox`, filtros en `FlowPane`, un `SplitPane` central con `TableView` de ingresos a la izquierda y resumen contextual en `ScrollPane/VBox` a la derecha, además de un formulario interno de registro organizado mediante `ScrollPane` y bloques en `GridPane`.

---

## 32. Cierre

Este módulo debe transmitir que AppDemo no recibe equipos de forma improvisada. Desde el primer contacto, el equipo entra con ficha, identificación, estado inicial, accesorios registrados, observaciones y un caso técnico claro que luego puede pasar a diagnóstico, reparación y entrega con trazabilidad real.

