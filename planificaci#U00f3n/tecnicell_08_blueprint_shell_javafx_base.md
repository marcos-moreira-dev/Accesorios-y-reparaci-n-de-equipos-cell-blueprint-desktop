# AppDemo · Documento transversal 08

# Blueprint base del shell JavaFX

## 1. Propósito del documento

Este documento define el esqueleto visual y estructural del desktop de AppDemo antes de diseñar los módulos concretos.

Su función es fijar cómo se organiza la aplicación por fuera de los módulos, dejando el área central lista para que cada módulo se cargue después sin romper consistencia.

Este blueprint no describe todavía el contenido interno de Recepción técnica, Diagnóstico, Reparaciones ni otros módulos. Describe únicamente la **infraestructura circundante del frontend desktop**.

---

## 2. Idea general del shell

La aplicación debe sentirse como una herramienta administrativa desktop clásica, sobria y autocontenida.

La estructura global debe comunicar tres cosas:
- navegación estable
- área de trabajo dominante
- contexto visible sin saturación

La ventana principal no debe sentirse como una colección de paneles improvisados. Debe sentirse como una única aplicación con esqueleto fijo y módulos intercambiables.

---

## 3. Contenedor raíz recomendado

## Control principal
**BorderPane**

Esta es la mejor decisión para el shell principal porque permite dividir la aplicación en regiones claras sin sobreingeniería.

### Distribución general del `BorderPane` raíz
- `left`: sidebar global
- `top`: top bar o franja superior global
- `center`: área principal de trabajo
- `right`: reservado para uso opcional o no usado a nivel global
- `bottom`: reservado para barra de estado opcional o no usado

### Decisión oficial
El shell principal debe partir de un **BorderPane** como raíz de `MainLayout.fxml`.

---

## 4. Sidebar global

## Función
El sidebar es la navegación principal del sistema. Es el lugar donde viven los botones de módulos.

## Contenedor recomendado
**VBox** dentro de la región `left` del `BorderPane` raíz.

## Estructura interna sugerida del sidebar
1. bloque superior de identidad
2. bloque medio de navegación
3. bloque inferior de acciones secundarias

---

## 5. Bloque superior del sidebar

## Función
Dar identidad al sistema y anclar visualmente el desktop.

## Contenedor recomendado
**VBox**

## Elementos recomendados
- ícono o logo del sistema
- nombre del sistema
- subtítulo pequeño tipo demo o versión

## Controles JavaFX sugeridos
- `Label` para nombre del sistema
- `Label` para subtítulo
- `ImageView` opcional para logo
- `Region` o separador visual sutil

## Textos sugeridos
- **AppDemo Demo Desktop**
- **Sistema técnico y comercial**

## Regla visual
Este bloque no debe ocupar demasiado alto. Solo debe servir como ancla visual superior.

---

## 6. Bloque medio del sidebar

## Función
Contener los botones de navegación de los módulos.

## Contenedor recomendado
**VBox**

## Alternativa no recomendada por ahora
No usar `ListView` para la navegación principal del sidebar si lo que se busca es control visual más fino de botones, estados activos e íconos.

## Controles recomendados
- `Button` para cada módulo
- `HBox` interno opcional dentro de cada botón si luego se desea componer ícono + texto

## Regla de navegación
Cada botón del sidebar debe cargar un módulo principal en el área central.

## Módulos visibles sugeridos en el sidebar
- Inicio
- Clientes
- Recepción técnica
- Diagnóstico
- Reparaciones
- Repuestos
- Envíos a tercero
- Entrega
- Notificaciones
- Accesorios
- Venta rápida
- Caja
- Inventario
- Reportes
- Usuarios y roles
- Configuración
- Proveedores
- Compras

## Regla de percepción
El sidebar debe verse sólido, técnico y estable. No como menú web, sino como navegación de software desktop.

---

## 7. Bloque inferior del sidebar

