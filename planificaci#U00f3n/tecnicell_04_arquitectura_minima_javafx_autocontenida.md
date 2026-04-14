# AppDemo · Documento transversal 04

# Arquitectura mínima JavaFX autocontenida

## 1. Propósito

Este documento fija la arquitectura mínima que sostendrá la demo desktop de AppDemo.

La meta no es construir el producto final. La meta es permitir una implementación modular, completamente en memoria, repetible y estable, sin que una IA ni el desarrollador colapsen por exceso de contexto.

---

## 2. Decisión base

La arquitectura oficial será:

**feature-first + MVC por módulo + fachada por módulo + store global demo en memoria + utilidades compartidas de paginación, filtros, ordenamiento y navegación**

---

## 3. Restricciones escritas en piedra

No habrá:
- base de datos
- H2
- JSON
- archivos externos de datos
- backend
- API
- persistencia real

Toda la data vive en memoria.

---

## 4. Piezas mínimas de la arquitectura

## Shell global
Debe sostener:
- arranque JavaFX
- layout principal
- sidebar
- navegación entre módulos
- tema visual
- contexto de sesión demo

## Store global demo
Debe sostener listas vivas en memoria con los datos del demo.

## Fachada por módulo
Debe consultar el store, filtrar, ordenar, paginar y transformar a modelos visuales.

## MVC local por módulo
Cada módulo debe tener:
- controller
- facade
- filters
- row model
- summary model
- fxml principal

---

## 5. Store global demo

El proyecto debe tener un `DemoStore` que contenga listas vivas como:
- clientes
- equipos recibidos
- casos técnicos
- diagnósticos
- reparaciones
- repuestos
- productos accesorios
- ventas
- cobros
- notificaciones
- usuarios
- sucursales si aplica

La idea es que todo lo visible en la demo salga de allí.

---

## 6. Seeds

Los seeds deben vivir únicamente en Java.

### Forma correcta
- `ClienteSeedFactory`
- `EquipoSeedFactory`
- `CasoTecnicoSeedFactory`
- `RepuestoSeedFactory`
- `ProductoAccesorioSeedFactory`
- `VentaSeedFactory`
- `CobroSeedFactory`
- `NotificacionSeedFactory`

### Regla importante
Nunca sembrar datos directamente en controladores ni en FXML.

---

## 7. Fachada por módulo

Cada módulo debe tener una fachada.

### Responsabilidades
- consultar listas del `DemoStore`
- aplicar filtros
- aplicar ordenamiento
- aplicar paginación
- construir `RowModel`
- construir `SummaryModel`
- construir KPI cuando el módulo lo necesite

### Regla importante
El controller no debe filtrar ni paginar por su cuenta.

---

## 8. Paginación, filtros y ordenamiento

Toda tabla grande debe tener:
- búsqueda
- filtros
- ordenamiento
- paginación
- resumen de resultados visibles

### Infraestructura mínima compartida
- `PageRequest`
- `PageResult`
- `SortSpec`
- `PaginationHelper`
- `FilterSupport`

### Flujo oficial
1. se toma lista desde store
2. se filtra
3. se ordena
4. se pagina
5. se transforma a modelo visual
6. se devuelve el resultado

---

## 9. Contrato mínimo repetible por módulo

Cada módulo debe parecerse estructuralmente a los demás.

Ejemplo canónico:
- `RecepcionTecnicaController`
- `RecepcionTecnicaFacade`
- `RecepcionTecnicaFilters`
- `RecepcionTecnicaRowModel`
- `RecepcionTecnicaSummaryModel`
- `RecepcionTecnicaView.fxml`

La repetición estructural es deliberada.

---

## 10. Componentes UI compartidos mínimos

El sistema debe tener pocos componentes compartidos, pero bien definidos.

### Permitidos
- barra de filtros
- barra de paginación
- panel derecho de resumen
- badge de estado
- tarjeta KPI
- empty state

### No permitidos todavía
- librería enorme de componentes
- componentes exóticos
- abstracciones visuales innecesarias

---

## 11. Reset del demo

Debe existir la idea de **resetear demo**.

Como todo vive en memoria, conviene poder reconstruir el store desde cero.

Eso protege el demo para:
- reuniones
- pruebas
- reinstalación
- demostraciones repetidas

---

## 12. Qué no debe hacer un controller

Un controller no debe:
- construir seeds
- filtrar listas grandes
- ordenar listas complejas
- paginar manualmente
- conocer demasiadas entidades del sistema
- mezclar navegación global con lógica local

---

## 13. Qué sí debe hacer un controller

Un controller sí debe:
- leer filtros y búsqueda
- reaccionar a botones
- pedir resultados a la fachada
- actualizar tabla
- actualizar panel derecho
- actualizar paginación visible

---

## 14. Entidades compartidas mínimas sugeridas

A nivel de dominio compartido, conviene partir con:
- Cliente
- Usuario
- Sucursal
- ProductoAccesorio
- Repuesto
- Venta
- Cobro
- Notificacion
- CasoTecnico
- TrabajoTecnico

---

## 15. Orden sugerido de implementación

1. shell base
2. store demo y seeds
3. paginación y filtros compartidos
4. componentes UI base
5. módulo patrón
6. módulos principales
7. módulos extendidos

---

## 16. Módulo patrón recomendado

El primer módulo patrón debería ser:

**Recepción técnica**

Porque enseña casi toda la lógica del negocio:
- cliente
- equipo
- caso técnico
- estados
- tabla
- filtros
- panel derecho
- paginación

---

## 17. Decisión escrita en piedra

La demo de AppDemo debe implementarse como una app JavaFX autocontenida, totalmente en memoria, con estructura repetible por módulo y soporte compartido mínimo para navegación, filtros, ordenamiento, paginación y seeds.

---

## 18. Cierre

La arquitectura correcta para AppDemo no es la más sofisticada. Es la más estable para construir una fachada convincente, sin persistencia real, sin contexto excesivo y sin perder control del proyecto.

