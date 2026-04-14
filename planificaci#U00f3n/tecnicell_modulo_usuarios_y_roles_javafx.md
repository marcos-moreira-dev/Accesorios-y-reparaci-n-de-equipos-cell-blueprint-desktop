# Lienzo del módulo Usuarios y roles para AppDemo en JavaFX

## 1. Identidad del módulo

### Nombre oficial del módulo en el menú
**Usuarios y roles**

### Texto visible del botón del sidebar
**Usuarios y roles**

### Tooltip del botón del sidebar
**Gestionar usuarios internos, roles del sistema, permisos por módulo, accesos y trazabilidad básica**

### Ícono conceptual
Usuario, credencial, candado o control de acceso.

### Título visible en pantalla
**Usuarios y roles**

### Subtítulo visible en pantalla
**Control institucional del sistema, permisos operativos, accesos y trazabilidad del personal interno**

### Tipo de módulo
Módulo administrativo-institucional de control de acceso.

### Objetivo del módulo
Permitir que AppDemo defina con claridad quién puede entrar al sistema, qué rol cumple cada usuario, qué módulos puede utilizar, qué acciones tiene restringidas y qué trazabilidad básica existe sobre su actividad dentro del negocio.

---

## 2. Rol del módulo dentro de la arquitectura GUI

Usuarios y roles no debe sentirse como un formulario técnico aislado ni como seguridad corporativa exagerada. Debe verse como la capa institucional que ordena quién recibe, quién repara, quién cobra, quién vende y quién administra el sistema.

### Regla arquitectónica principal
Cuando el usuario entre al módulo Usuarios y roles, la región central principal del sistema debe reemplazarse por una vista completa llamada conceptualmente:
**UsuariosRolesView**

### Filosofía de diseño
Este módulo debe transmitir:
- control institucional claro
- separación de responsabilidades
- acceso por rol entendible
- seguridad operativa sobria
- trazabilidad básica sin complejidad excesiva

### Qué no debe hacer
- no debe convertirse en sistema de recursos humanos completo
- no debe sentirse como consola técnica abstracta
- no debe perder la relación con los módulos reales de AppDemo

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
- `Label` principal: **Usuarios y roles**
- `Label` secundaria: **Control institucional del sistema, permisos operativos, accesos y trazabilidad del personal interno**

### Zona derecha
Un **HBox** con:
- `Button` secundario: **Actualizar usuarios**
- `Button` secundario: **Exportar directorio**
- `Button` principal: **Abrir usuario**

## Controles exactos

### Label principal
- Control: `Label`
- Texto exacto: **Usuarios y roles**

### Label secundaria
- Control: `Label`
- Texto exacto: **Control institucional del sistema, permisos operativos, accesos y trazabilidad del personal interno**

### Botón secundario 1
- Control: `Button`
- Texto exacto: **Actualizar usuarios**
- Tooltip: **Recargar los usuarios visibles en el directorio principal**

### Botón secundario 2
- Control: `Button`
- Texto exacto: **Exportar directorio**
- Tooltip: **Exportar la vista visible de usuarios, roles y estados**

### Botón principal
- Control: `Button`
- Texto exacto: **Abrir usuario**
- Tooltip: **Abrir la ficha detallada del usuario seleccionado**

---

## 6. Franja inferior del encabezado: filtros principales

## Contenedor recomendado
**FlowPane**

## Función
Permitir localizar usuarios activos, restringidos, por rol, por sucursal o por situación operativa.

## Controles recomendados

### Búsqueda principal
- Control: `TextField`
- Label asociado: **Buscar**
- Placeholder exacto: **Usuario, rol, sucursal, acción o referencia interna**
- Tooltip: **Buscar usuarios por nombre, rol, sucursal o texto relacionado**

### Filtro de estado del usuario
- Control: `ComboBox<String>`
- Label asociado: **Estado**
- Valores seed:
  - **Todos**
  - **Activo**
  - **Restringido**
  - **Bloqueado**
  - **Inactivo**
- Tooltip: **Filtrar usuarios según su situación actual dentro del sistema**

