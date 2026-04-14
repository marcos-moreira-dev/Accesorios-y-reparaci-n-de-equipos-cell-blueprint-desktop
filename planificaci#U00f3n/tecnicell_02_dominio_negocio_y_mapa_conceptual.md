# AppDemo · Documento transversal 02

# Dominio del negocio y mapa conceptual

## 1. Definición general del dominio

AppDemo debe entenderse como un **negocio híbrido de servicio técnico y venta de accesorios**, donde ambos mundos comparten cliente, caja, inventario y atención, pero donde el flujo más importante y diferenciador es el del servicio técnico.

La lógica del negocio no debe modelarse como dos productos aislados, sino como una operación única con dos ejes:

### Eje principal
**Servicio técnico**

### Eje secundario
**Venta de accesorios**

---

## 2. Entidades conceptuales principales del negocio

A nivel de negocio, antes de programación, las entidades más importantes son estas:

- cliente
- equipo recibido
- orden o caso técnico
- diagnóstico
- reparación o intervención
- repuesto o pieza
- entrega técnica
- notificación
- accesorio o producto comercial
- venta
- cobro
- técnico o usuario interno

---

## 3. Cliente

El cliente no es solo una persona con teléfono. Es el punto de unión entre servicio técnico y venta.

### Qué representa
- quién trae un equipo
- quién compra un accesorio
- quién aprueba una reparación
- quién retira un equipo
- quién mantiene historial con el local

### Qué cosas puede tener asociadas
- datos básicos
- contacto
- historial técnico
- historial comercial
- observaciones
- equipos asociados

---

## 4. Equipo recibido

El equipo recibido es el objeto físico sobre el que gira el flujo técnico.

### Qué representa
- celular
- tablet
- laptop ligera, si el negocio luego lo maneja
- accesorio con reparación, en caso puntual

### Qué cosas conceptuales debe capturar
- marca
- modelo
- color
- IMEI o serie si aplica
- estado físico visible
- si enciende o no
- si entra bloqueado o desbloqueado
- accesorios entregados junto al equipo
- falla reportada por el cliente

---

## 5. Caso técnico

El caso técnico es la unidad administrativa real del servicio técnico.

### Qué representa
Un trabajo abierto dentro del sistema.

### Qué debe unificar
- cliente
- equipo
- problema reportado
- estado del caso
- fechas
- técnico responsable
- costo estimado o acordado
- observaciones

### Idea clave
El caso técnico no es la reparación en sí, sino el expediente operativo del trabajo.

---

## 6. Diagnóstico

El diagnóstico separa lo que el cliente cree que tiene el equipo de lo que el técnico realmente encuentra.

### Qué representa
La evaluación técnica inicial.

### Qué puede producir
- confirmación de falla
- nueva hipótesis de daño
- necesidad de repuesto
- necesidad de aprobación
- descarte de reparación
- envío a tercero

### Valor de negocio
Profesionaliza el servicio y reduce la improvisación.

---

## 7. Reparación o intervención

La reparación es la acción técnica concreta aplicada al equipo.

### Tipos de intervención que conviene modelar
- ajuste rápido
- cambio de pantalla
- cambio de batería
- cambio de puerto de carga
- reparación de cámara
- reparación de altavoz o micrófono
- limpieza técnica
- revisión por humedad
- cambio de pieza interna
- ajuste post-reparación

### Qué debe quedar claro
- qué se hizo
- quién lo hizo
- cuándo se hizo
- si quedó completo
- si requiere revisión adicional

---

## 8. Repuesto o pieza

El repuesto conecta el taller con inventario y compras.

### Tipos conceptuales frecuentes
- pantalla
- batería
- puerto
- flex
- cámara
- módulo de carga
- carcasa
- tornillería
- adhesivo
- mica técnica

### Qué interesa del repuesto
- disponibilidad
- compatibilidad
- consumo
- relación con el trabajo técnico

---

## 9. Envío a tercero

No todos los casos deben resolverse internamente.

### Qué representa
La derivación del trabajo a:
- técnico externo
- laboratorio externo
- especialista

### Qué cosas debe contemplar
- fecha de envío
- responsable externo
- estado del envío
- fecha estimada de retorno
- incidencia externa

---

## 10. Entrega técnica

La entrega técnica cierra el ciclo del servicio.

### Qué representa
La devolución del equipo al cliente con cierre operativo.

### Qué debe contemplar
- estado final del trabajo
- prueba básica al entregar
- cobro pendiente o saldado
- conformidad del cliente
- observación final
- posible postservicio

---

## 11. Notificación

La notificación es el puente entre el sistema y la comunicación real del negocio.

### Casos más típicos
- equipo recibido
- diagnóstico listo
- falta aprobación
- reparación terminada
- equipo listo para retiro
- saldo pendiente
- repuesto demorado

### Idea clave
No es chat. Es trazabilidad de aviso.

---

