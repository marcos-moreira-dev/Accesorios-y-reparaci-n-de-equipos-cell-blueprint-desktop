# UX Patterns AppDemo

## Objetivo

Definir patrones UX/UI para que AppDemo se vea y se sienta como una herramienta de trabajo seria, moderna y operativa.

## Principios UX Transversales

- La UI debe ayudar a decidir y avanzar.
- El usuario debe entender rapido el estado del caso.
- El contexto relevante debe estar visible cuando haga falta.
- El color informa, no adorna.
- Las pantallas deben ser estables y predecibles.
- Se debe priorizar densidad media-alta, no minimalismo vacio.
- Los modales deben ser excepcion, no regla.

## Recursos UX Permitidos

- context bar
- status chips
- heat indicators
- timeline corta
- split view
- sticky summary panel
- section cards discretas
- contadores operativos
- stepper solo para flujos reales
- exception panels
- aging bars

## Recurso Condicional: Calendario

El calendario solo debe usarse si resuelve una necesidad operativa real, por ejemplo:

- agenda tecnica futura
- capacidad diaria
- retiros programados
- promesas de entrega

No debe usarse como adorno ni como componente central donde no haya operacion basada en fecha/capacidad.

## Patrones Por Tipo De Pantalla

### Dashboard

- KPIs utiles arriba
- alertas y excepciones visibles
- cola operativa del dia
- actividad reciente util
- pocos graficos, solo los que ayuden a decidir

### CRUD maestro-detalle

- `SplitPane` 68/32 o 70/30
- listado a la izquierda
- detalle o resumen a la derecha
- acciones clave visibles

### Bandeja operativa

- filtros visibles
- conteo de resultados
- tabla dominante
- detalle contextual persistente
- paginacion clara

### Wizard tecnico

- barra de pasos
- formulario central
- resumen lateral
- validacion por paso
- guardar borrador visible

### Caja

- foco en resumen economico
- saldo y bloqueo muy visibles
- bandeja y resumen conectados

### Reportes

- lectura ejecutiva por bloques
- KPIs arriba
- excepciones antes que charts bonitos
- tablas soporte abajo

### Configuracion

- categorias a la izquierda
- formulario contextual a la derecha
- cambios sin guardar claramente visibles

## Patrones Por Modulo

### Inicio

- layout: dashboard operativo
- persistente: KPIs, alertas, cola operativa, actividad
- accion principal: abrir modulos clave
- senales utiles: alertas, vencidos, pendientes de cobro
- usar: contadores criticos y excepciones
- evitar: dashboard recargado y decorativo

### Recepcion tecnica

- layout: bandeja + detalle o wizard corto
- persistente: cliente, equipo, checklist, prioridad
- accion principal: nuevo ingreso y apertura de ficha
- senales utiles: checklist, prioridad, estado inicial
- usar: context bar y checklist visual
- evitar: tarjetas grandes o enfoque emocional

### Diagnostico

- layout: bandeja + detalle comparativo
- persistente: problema reportado, hallazgo, aprobacion, decision
- accion principal: registrar hallazgos y pasar a reparacion
- senales utiles: riesgo, aprobacion, complejidad
- usar: bloque comparativo `cliente dice / tecnico confirma`
- evitar: tabs que escondan la decision principal

### Reparaciones

- layout: bandeja + detalle
- persistente: intervencion, tecnico, repuesto, bloqueo, pruebas
- accion principal: registrar intervencion y marcar listo
- senales utiles: bloqueo, aging, dependencia de repuesto
- usar: tracker tecnico corto
- evitar: kanban suelto tipo post-it

### Repuestos

- layout: bandeja + detalle
- persistente: stock, reserva, compatibilidad, caso relacionado
- accion principal: reservar, liberar, usar o pedir
- senales utiles: stock critico, compatibilidad, caso bloqueado
- usar: semaforo de stock
- evitar: estetica de bodega generica

### Envios a tercero

- layout: bandeja + detalle
- persistente: tercero, fechas, costo, retraso, impacto
- accion principal: registrar seguimiento y retorno
- senales utiles: dias fuera, retraso, dependencia del cliente
- usar: timeline salida-retorno
- evitar: vista tipo chat