### Filtro de rol
- Control: `ComboBox<String>`
- Label asociado: **Rol**
- Valores seed:
  - **Todos**
  - **Administrador**
  - **Recepción**
  - **Técnico**
  - **Caja**
  - **Ventas**
  - **Inventario**
  - **Supervisor**
- Tooltip: **Filtrar usuarios según el rol principal que cumplen en AppDemo**

### Filtro de sucursal
- Control: `ComboBox<String>`
- Label asociado: **Sucursal**
- Valores seed:
  - **Todas**
  - **Matriz Centro**
  - **Norte Mall**
  - **Sur Express**
- Tooltip: **Filtrar usuarios según su sucursal principal de trabajo**

### Filtro de actividad
- Control: `ComboBox<String>`
- Label asociado: **Actividad**
- Valores seed:
  - **Todas**
  - **Reciente**
  - **Sin actividad reciente**
  - **Con cambios pendientes**
- Tooltip: **Filtrar usuarios según su actividad reciente dentro del sistema**

### Filtro de fecha
- Control: `DatePicker`
- Label asociado: **Fecha**
- Tooltip: **Consultar accesos o actividad del usuario en una fecha concreta**

### Opción rápida
- Control: `CheckBox`
- Texto exacto: **Solo restringidos o bloqueados**
- Tooltip: **Mostrar únicamente usuarios que requieren revisión administrativa inmediata**

### Botón limpiar
- Control: `Button`
- Texto exacto: **Limpiar filtros**
- Tooltip: **Restablecer la búsqueda y todos los filtros del módulo**

---

## 7. Cuerpo principal del módulo

## Contenedor recomendado
**SplitPane** horizontal en la región `center` del `BorderPane` raíz.

### Distribución principal
- panel izquierdo: directorio de usuarios y tabla principal
- panel derecho: resumen persistente del usuario seleccionado

### Proporción sugerida
- panel izquierdo: 68%
- panel derecho: 32%

---

## 8. Panel izquierdo del cuerpo principal

## Contenedor recomendado
**BorderPane**

### Estructura interna
- `top`: resumen ligero de resultados y acciones rápidas
- `center`: `TableView` principal de usuarios
- `bottom`: pie de paginación y resumen de cantidad

---

## 9. Franja superior del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos recomendados
- `Label`: **Directorio de usuarios**
- `Label`: **7 usuarios visibles**
- `Region` expansora para empujar acciones a la derecha
- `Button`: **Abrir ficha del usuario**

### Tooltips sugeridos
- Directorio de usuarios: **Listado principal de usuarios internos visibles según los filtros actuales**
- 7 usuarios visibles: **Cantidad visible de usuarios según la consulta actual**
- Abrir ficha del usuario: **Abrir el formulario detallado del usuario seleccionado**

---

## 10. TableView principal de usuarios

## Función
Ser la pieza dominante del módulo y permitir una lectura rápida de quién está dentro del sistema, qué rol cumple y qué estado de acceso mantiene.

## Contenedor
`TableView<UsuariosRolesRowModel>`

### Columnas oficiales
- Usuario
- Rol
- Estado
- Sucursal
- Último acceso
- Última acción
- Acción sugerida

### Seeds oficiales
1. Administrador AppDemo | Administrador | Activo | Matriz Centro | 16/04/2026 08:15 | Revisó reportes | Sin acción
2. Ana Vera | Recepción | Activo | Matriz Centro | 16/04/2026 09:05 | Registró ingreso técnico | Continuar operación
3. Técnico Rivera | Técnico | Activo | Matriz Centro | 16/04/2026 09:22 | Actualizó reparación | Revisar carga
4. Laura Gómez | Técnico | Activo | Norte Mall | 16/04/2026 09:41 | Confirmó diagnóstico | Continuar operación
5. Carlos Mendoza | Caja | Restringido | Matriz Centro | 15/04/2026 18:30 | Cerró caja | Revisar permisos
6. Usuario Ventas Demo | Ventas | Inactivo | Sur Express | 12/04/2026 15:10 | Venta rápida de mostrador | Reactivar o cerrar
7. Encargado Inventario | Inventario | Bloqueado | Matriz Centro | 14/04/2026 11:00 | Ajuste de stock | Restablecer acceso