## Función
Contener acciones secundarias globales.

## Contenedor recomendado
**VBox**

## Controles sugeridos
- `Button` para **Restablecer demo**
- `Button` para **Acerca del sistema**
- `Button` opcional para **Salir**

## Regla
Estas acciones deben quedar separadas visualmente de los módulos para no confundir navegación con comandos globales.

---

## 8. Top bar global

## Función
El top bar no debe competir con el contenido del módulo. Debe actuar como franja superior ligera para contexto general del sistema.

## Contenedor recomendado
**HBox** en la región `top` del `BorderPane` raíz.

## Estructura recomendada
- zona izquierda: contexto general
- zona central: opcional, normalmente vacía
- zona derecha: acciones o estado de sesión demo

---

## 9. Zona izquierda del top bar

## Función
Mostrar contexto global ligero, no el título completo del módulo.

## Controles sugeridos
- `Label` con nombre del negocio o demo activa
- `Label` secundaria con sucursal activa o contexto general

## Textos sugeridos
- **AppDemo**
- **Demo local autocontenida**

## Regla
No duplicar aquí todo el título del módulo, porque cada módulo ya deberá tener su propio encabezado interno.

---

## 10. Zona derecha del top bar

## Función
Mostrar estado de sesión o contexto demo sin complicación.

## Contenedor recomendado
**HBox**

## Controles sugeridos
- `Label` para usuario demo activo
- `Label` para sucursal demo activa
- `Button` opcional para cambiar tema si más adelante se permite

## Seeds sugeridos
- **Usuario demo: Administrador**
- **Sucursal: Matriz Centro**

## Regla
Mantenerlo sobrio. No convertir el top bar en una barra de herramientas saturada.

---

## 11. Área principal de trabajo

## Función
Es la región más importante del sistema. Aquí se cargan los módulos.

## Región del layout
`center` del `BorderPane` raíz.

## Contenedor recomendado
**StackPane** o `BorderPane` simple usado como host central.

## Decisión oficial
Usar un **StackPane** como contenedor principal de módulos cargados dinámicamente.

### Nombre conceptual recomendado
`moduleContentHost`

## Responsabilidad del contenedor
- recibir el `Node` principal del módulo activo
- reemplazar visualmente el contenido anterior
- mantener el shell estable

## Regla crítica
El área central debe quedar vacía de lógica específica del negocio en el shell. Todo contenido del negocio entra después, módulo por módulo.

---

## 12. Estructura interna esperada del módulo una vez cargado

Aunque este documento no diseña módulos, sí debe dejar fijado el contrato espacial mínimo que el shell espera recibir.

Cada módulo cargado en `moduleContentHost` debería comportarse como una vista completa que normalmente contendrá:
- encabezado propio del módulo
- barra de filtros o herramientas
- subnavegación interna si aplica
- contenido principal
- panel derecho persistente cuando corresponda
- barra de paginación o pie de resultados cuando haya tablas grandes

Eso significa que el shell no debe intentar resolver esos elementos internos. El shell solo aloja el módulo.

---

## 13. Separación de responsabilidades entre shell y módulo

## Lo que sí resuelve el shell
- sidebar
- top bar
- navegación global
- contenedor central
- identidad general del producto
- acciones globales como reset demo

## Lo que no resuelve el shell
- filtros internos del módulo
- submódulos
- panel derecho del módulo
- tablas del módulo
- paginación interna del módulo
- formularios del módulo

## Regla escrita en piedra
El shell no debe contaminarse con lógica interna de cada módulo.

---

## 14. Barra de estado inferior

## Decisión recomendada
No hacer una barra inferior global por defecto en esta primera versión.

## Justificación
Agregar un `bottom` global suele meter ruido si no hay una necesidad muy clara.

## Excepción futura opcional
Si más adelante se desea, se podría incluir una barra muy ligera con:
- versión demo
- estado del store demo
- mensaje corto de sistema

