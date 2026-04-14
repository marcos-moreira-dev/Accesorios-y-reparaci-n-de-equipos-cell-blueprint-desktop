# Lienzo del módulo Diagnóstico para AppDemo en JavaFX

## 1. Identidad del módulo

### Nombre oficial del módulo en el menú
**Diagnóstico**

### Texto visible del botón del sidebar
**Diagnóstico**

### Tooltip del botón del sidebar
**Confirmar hallazgos técnicos, estimar reparación y decidir el siguiente paso del caso**

### Ícono conceptual
Lupa técnica, inspección, revisión o evaluación del equipo.

### Título visible en pantalla
**Diagnóstico**

### Subtítulo visible en pantalla
**Hallazgos técnicos, pruebas, estimado, aprobación y decisión operativa del caso**

### Tipo de módulo
Módulo técnico-operativo de evaluación y decisión.

### Objetivo del módulo
Permitir que AppDemo convierta un equipo recibido en un caso técnicamente evaluado, dejando por escrito qué se encontró, qué pruebas se realizaron, qué repuesto o trabajo se sugiere, cuánto podría costar y cuál es el siguiente paso operativo.

---

## 2. Rol del módulo dentro de la arquitectura GUI

Diagnóstico no debe sentirse como una repetición de Recepción técnica ni como una reparación adelantada. Debe verse como el punto donde el negocio deja de trabajar sobre síntomas reportados por el cliente y empieza a trabajar sobre hallazgos técnicos propios.

### Regla arquitectónica principal
Cuando el usuario entre al módulo Diagnóstico, la región central principal del sistema debe reemplazarse por una vista completa llamada conceptualmente:
**DiagnosticoView**

### Filosofía de diseño
Este módulo debe transmitir:
- criterio técnico
- trazabilidad
- evaluación estructurada
- claridad entre problema reportado y hallazgo real
- decisión operativa concreta

### Qué no debe hacer
- no debe reemplazar el módulo de Reparaciones
- no debe convertirse en un historial general del sistema
- no debe sentirse jurídico ni contable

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
- `Label` principal: **Diagnóstico**
- `Label` secundaria: **Hallazgos técnicos, pruebas, estimado, aprobación y decisión operativa del caso**

### Zona derecha
Un **HBox** con:
- `Button` secundario: **Actualizar diagnósticos**
- `Button` secundario: **Exportar diagnósticos**
- `Button` principal: **Abrir evaluación**

## Controles exactos

### Label principal
- Control: `Label`
- Texto exacto: **Diagnóstico**

### Label secundaria
- Control: `Label`
- Texto exacto: **Hallazgos técnicos, pruebas, estimado, aprobación y decisión operativa del caso**

### Botón secundario 1
- Control: `Button`
- Texto exacto: **Actualizar diagnósticos**
- Tooltip: **Recargar los casos visibles en la bandeja de diagnóstico**

### Botón secundario 2
- Control: `Button`
- Texto exacto: **Exportar diagnósticos**
- Tooltip: **Exportar la vista visible de diagnósticos**

### Botón principal
- Control: `Button`
- Texto exacto: **Abrir evaluación**
- Tooltip: **Abrir el formulario o ficha de diagnóstico del caso seleccionado**

---

## 6. Franja inferior del encabezado: filtros principales

## Contenedor recomendado
**FlowPane**

## Función
Permitir localizar diagnósticos activos, pendientes de aprobación o listos para pasar a reparación.

## Controles recomendados

### Búsqueda principal
- Control: `TextField`
- Label asociado: **Buscar**
- Placeholder exacto: **Caso, cliente, equipo, hallazgo o técnico**
- Tooltip: **Buscar diagnósticos por referencia, cliente, equipo o texto técnico relacionado**

### Filtro de estado del diagnóstico
- Control: `ComboBox<String>`
- Label asociado: **Estado**
- Valores seed:
  - **Todos**
  - **Pendiente**
  - **En revisión**
  - **Diagnóstico confirmado**
  - **Pendiente de aprobación**
  - **Aprobado para reparar**
  - **Esperando repuesto**
  - **Enviar a tercero**
  - **No reparable**
  - **Cancelado**
- Tooltip: **Filtrar los casos según el estado actual del diagnóstico**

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
- Tooltip: **Filtrar diagnósticos según el técnico asignado**

### Filtro de sucursal
- Control: `ComboBox<String>`
- Label asociado: **Sucursal**
- Valores seed:
  - **Todas**
  - **Matriz Centro**
  - **Norte Mall**
  - **Sur Express**
- Tooltip: **Filtrar diagnósticos por sucursal**

### Filtro de fecha
- Control: `DatePicker`
- Label asociado: **Fecha**
- Tooltip: **Consultar diagnósticos en una fecha concreta**