### Tooltip general de la tabla
**Seleccione un usuario para consultar su rol, permisos, actividad reciente y la siguiente acción administrativa sugerida**

### Regla visual
Esta tabla debe ser la pieza dominante del módulo, más importante que cualquier bloque secundario.

---

## 11. Pie del panel izquierdo

## Contenedor recomendado
**HBox**

### Elementos sugeridos
- `Label`: **Mostrando 7 de 7 usuarios**
- `Label`: **Página 1 de 1**
- `Button`: **Anterior**
- `Button`: **Siguiente**

### Tooltips
- Mostrando 7 de 7 usuarios: **Resumen de resultados visibles según la consulta actual**
- Página 1 de 1: **Página actual dentro del directorio de usuarios**
- Anterior: **Ir a la página anterior de resultados**
- Siguiente: **Ir a la página siguiente de resultados**

### Regla técnica
Aunque inicialmente haya pocos usuarios, la estructura debe soportar paginación para mantener consistencia con el resto del sistema.

---

## 12. Panel derecho del cuerpo principal

## Contenedor recomendado
**ScrollPane** con un **VBox** interno llamado conceptualmente `usuariosRolesSummaryPanel`.

## Función
Mantener visible el contexto institucional del usuario seleccionado y dejar clara su capacidad operativa dentro del sistema.

### Subbloques internos
1. Resumen general del usuario
2. Rol y estado
3. Módulos habilitados
4. Acceso y seguridad
5. Actividad reciente y contexto operativo
6. Acciones rápidas

---

## 13. Subbloque: Resumen general del usuario

## Contenedor recomendado
**VBox**

### Campos visibles
- Usuario
- Nombre visible
- Sucursal
- Responsable jerárquico

### Seeds sugeridos
- Usuario: **Carlos Mendoza**
- Nombre visible: **Carlos Mendoza**
- Sucursal: **Matriz Centro**
- Responsable jerárquico: **Administrador AppDemo**

---

## 14. Subbloque: Rol y estado

## Contenedor recomendado
**GridPane**

### Campos visibles
- Rol principal
- Estado actual
- Restricción crítica
- Observación administrativa

### Seeds sugeridos
- Rol principal: **Caja**
- Estado actual: **Restringido**
- Restricción crítica: **No puede editar permisos ni configuración**
- Observación administrativa: **Acceso acotado solo a cobros y cierres permitidos**

### Regla visual
Este bloque debe dejar clarísimo qué puede y qué no puede hacer el usuario, al menos a alto nivel.

---

## 15. Subbloque: Módulos habilitados

## Contenedor recomendado
**VBox** o `GridPane`

### Campos visibles
- Recepción técnica
- Diagnóstico
- Reparaciones
- Entrega
- Caja
- Venta rápida
- Inventario
- Reportes

### Seeds sugeridos
- Recepción técnica: **No**
- Diagnóstico: **No**
- Reparaciones: **No**
- Entrega: **Sí**
- Caja: **Sí**
- Venta rápida: **Sí**
- Inventario: **No**
- Reportes: **Sí, lectura**

### Regla visual
Este bloque debe ser rápido de leer, no una matriz gigantesca.

---

## 16. Subbloque: Acceso y seguridad

## Contenedor recomendado
**GridPane**

### Campos visibles
- Acceso activo
- PIN o acceso rápido
- Bloqueo manual
- Restablecimiento pendiente

### Seeds sugeridos
- Acceso activo: **Sí**
- PIN o acceso rápido: **Configurado**
- Bloqueo manual: **No**
- Restablecimiento pendiente: **No**

---

## 17. Subbloque: Actividad reciente y contexto operativo

## Contenedor recomendado
**VBox**

### Campos visibles
- Último acceso
- Última acción
- Carga operativa
- Siguiente revisión sugerida

### Seeds sugeridos
- Último acceso: **15/04/2026 18:30**
- Última acción: **Cerró caja del día**
- Carga operativa: **Media**
- Siguiente revisión sugerida: **Revisar permisos de cierre y conciliación**

---

## 18. Subbloque: Acciones rápidas

## Contenedor recomendado
**VBox** o `HBox` apilado según el espacio.

