# AppDemo · Documento transversal 07

# Restricciones técnicas de autocontención

## 1. Propósito

Este documento fija las restricciones técnicas oficiales del demo AppDemo para proteger su naturaleza autocontenida, simple y fácil de distribuir.

No busca optimizar sofisticación. Busca proteger la facilidad de implementación, la facilidad de empaquetado y la claridad arquitectónica del demo.

---

## 2. Decisión principal escrita en piedra

**AppDemo Demo Desktop debe construirse como una aplicación JavaFX autocontenida, con la menor cantidad posible de librerías adicionales y sin depender de servicios de terceros para funcionar.**

---

## 3. Restricción sobre servicios externos

El demo no debe depender de:
- backend remoto
- API externa
- base de datos remota
- autenticación externa
- integración real con WhatsApp
- integración real con correo
- integración real con pasarelas de pago
- sincronización en la nube
- servicios SaaS de soporte al demo

### Regla de oro
El demo debe poder abrirse, recorrerse, probarse y cerrarse completamente en una sola máquina, sin internet y sin infraestructura externa.

---

## 4. Restricción sobre persistencia

El demo no debe usar:
- H2
- SQLite
- PostgreSQL
- archivos JSON
- archivos CSV
- archivos TXT de datos
- serialización a disco
- mecanismos de persistencia intermedia

### Decisión oficial
**Toda la data del demo vive únicamente en memoria.**

---

## 5. Restricción sobre seeds

Los seeds deben existir directamente en código Java.

### Forma oficial permitida
- objetos construidos manualmente
- listas en memoria
- `ArrayList`
- colecciones Java equivalentes
- factories Java que retornan listas en memoria

### Forma no permitida para esta versión
- seeds cargados desde archivo
- seeds desde JSON
- seeds desde base de datos
- seeds generados por un servicio externo

### Filosofía correcta
Los datos del demo deben ser extremadamente simples de leer, modificar y resetear.

---

## 6. Nivel de complejidad permitido en seeds

Los seeds pueden ser:

### Tipo 1. Seeds bonitos y fijos
Datos escritos a mano para que el demo se vea convincente.

### Tipo 2. Seeds de volumen controlado
Datos generados en Java para poblar tablas, activar paginación y simular volumen.

### Regla importante
Aunque exista generación de volumen, el resultado final debe seguir siendo una colección en memoria sencilla, no una infraestructura compleja.

---

## 7. Restricción sobre librerías

La meta es usar la menor cantidad posible de librerías adicionales.

## Base aceptada
- Java
- JavaFX
- Maven para build y empaquetado del proyecto, si se usa como herramienta de construcción

## Criterio para aceptar una librería nueva
Solo se acepta si cumple simultáneamente estas condiciones:

1. resuelve una necesidad real del demo
2. evita mucho trabajo repetitivo
3. no agrega dependencia externa en tiempo de ejecución
4. no rompe la naturaleza autocontenida del sistema
5. no complica innecesariamente el árbol del proyecto

## Regla práctica
Si algo puede resolverse con Java estándar y JavaFX sin dolor excesivo, debe resolverse así.

---

## 8. Restricción sobre arquitectura interna

La arquitectura debe seguir siendo mínima.

### Permitido
- shell global
- store demo en memoria
- fachada por módulo
- MVC por módulo
- paginación compartida
- filtros compartidos
- componentes UI mínimos reutilizables

### No deseado
- capas empresariales excesivas
- frameworks adicionales innecesarios
- sobreabstracción
- patrones pesados solo por verse “profesionales”

---

## 9. Forma oficial del store demo

El store demo debe comportarse como un contenedor de listas vivas en memoria.

### Ejemplo conceptual
- lista de clientes
- lista de equipos recibidos
- lista de casos técnicos
- lista de ventas
- lista de repuestos
- lista de notificaciones

### Regla de implementación
El store debe ser simple, explícito y fácil de resetear.

---

## 10. Reset del demo

Como no existe persistencia, el reset del demo debe ser trivial.

### Idea oficial
Resetear el demo significa reconstruir en memoria todas las listas oficiales a partir de seeds escritos en código Java.

### Beneficio
- limpieza rápida
- reinstalación simple
- pruebas repetibles
- menos riesgo en demostraciones

---

## 11. Beneficio comercial de esta restricción

Estas restricciones no solo son técnicas. También ayudan a la estrategia comercial.

Porque permiten decir con honestidad que el demo:
- es autocontenido
- no depende de servidores
- se instala fácil
- se desinstala fácil
- no compromete infraestructura del cliente
- no necesita internet para mostrarse

---

## 12. Qué sí puede existir más adelante

Estas restricciones aplican al demo actual.

En una versión futura real sí podrían considerarse:
- persistencia
- backend
- APIs
- integraciones
- mensajería real
- sincronización

Pero nada de eso debe contaminar la fase actual del blueprint demostrable.

---

## 13. Decisión final escrita en piedra

**AppDemo Demo Desktop se construirá con JavaFX, con datos sembrados directamente en código Java y sostenidos en memoria mediante listas simples, minimizando librerías adicionales y eliminando dependencia de servicios de terceros.**

---

## 14. Cierre

Este documento existe para proteger el carácter real del demo: una aplicación desktop autocontenida, simple por dentro, convincente por fuera y lo bastante estable como para ser mostrada, instalada y entendida sin infraestructura adicional.

