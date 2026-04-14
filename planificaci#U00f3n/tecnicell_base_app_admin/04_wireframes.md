# Wireframes Logicos

## Objetivo

Fijar wireframes logicos de referencia para el shell y los patrones principales de modulo antes de implementar.

## 1. Shell Principal

Nota: el menu lateral mostrado aqui es ilustrativo y no representa todavia el listado completo de modulos oficiales.

```text
┌──────────────────────────────────────────────────────────────────────────────────────────────┐
│ SIDEBAR                     │ TOPBAR                                                         │
│ ─ AppDemo                 │ [Sucursal: Centro ▼]   [Buscar]      [Demo]   [Usuario ▾]    │
│                             ├────────────────────────────────────────────────────────────────┤
│ Inicio                      │ Titulo / breadcrumb                                            │
│ Clientes                    ├────────────────────────────────────────────────────────────────┤
│ Recepcion tecnica           │                                                                │
│ Diagnostico                 │                     HOST CENTRAL                               │
│ Reparaciones                │                                                                │
│ Repuestos                   │                                                                │
│ Caja                        │                                                                │
│ Inventario                  │                                                                │
│ Reportes                    │                                                                │
│ Configuracion               │                                                                │
│                             ├────────────────────────────────────────────────────────────────┤
│                             │ Estado demo | Ultima accion | cola | avisos                   │
└──────────────────────────────────────────────────────────────────────────────────────────────┘
```

### Zonas

- sidebar para navegacion primaria
- topbar para contexto global
- host central para contenido del modulo
- barra inferior discreta para estado demo

### Jerarquia Visual

1. contenido del modulo
2. titulo y contexto global
3. navegacion
4. barra de estado

### Notas De Interaccion

- la navegacion lateral debe ser estable
- la sucursal activa debe ser visible
- el estado demo debe ser claro pero discreto
- la busqueda global debe abrir entidades clave

## 2. Inicio Operativo

```text
┌──────────────────────────────────────────────────────────────────────────────────────────────┐
│ Inicio operativo                                              [Hoy] [Semana] [Exportar]     │
├──────────────────────────────────────────────────────────────────────────────────────────────┤
│ KPI 1              │ KPI 2              │ KPI 3              │ KPI 4                        │
├──────────────────────────────────────────────────────────────────────────────────────────────┤
│ FLUJO DEL DIA                              │ ALERTAS / ATENCION                              │
├──────────────────────────────────────────────────────────────────────────────────────────────┤
│ COLA OPERATIVA                             │ ACTIVIDAD RECIENTE                              │
└──────────────────────────────────────────────────────────────────────────────────────────────┘
```

### Zonas

- encabezado con filtros de tiempo
- fila de KPI
- bloque medio de flujo y alertas
- bloque inferior de cola operativa y actividad reciente

### Proposito Operativo

- mostrar salud del negocio en segundos
- dar prioridad visual a excepciones reales
- servir como puerta de entrada a la operacion diaria

### Notas De Interaccion

- cada KPI debe abrir la vista filtrada relacionada
- las alertas deben ser accionables
- la actividad reciente debe poder abrir el registro fuente

## 3. Modulo Tipo Bandeja + Detalle

```text
┌──────────────────────────────────────────────────────────────────────────────────────────────┐
│ Modulo                                                                [Accion principal]     │
├───────────────────────────────┬──────────────────────────────────────────────────────────────┤
│ LISTADO / BANDEJA             │ DETALLE / RESUMEN                                            │
│ [Buscar] [Filtros]            │ Contexto del caso                                            │
│------------------------------ │------------------------------------------------------------- │
│ fila 1                        │ Estado / timeline / tabs cortas                             │
│ fila 2                        │ resumen tecnico/comercial                                   │
│ fila 3                        │ acciones                                                    │
├───────────────────────────────┴──────────────────────────────────────────────────────────────┤
│ paginacion / conteo / acciones rapidas                                                     │
└──────────────────────────────────────────────────────────────────────────────────────────────┘
```

### Zonas

- izquierda: bandeja principal
- derecha: contexto y resumen del seleccionado
- footer: paginacion y acciones rapidas

### Proposito Operativo

- resolver mucho trabajo desde una sola pantalla
- evitar abrir ventanas innecesarias
- mantener contexto fuerte del item seleccionado

### Notas De Interaccion

- flechas arriba/abajo recorren la bandeja
- doble clic abre vista ampliada si hace falta
- el detalle debe actualizarse de forma inmediata al cambiar seleccion

## 4. Modulo Tipo Wizard Tecnico

```text
┌──────────────────────────────────────────────────────────────────────────────────────────────┐
│ Flujo tecnico guiado                                                                        │
├──────────────────────────────────────────────────────────────────────────────────────────────┤
│ PASOS: 1 Cliente - 2 Equipo - 3 Falla - 4 Diagnostico inicial - 5 Costos - 6 Confirmar     │
├───────────────────────────────────────────────┬──────────────────────────────────────────────┤
│ FORMULARIO PRINCIPAL                          │ PANEL DE APOYO                               │
│ campos del paso                               │ resumen parcial                              │
│ validaciones                                  │ reglas y alertas                             │
├───────────────────────────────────────────────┴──────────────────────────────────────────────┤
│ [Cancelar] [Guardar borrador] [Anterior] [Siguiente] [Finalizar]                           │
└──────────────────────────────────────────────────────────────────────────────────────────────┘
```

### Zonas

- barra de pasos
- formulario principal
- panel lateral con resumen y reglas
- footer con navegacion y borrador

### Proposito Operativo

- guiar procesos con dependencia de datos
- reducir errores de carga
- sostener visibilidad del contexto mientras se avanza

### Notas De Interaccion

- validacion por paso
- `Guardar borrador` siempre visible
- resumen lateral siempre actualizado
- el paso final debe dejar claro el siguiente movimiento operativo

## Componentes UX Clave Recurrentes

- `context bar`
- `status chips`
- `heat indicators`
- `summary panel`
- `pagination bar`
- `filter strip`
- `stepper`
- `timeline corta`

## Regla Final

Estos wireframes no son diseno final pixel-perfect. Son el contrato visual-operativo base para mantener coherencia entre modulos.