### Botones oficiales
- `Button`: **Abrir ficha**
- `Button`: **Cambiar rol**
- `Button`: **Editar permisos**
- `Button`: **Bloquear acceso**
- `Button`: **Ver actividad**
- `Button`: **Restablecer acceso**

### Tooltips
- Abrir ficha: **Abrir la ficha completa del usuario seleccionado**
- Cambiar rol: **Cambiar el rol principal asignado al usuario**
- Editar permisos: **Modificar los permisos operativos del usuario o rol**
- Bloquear acceso: **Bloquear temporalmente el acceso del usuario al sistema**
- Ver actividad: **Consultar el resumen reciente de acciones del usuario**
- Restablecer acceso: **Restablecer o reactivar el acceso del usuario**

---

## 19. Vista o subvista de formulario de usuarios y roles

Aunque el directorio sea la vista por defecto, el módulo debe contemplar una ficha principal del usuario.

## Contenedor recomendado del formulario
**ScrollPane** con un **VBox** interno y bloques organizados en `GridPane`.

### Estructura interna del formulario
1. Datos generales del usuario
2. Rol principal
3. Permisos por módulo
4. Acceso y seguridad
5. Actividad y contexto operativo
6. Cierre o siguiente paso

---

## 20. Bloque 1 del formulario: Datos generales del usuario

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Nombre completo
- Usuario visible
- Contacto interno
- Sucursal
- Estado del usuario

### Controles sugeridos
- `TextField` para nombre completo
- `TextField` para usuario visible
- `TextField` para contacto interno
- `ComboBox<String>` para sucursal
- `ComboBox<String>` para estado del usuario

### Valores seed sugeridos de estado del usuario
- **Activo**
- **Restringido**
- **Bloqueado**
- **Inactivo**

### Regla conceptual
Este bloque debe dejar claro quién es la persona dentro del sistema y en qué sucursal opera.

---

## 21. Bloque 2 del formulario: Rol principal

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Rol principal
- Perfil secundario
- Descripción operativa

### Controles sugeridos
- `ComboBox<String>` para rol principal
- `ComboBox<String>` para perfil secundario opcional
- `TextArea` para descripción operativa

### Valores seed sugeridos de rol principal
- **Administrador**
- **Recepción**
- **Técnico**
- **Caja**
- **Ventas**
- **Inventario**
- **Supervisor**

### Regla conceptual
Este bloque debe explicar la identidad operativa del usuario dentro del negocio.

---

## 22. Bloque 3 del formulario: Permisos por módulo

## Contenedor recomendado
**GridPane**

### Campos recomendados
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
- Configuración

### Controles sugeridos
- `CheckBox` para acceso básico a cada módulo
- `CheckBox` adicional opcional para edición o aprobación en módulos sensibles

### Regla conceptual
Este bloque es el corazón real del módulo y debe ser extremadamente claro, no recargado.

---

## 23. Bloque 4 del formulario: Acceso y seguridad

## Contenedor recomendado
**GridPane**

### Campos recomendados
- PIN o acceso rápido
- Acceso activo
- Bloqueo manual
- Restablecimiento requerido

### Controles sugeridos
- `TextField` para PIN o acceso rápido
- `CheckBox` para acceso activo
- `CheckBox` para bloqueo manual
- `CheckBox` para restablecimiento requerido

### Regla conceptual
No hace falta volver esto seguridad bancaria, pero sí debe verse serio y controlado.

---

## 24. Bloque 5 del formulario: Actividad y contexto operativo

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Último acceso
- Última acción relevante
- Carga operativa
- Observación administrativa

### Controles sugeridos
- `TextField` o `Label` para último acceso
- `TextField` o `Label` para última acción relevante
- `ComboBox<String>` para carga operativa
- `TextArea` para observación administrativa

### Valores seed sugeridos de carga operativa
- **Baja**
- **Media**
- **Alta**

### Regla conceptual
Este bloque conecta la identidad institucional del usuario con su realidad operativa dentro del negocio.

---

## 25. Bloque 6 del formulario: Cierre o siguiente paso

## Contenedor recomendado
**GridPane**

### Campos recomendados
- Aplicar cambios
- Desactivar usuario
- Revisar permisos críticos
- Nota final