## 12. Producto comercial o accesorio

El accesorio es el objeto comercial del negocio.

### Tipos frecuentes
- micas
- cargadores
- cables
- audífonos
- adaptadores
- memorias
- discos externos
- cases
- power banks
- parlantes pequeños

### Qué representa
La parte de retail rápido del local.

---

## 13. Venta

La venta puede ser:
- venta de accesorio
- venta de servicio técnico
- venta mixta

### Idea importante
Para este negocio conviene que la venta no sea solo “POS de accesorios”, sino un módulo capaz de convivir con cobros de reparación.

---

## 14. Cobro

El cobro representa la formalización económica del trabajo o la venta.

### Casos posibles
- cobro completo de accesorio
- anticipo de reparación
- saldo restante al retirar
- pago de repuesto adicional
- pago mixto

---

## 15. Usuario interno o técnico

Dentro del negocio puede haber distintos roles, aunque el local sea pequeño.

### Roles conceptuales mínimos
- recepción
- técnico
- vendedora
- caja
- administrador

Aunque una sola persona haga varias cosas, el sistema debe poder imaginar esas funciones por separado.

---

## 16. Flujo conceptual principal del negocio

El flujo dominante del sistema debe ser este:

1. cliente llega con equipo
2. se registra recepción
3. se revisa el estado físico inicial
4. se genera caso técnico
5. se emite diagnóstico
6. se decide intervención
7. se usan o solicitan repuestos si aplica
8. se repara o se deriva a tercero
9. se marca como listo
10. se notifica al cliente
11. se cobra
12. se entrega
13. se registra conformidad o postservicio si aplica

---

## 17. Flujo comercial secundario

El flujo comercial más simple debe ser este:

1. cliente consulta accesorio
2. se busca producto
3. se agrega a venta
4. se cobra
5. se entrega

### Variante útil
Puede existir venta mixta:
- cobro de reparación
- más accesorio complementario

---

## 18. Estados conceptuales que conviene fijar

## Estados del caso técnico
- Ingresado
- En diagnóstico
- Pendiente de aprobación
- En reparación
- Esperando repuesto
- Enviado a tercero
- Listo para entregar
- Entregado
- Cancelado
- Requiere revisión

## Estados del diagnóstico
- Pendiente
- Confirmado
- Observado
- No reparable
- Requiere aprobación

## Estados del repuesto
- Disponible
- Reservado
- Usado
- Pendiente
- Solicitado

## Estados de la entrega
- Pendiente
- Lista
- Entregada
- No retirada

## Estados de la venta
- Borrador
- Cobrada
- Parcial
- Cerrada
- Anulada

## Estados de notificación
- Pendiente
- Enviada
- Leída
- Sin respuesta
- Atendida
- Cerrada

---

## 19. Subdominios naturales del negocio

A nivel conceptual, el negocio puede dividirse en estos subdominios:

### Subdominio técnico
- recepción
- diagnóstico
- reparación
- repuestos
- envíos externos
- entrega técnica

### Subdominio comercial
- accesorios
- venta rápida
- caja
- clientes

### Subdominio de soporte operativo
- notificaciones
- reportes
- usuarios
- configuración
- proveedores y compras, si luego se amplía

---

## 20. Qué hace único a este negocio frente a otros demos

La diferencia no está en vender productos solamente, sino en que el sistema muestra:

- orden sobre equipos recibidos
- historia del trabajo técnico
- estados claros
- uso de repuestos
- seguimiento de entrega
- capacidad de mezclar servicio técnico y venta

Ese es el corazón conceptual del producto.

---

## 21. Módulos conceptuales oficiales sugeridos

Mapa conceptual preliminar:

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
- Proveedores y compras, como extensión futura

---

## 22. Módulos prioritarios para demo comercial

No hace falta mostrar todos primero.

Los más fuertes para una primera demostración serían:
- Inicio
- Recepción técnica
- Diagnóstico
- Reparaciones
- Entrega
- Venta rápida
- Repuestos
- Caja
- Notificaciones

---

## 23. Tensión principal que el sistema resuelve

La tensión principal del negocio es esta:

**el local mezcla trabajo técnico, seguimiento informal y venta rápida, pero hoy probablemente gran parte del control vive en chats, memoria y conversaciones verbales.**

La función del sistema es convertir eso en un flujo visible y ordenado.

---

## 24. Decisión escrita en piedra

El dominio de AppDemo debe modelarse así:

**negocio híbrido de servicio técnico con soporte comercial de accesorios, donde el flujo técnico es el eje estructural del sistema y la venta rápida funciona como capa complementaria de operación.**

---

## 25. Cierre

Este documento define el terreno conceptual sobre el que se construirá todo lo demás.

Antes de hablar de JavaFX, tablas, sidebars o paginación, este documento deja claro qué es el negocio, cuáles son sus piezas reales y qué historia debe contar la aplicación cuando se convierta en demo.