### Opción rápida
- Control: `CheckBox`
- Texto exacto: **Solo pendientes de aprobación**
- Tooltip: **Mostrar únicamente casos que requieren validación del cliente**

### Botón limpiar
- Control: `Button`
- Texto exacto: **Limpiar filtros**
- Tooltip: **Restablecer la búsqueda y todos los filtros del módulo**

---

## 7. Cuerpo principal del módulo

## Contenedor recomendado
**SplitPane** horizontal en la región `center` del `BorderPane` raíz.

### Distribución principal
- panel izquierdo: bandeja de diagnósticos y tabla principal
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
- `center`: `TableView` principal de diagnósticos
- `bottom`: pie de paginación y resumen de cantidad

---

## 9. Franja superior del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos recomendados
- `Label`: **Bandeja de diagnósticos**
- `Label`: **9 diagnósticos visibles**
- `Region` expansora para empujar acciones a la derecha
- `Button`: **Abrir ficha diagnóstica**

### Tooltips sugeridos
- Bandeja de diagnósticos: **Listado principal de casos que están siendo evaluados o ya fueron diagnosticados**
- 9 diagnósticos visibles: **Cantidad visible de diagnósticos según los filtros actuales**
- Abrir ficha diagnóstica: **Abrir el formulario detallado del caso seleccionado**

---

## 10. TableView principal de diagnósticos

## Función
Ser la pieza dominante del módulo y permitir una lectura rápida de la evaluación técnica activa.

## Contenedor
`TableView<DiagnosticoRowModel>`

### Columnas oficiales
- Caso
- Cliente
- Equipo
- Hallazgo principal
- Estado
- Prioridad
- Técnico
- Fecha promesa

### Seeds oficiales
1. DG-001 | Sofía Ramírez | iPhone 11 | Pantalla sin imagen | En revisión | Media | Técnico Rivera | 18/04/2026
2. DG-002 | Carlos Mendoza | Samsung A54 | Puerto con falso contacto | Pendiente de aprobación | Alta | Laura Gómez | 17/04/2026
3. DG-003 | Diana Vélez | Redmi Note 12 | Batería degradada | Diagnóstico confirmado | Media | Técnico Rivera | 19/04/2026
4. DG-004 | Ana Vera | iPad 9 | Daño por humedad | No reparable | Alta | Carlos Mendoza | 16/04/2026
5. DG-005 | María León | iPhone XR | Cámara trasera inoperativa | Esperando repuesto | Baja | Ana Vera | 20/04/2026

### Tooltip general de la tabla
**Seleccione un caso para consultar el resumen lateral, los hallazgos, el estimado y la decisión técnica**

### Regla visual
Esta tabla debe ser la pieza dominante del módulo, más importante que cualquier bloque secundario.

---

## 11. Pie del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos sugeridos
- `Label`: **Mostrando 5 de 9 diagnósticos**
- `Label`: **Página 1 de 2**
- `Button`: **Anterior**
- `Button`: **Siguiente**

### Tooltips
- Mostrando 5 de 9 diagnósticos: **Resumen de resultados visibles según la consulta actual**
- Página 1 de 2: **Página actual dentro de la bandeja de diagnósticos**
- Anterior: **Ir a la página anterior de resultados**
- Siguiente: **Ir a la página siguiente de resultados**

### Regla técnica
La paginación debe ser obligatoria si la bandeja tiene suficiente volumen de seeds.

---

## 12. Panel derecho del cuerpo principal

## Contenedor recomendado
**ScrollPane** con un **VBox** interno llamado conceptualmente `diagnosticoSummaryPanel`.

## Función
Mantener visible el contexto del caso seleccionado y dejar clara la decisión técnica actual.

### Subbloques internos
1. Resumen del caso
2. Hallazgo y complejidad
3. Estimado preliminar
4. Próxima decisión
5. Acciones rápidas

---

## 13. Subbloque: Resumen del caso

## Contenedor recomendado
**VBox**

### Campos visibles
- Caso
- Cliente
- Equipo
- Problema reportado
- Técnico asignado

### Seeds sugeridos
- Caso: **DG-002**
- Cliente: **Carlos Mendoza**
- Equipo: **Samsung A54**
- Problema reportado: **No carga correctamente**
- Técnico asignado: **Laura Gómez**

---

## 14. Subbloque: Hallazgo y complejidad

## Contenedor recomendado
**GridPane**

### Campos visibles
- Hallazgo principal
- Daño adicional
- Complejidad
- Riesgo

### Seeds sugeridos
- Hallazgo principal: **Puerto de carga con falso contacto**
- Daño adicional: **Desgaste visible en conector**
- Complejidad: **Media**
- Riesgo: **Moderado**

### Regla visual
Este bloque debe sentirse técnico y sobrio, no narrativo ni desordenado.

---

## 15. Subbloque: Estimado preliminar

## Contenedor recomendado
**VBox**