Pero por ahora no es prioridad.

---

## 15. Regla de composición visual del shell

El shell debe proyectar:
- estabilidad
- jerarquía visual clara
- foco en el contenido central
- sensación de software real

## No debe proyectar
- exceso de paneles
- diseño web improvisado
- barras redundantes
- saturación de controles globales

---

## 16. Dimensión relativa recomendada de regiones

Estas proporciones son conceptuales y pueden ajustarse luego, pero sirven como referencia.

### Sidebar
Aproximadamente entre **220 px y 280 px** de ancho visual equivalente.

### Top bar
Altura moderada, aproximadamente entre **48 px y 72 px** de alto visual equivalente.

### Área central
Debe dominar visualmente la ventana.

### Regla
La mayor parte del espacio siempre debe pertenecer al área de trabajo.

---

## 17. Estado visual activo del sidebar

Cada botón de módulo debe tener un estado visual claro cuando esté activo.

## Qué debe cambiar al estar activo
- fondo o superficie del botón
- color de texto o ícono
- borde lateral o acento visual discreto

## Qué no debe pasar
- no debe parecer un tab web exagerado
- no debe competir más que el propio contenido del módulo

---

## 18. Navegación global recomendada

## Patrón
Cada botón del sidebar debe invocar al navegador global del sistema para reemplazar el contenido del `moduleContentHost`.

## Conceptos JavaFX que encajan
- `MainLayoutController` como controlador del shell
- `ModuleNavigator` como soporte de navegación
- `StackPane` como host central

## Regla
El cambio de módulo debe sentirse inmediato y limpio, sin cambiar el esqueleto general de la ventana.

---

## 19. Infraestructura global visible que el shell debe sugerir

Aunque el shell esté vacío en el centro, debe sugerir que pertenece a una app madura.

### Elementos que ayudan a esa percepción
- sidebar consistente
- top bar limpio
- tipografía sobria
- espaciado adecuado
- botones uniformes
- iconografía controlada
- host central grande y limpio

---

## 20. Componentes JavaFX mínimos del shell

Lista oficial mínima recomendada para el shell:

- `BorderPane`
- `VBox`
- `HBox`
- `StackPane`
- `Label`
- `Button`
- `ImageView` opcional
- `Region`
- `Separator` opcional

## Regla importante
No meter `SplitPane`, `TabPane`, `Accordion`, `Drawer`, `TreeView` u otros controles globales innecesarios en el shell principal. La arquitectura base debe ser simple.

---

## 21. Esqueleto conceptual del `MainLayout.fxml`

## Raíz
`BorderPane`

### Región `left`
Sidebar global como `VBox`

### Región `top`
Top bar global como `HBox`

### Región `center`
`StackPane` llamado conceptualmente `moduleContentHost`

### Región `right`
Vacía a nivel shell

### Región `bottom`
Vacía a nivel shell

---

## 22. Blueprint verbal de la experiencia espacial

Cuando el usuario abre la app, debe percibir esto:

- a la izquierda, una columna firme de navegación
- arriba, una franja ligera de contexto
- al centro, una gran superficie donde vive el trabajo real
- el resto del sistema permanece estable mientras cambian los módulos

Ese comportamiento es fundamental para que luego cualquier módulo, por complejo que sea, se sienta parte de un solo producto.

---

## 23. Decisión escrita en piedra

El shell global de AppDemo debe construirse con un `BorderPane` raíz, un sidebar izquierdo fijo en `VBox`, un top bar superior ligero en `HBox` y un área central de carga dinámica en `StackPane`, dejando el contenido de los módulos completamente fuera del shell principal.

---

## 24. Cierre

Este documento define el esqueleto oficial del frontend JavaFX antes de diseñar módulos concretos. Su misión es asegurar que todo lo que venga después encaje dentro de una estructura desktop clara, sobria, simple y suficientemente profesional para una demo propagandística convincente.