### Entrega

- layout: bandeja + detalle
- persistente: validacion final, accesorios, saldo, notificacion
- accion principal: confirmar entrega
- senales utiles: bloqueo por saldo, listo/no listo, checklist final
- usar: checklist de liberacion
- evitar: success screen festivo

### Notificaciones

- layout: bandeja + detalle
- persistente: canal, intento, respuesta, caso relacionado
- accion principal: enviar o reintentar
- senales utiles: leido, sin respuesta, prioridad
- usar: timeline corta de intentos
- evitar: chat UI

### Clientes

- layout: bandeja + detalle
- persistente: contacto, historial tecnico, historial comercial, saldo
- accion principal: abrir ficha y abrir casos/ventas
- senales utiles: canal preferido, ultima actividad, saldo
- usar: ficha lateral unificada
- evitar: CRM tipo pipeline

### Accesorios

- layout: bandeja + detalle
- persistente: stock, variante, precio, compatibilidad
- accion principal: abrir venta rapida o reponer
- senales utiles: bajo stock, rotacion alta, destacado
- usar: chips de variante
- evitar: look de ecommerce

### Venta rapida

- layout: listado/productos + carrito lateral
- persistente: carrito, total, descuento, forma de pago
- accion principal: cobrar
- senales utiles: stock inline, estado de cobro, vinculo a caso
- usar: carrito fijo con acciones claras
- evitar: POS retail full-screen

### Caja

- layout: bandeja + resumen economico
- persistente: saldo, referencia, metodo de pago, estado del dia
- accion principal: cobrar saldo o cerrar caja
- senales utiles: bloquea entrega, pendiente, pagado, cerrado
- usar: franja de resumen diario
- evitar: look de libro contable pesado

### Inventario

- layout: bandeja + detalle
- persistente: stock actual/minimo, ubicacion, ultima actividad
- accion principal: ajustar, reservar o mover
- senales utiles: bajo stock, sin stock, tecnico/comercial
- usar: mini barra de stock
- evitar: mapas decorativos de bodega

### Proveedores

- layout: bandeja + detalle
- persistente: rubro, contacto, tiempos, confiabilidad
- accion principal: abrir compra o registrar incidencia
- senales utiles: retrasos, pedidos abiertos, SLA
- usar: badges de tiempo y confiabilidad
- evitar: libreta simple de contactos

### Compras

- layout: bandeja + detalle
- persistente: orden, proveedor, prioridad, recepcion parcial
- accion principal: registrar pedido y recepcion
- senales utiles: retraso, parcialidad, impacto en caso
- usar: barra de recepcion parcial
- evitar: ver la compra como documento estatico

### Reportes

- layout: lectura ejecutiva por bloques
- persistente: filtros y KPI clave
- accion principal: exportar o abrir modulo relacionado
- senales utiles: umbrales, alertas, tendencias
- usar: micrograficas discretas
- evitar: exceso de donuts y charts decorativos

### Usuarios y roles

- layout: bandeja + detalle
- persistente: rol, estado, accesos, ultima actividad
- accion principal: editar permisos o restringir acceso
- senales utiles: activo, restringido, bloqueado
- usar: matriz compacta de permisos
- evitar: estetica ciber exagerada

### Configuracion

- layout: categorias 30/70
- persistente: categoria seleccionada, impacto, cambios sin guardar
- accion principal: guardar cambios
- senales utiles: cambios pendientes, validacion inline
- usar: indicador de modulos impactados
- evitar: acordeones profundos y opciones escondidas

## Anti-patrones UX/UI

- dashboard de showroom
- demasiadas cards
- sombras grandes
- demasiados badges por fila
- colores chillones
- wizard donde no hace falta
- modales para casi todo
- tabs que esconden el trabajo real
- copiar estetica de startup web o POS retail a todo el sistema

## Regla Final

AppDemo debe sentirse como una herramienta de operacion seria: clara, firme, util y con identidad. Nunca barata ni improvisada.