### Campos visibles
- Repuesto sugerido
- Mano de obra estimada
- Total estimado
- Tiempo estimado

### Seeds sugeridos
- Repuesto sugerido: **Puerto USB-C genérico**
- Mano de obra estimada: **$ 12.00**
- Total estimado: **$ 25.00**
- Tiempo estimado: **1 día**

---

## 16. Subbloque: Próxima decisión

## Contenedor recomendado
**VBox**

### Campos visibles
- Estado actual
- Aprobación requerida
- Siguiente paso
- Observación operativa

### Seeds sugeridos
- Estado actual: **Pendiente de aprobación**
- Aprobación requerida: **Sí**
- Siguiente paso: **Esperar confirmación del cliente**
- Observación operativa: **Caso apto para reparación si el cliente aprueba estimado**

---

## 17. Subbloque: Acciones rápidas

## Contenedor recomendado
**VBox** o `HBox` apilado según el espacio.

### Botones oficiales
- `Button`: **Abrir ficha**
- `Button`: **Guardar hallazgos**
- `Button`: **Crear estimado**
- `Button`: **Solicitar aprobación**
- `Button`: **Pasar a reparación**
- `Button`: **Marcar no reparable**

### Tooltips
- Abrir ficha: **Abrir la ficha completa del caso diagnóstico seleccionado**
- Guardar hallazgos: **Registrar o actualizar los hallazgos técnicos del caso**
- Crear estimado: **Registrar el costo y tiempo estimado de reparación**
- Solicitar aprobación: **Marcar el caso como pendiente de aprobación del cliente**
- Pasar a reparación: **Mover el caso a la etapa de reparación**
- Marcar no reparable: **Cerrar el caso como no reparable**

---

## 18. Vista o subvista de formulario de diagnóstico

Aunque la bandeja sea la vista por defecto, el módulo debe contemplar un formulario principal de evaluación diagnóstica.

## Contenedor recomendado del formulario
**ScrollPane** con un **VBox** interno y bloques organizados en `GridPane`.

### Estructura interna del formulario
1. Resumen del caso recibido
2. Hallazgos técnicos
3. Pruebas y checklist técnico
4. Estimado y aprobación
5. Repuestos requeridos
6. Decisión técnica y trazabilidad

---

## 19. Bloque 1 del formulario: Resumen del caso recibido

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Caso
- Cliente
- Equipo
- Problema reportado
- Estado inicial de recepción

### Controles sugeridos
- `Label` para referencia
- `Label` para cliente
- `Label` para equipo
- `TextArea` o `Label` ampliada para problema reportado
- `Label` para estado inicial

### Regla conceptual
Este bloque debe recordar al técnico de dónde viene el caso antes de diagnosticarlo.

---

## 20. Bloque 2 del formulario: Hallazgos técnicos

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Hallazgo principal
- Daño secundario
- Complejidad
- Riesgo
- Observación técnica

### Controles sugeridos
- `TextField` para hallazgo principal
- `TextField` para daño secundario
- `ComboBox<String>` para complejidad
- `ComboBox<String>` para riesgo
- `TextArea` para observación técnica

### Valores seed sugeridos de complejidad
- **Baja**
- **Media**
- **Alta**

### Valores seed sugeridos de riesgo
- **Bajo**
- **Moderado**
- **Alto**

---

## 21. Bloque 3 del formulario: Pruebas y checklist técnico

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
- Evidencia de humedad
- Observación de prueba

### Controles sugeridos
- `CheckBox` o `ComboBox<String>` para estados de prueba
- `TextArea` corta para observación de prueba

### Regla importante
Este bloque debe registrar verificación técnica objetiva, no narración ambigua.

---

## 22. Bloque 4 del formulario: Estimado y aprobación

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Mano de obra estimada
- Repuesto principal
- Costo estimado del repuesto
- Total estimado
- Tiempo estimado
- Aprobación requerida
- Estado de aprobación

### Controles sugeridos
- `TextField` para valores monetarios
- `ComboBox<String>` para repuesto sugerido
- `ComboBox<String>` para tiempo estimado
- `CheckBox` para aprobación requerida
- `ComboBox<String>` para estado de aprobación

### Valores seed sugeridos de aprobación
- **No requerida**
- **Pendiente**
- **Aprobada**
- **Rechazada**

---

## 23. Bloque 5 del formulario: Repuestos requeridos

## Contenedor recomendado
**VBox** con apoyo de `GridPane` si hace falta.

### Campos recomendados
- Repuesto requerido
- Disponibilidad interna
- Solicitar a compras
- Observación de compatibilidad

### Controles sugeridos
- `ComboBox<String>` para repuesto
- `CheckBox` para disponibilidad interna
- `CheckBox` para solicitar a compras
- `TextArea` corta para observación