### Controles sugeridos
- `CheckBox` para aplicar cambios inmediatos
- `CheckBox` para desactivar usuario
- `CheckBox` para revisar permisos críticos
- `TextArea` para nota final

### Regla conceptual
Este bloque deja claro qué hacer con el usuario después de editar su ficha.

---

## 26. Botones finales del formulario

## Contenedor recomendado
**HBox**

### Botones oficiales
- `Button`: **Guardar usuario**
- `Button`: **Guardar y aplicar cambios**
- `Button`: **Guardar y bloquear**
- `Button`: **Cancelar**

### Tooltips
- Guardar usuario: **Registrar la información actual del usuario sin ejecutar otra acción adicional**
- Guardar y aplicar cambios: **Guardar la ficha y aplicar inmediatamente los cambios de rol o permisos**
- Guardar y bloquear: **Guardar la ficha y bloquear el acceso del usuario seleccionado**
- Cancelar: **Cerrar el formulario sin guardar cambios**

---

## 27. Submódulos conceptuales oficiales dentro del módulo Usuarios y roles

Aunque visualmente viva como un solo módulo, sus áreas conceptuales oficiales son estas:
- Directorio de usuarios
- Ficha del usuario
- Roles del sistema
- Permisos por módulo
- Accesos y seguridad
- Actividad y trazabilidad
- Desempeño y contexto operativo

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
No usar `TabPane` ni estructuras más complejas en esta primera versión. La lectura debe ser lineal, institucional y operativa.

---

## 29. Textos oficiales del módulo Usuarios y roles

### Labels y títulos
- Usuarios y roles
- Control institucional del sistema, permisos operativos, accesos y trazabilidad del personal interno
- Buscar
- Estado
- Rol
- Sucursal
- Actividad
- Fecha
- Solo restringidos o bloqueados
- Directorio de usuarios
- Usuario
- Último acceso
- Última acción
- Acción sugerida
- Nombre visible
- Responsable jerárquico
- Rol principal
- Restricción crítica
- Observación administrativa
- Módulos habilitados
- PIN o acceso rápido
- Bloqueo manual
- Restablecimiento pendiente
- Carga operativa
- Descripción operativa
- Contacto interno
- Nota final

### Botones
- Actualizar usuarios
- Exportar directorio
- Abrir usuario
- Limpiar filtros
- Abrir ficha del usuario
- Abrir ficha
- Cambiar rol
- Editar permisos
- Bloquear acceso
- Ver actividad
- Restablecer acceso
- Guardar usuario
- Guardar y aplicar cambios
- Guardar y bloquear
- Cancelar

---

## 30. Reglas visuales específicas del módulo Usuarios y roles

- el directorio de usuarios debe ser la pieza dominante del módulo
- el panel derecho debe mantener contexto del usuario, su rol y su capacidad operativa dentro del sistema
- el formulario debe dividirse en bloques claros y secuenciales
- la diferencia entre rol, permisos, estado y seguridad debe verse con claridad
- los accesos críticos deben ser visibles sin volver caótica la pantalla
- la prioridad visual debe estar en el control institucional del sistema y no en decoración
- no abusar de paneles redondeados ni tarjetas infantiles
- el módulo debe sentirse sobrio, serio y útil para la administración interna

---

## 31. Relación del módulo Usuarios y roles con otros módulos

Usuarios y roles debe conectarse conceptualmente con:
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
- Configuración

Su trabajo es ordenar quién puede hacer qué dentro del sistema y dejar trazabilidad básica del uso interno.

---

## 32. Decisión escrita en piedra

El módulo Usuarios y roles de AppDemo debe construirse como una vista administrativo-institucional con `BorderPane` raíz, encabezado superior en `VBox`, filtros en `FlowPane`, un `SplitPane` central con `TableView` de usuarios a la izquierda y resumen contextual en `ScrollPane/VBox` a la derecha, además de una ficha interna organizada mediante `ScrollPane` y bloques en `GridPane`.

---

## 33. Cierre

Este módulo debe transmitir que AppDemo no deja que cualquiera toque cualquier cosa. Cada usuario debe tener rol claro, permisos entendibles, acceso controlado y trazabilidad suficiente dentro de una aplicación desktop ordenada y autocontenida.