### Regla conceptual
Aquí se declara lo que el diagnóstico cree necesario, aunque todavía no se consuma la pieza.

---

## 24. Bloque 6 del formulario: Decisión técnica y trazabilidad

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Estado final del diagnóstico
- Siguiente paso
- Requiere tercero
- Nota interna

### Controles sugeridos
- `ComboBox<String>` para estado final
- `ComboBox<String>` para siguiente paso
- `CheckBox` para requiere tercero
- `TextArea` para nota interna

### Valores seed sugeridos de siguiente paso
- **Pasar a reparación**
- **Esperar aprobación**
- **Esperar repuesto**
- **Enviar a tercero**
- **Cerrar como no reparable**

---

## 25. Botones finales del formulario

## Contenedor recomendado
**HBox**

### Botones oficiales
- `Button`: **Guardar diagnóstico**
- `Button`: **Guardar y solicitar aprobación**
- `Button`: **Guardar y pasar a reparación**
- `Button`: **Cancelar**

### Tooltips
- Guardar diagnóstico: **Registrar la evaluación técnica sin cambiar todavía de etapa**
- Guardar y solicitar aprobación: **Registrar el diagnóstico y marcarlo como pendiente de aprobación**
- Guardar y pasar a reparación: **Registrar el diagnóstico y mover el caso a la siguiente etapa**
- Cancelar: **Cerrar el formulario sin guardar cambios**

---

## 26. Submódulos conceptuales oficiales dentro del módulo Diagnóstico

Aunque visualmente viva como un solo módulo, sus áreas conceptuales oficiales son estas:
- Bandeja de diagnósticos
- Hallazgos técnicos
- Pruebas y checklist técnico
- Estimado y aprobación
- Repuestos requeridos
- Decisión técnica
- Historial y trazabilidad diagnóstica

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
No usar `TabPane` ni estructuras más complejas en esta primera versión. La lectura debe ser lineal, técnica y administrativa.

---

## 28. Textos oficiales del módulo Diagnóstico

### Labels y títulos
- Diagnóstico
- Hallazgos técnicos, pruebas, estimado, aprobación y decisión operativa del caso
- Buscar
- Estado
- Prioridad
- Técnico
- Sucursal
- Fecha
- Solo pendientes de aprobación
- Bandeja de diagnósticos
- Caso
- Cliente
- Equipo
- Hallazgo principal
- Fecha promesa
- Problema reportado
- Daño secundario
- Complejidad
- Riesgo
- Repuesto sugerido
- Mano de obra estimada
- Total estimado
- Tiempo estimado
- Aprobación requerida
- Siguiente paso
- Observación técnica
- Nota interna

### Botones
- Actualizar diagnósticos
- Exportar diagnósticos
- Abrir evaluación
- Limpiar filtros
- Abrir ficha diagnóstica
- Abrir ficha
- Guardar hallazgos
- Crear estimado
- Solicitar aprobación
- Pasar a reparación
- Marcar no reparable
- Guardar diagnóstico
- Guardar y solicitar aprobación
- Guardar y pasar a reparación
- Cancelar

---

## 29. Reglas visuales específicas del módulo Diagnóstico

- la bandeja de diagnósticos debe ser la pieza dominante del módulo
- el panel derecho debe mantener contexto técnico y decisión operativa del caso seleccionado
- el formulario debe dividirse en bloques muy claros y secuenciales
- hallazgo principal y estimado deben verse como información crítica
- las pruebas deben leerse rápido y sin ambigüedad
- la aprobación no debe sentirse jurídica, sino operativa
- la prioridad visual debe estar en la evaluación técnica y el destino del caso
- no abusar de paneles redondeados ni tarjetas infantiles
- el módulo debe sentirse técnico, sobrio y confiable

---

## 30. Relación del módulo Diagnóstico con otros módulos

Diagnóstico debe conectarse conceptualmente con:
- Recepción técnica
- Reparaciones
- Repuestos
- Envíos a tercero
- Entrega
- Notificaciones
- Caja, si el estimado o aprobación afectan cobro o anticipo

Su trabajo es convertir un ingreso técnico en una decisión operativa clara.

---

## 31. Decisión escrita en piedra

El módulo Diagnóstico de AppDemo debe construirse como una vista técnico-administrativa con `BorderPane` raíz, encabezado superior en `VBox`, filtros en `FlowPane`, un `SplitPane` central con `TableView` de diagnósticos a la izquierda y resumen contextual en `ScrollPane/VBox` a la derecha, además de un formulario interno de evaluación organizado mediante `ScrollPane` y bloques en `GridPane`.

---

## 32. Cierre

Este módulo debe transmitir que AppDemo no repara equipos adivinando. Cada caso pasa por una evaluación técnica clara, con hallazgos, pruebas, estimado, posible aprobación y un siguiente paso definido, todo dentro de una aplicación desktop ordenada y autocontenida.

