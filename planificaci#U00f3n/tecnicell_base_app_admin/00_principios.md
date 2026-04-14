# Principios Base AppDemo

## Proposito

Este bloque documental fija las decisiones base para construir AppDemo como una app desktop JavaFX autocontenida, estable y reusable como referencia parcial para otros proyectos administrativos.

No reemplaza la documentacion oficial del blueprint. La complementa y la aterriza en reglas de arquitectura, UX/UI y ejecucion.

## Fuentes Mandatorias

El orden de autoridad para tomar decisiones es este:

1. Documentacion oficial principal del blueprint
2. Este bloque documental base
3. Proyecto de referencia `C:\Users\MARCOS MOREIRA\Downloads\optica\blueprint\desktop`

El proyecto de Optica solo puede usarse para copiar o adaptar piezas transversales, nunca para contradecir el blueprint de AppDemo.

## Premisas Del Producto

- Es una app `desktop JavaFX`.
- Es un demo autocontenido.
- No usa backend.
- No usa API.
- No usa base de datos.
- No usa persistencia externa.
- La data vive en memoria con seeds en Java.
- El eje del producto es servicio tecnico.
- Venta rapida, accesorios y capa comercial existen, pero no desplazan el flujo tecnico principal.

## Objetivos De Construccion

- Tener una base estable y repetible.
- Reducir boilerplate sin caer en sobrearquitectura.
- Mantener el codigo legible para humanos e IA.
- Permitir que partes del proyecto se puedan copiar luego a otros sistemas desktop administrativos.
- Preservar una UX sobria, actual y operativa.

## Restricciones No Negociables

- Toda la arquitectura debe respetar el caracter demo-autocontenido.
- No se debe introducir infraestructura externa para resolver problemas del demo.
- No se debe construir un framework generico grande antes de validar el flujo base.
- No se debe dejar que el proyecto de referencia imponga dominio, naming o flujos de negocio equivocados.
- No se deben usar patrones de diseno por adorno.

## Filosofia De Ingenieria

- La mejor solucion es la mas pequena que resuelve bien.
- Composicion sobre herencia.
- Abstraer solo lo que se repita de forma real.
- Si algo aun no se repite, mantenerlo concreto.
- Los modulos deben parecer mini programas consistentes dentro de un mismo sistema.
- La base reusable debe ser neutral, no atada a AppDemo ni a Optica.

## Stack Tecnico

- JDK: `Eclipse Temurin 21`
- Java target: `21`
- JavaFX: `21.x`
- Build: `Maven`
- IDE principal: `Eclipse`
- Encoding: `UTF-8`

## Onboarding Tecnico Minimo

1. Instalar `Eclipse Temurin 21`
2. Configurar `JAVA_HOME`
3. Verificar que Eclipse use el mismo JDK
4. Importar como `Existing Maven Project`
5. Ejecutar la app desde Maven o desde Eclipse con la misma configuracion base

## Terminologia Oficial

La terminologia tecnica y funcional oficial de esta base debe vivir centralizada en:

- `06_glosario.md`

Si un termino genera duda, ese glosario manda por encima del uso coloquial dentro del equipo.

## Politica De Construccion De Vistas

- El shell raiz se mantiene en `FXML`.
- Los workspaces complejos de modulos y submodulos se implementan principalmente en Java programatico.
- `FXML` se reserva para shell, piezas muy estaticas o componentes realmente estables.
- No se deben construir modulos grandes basados en cientos de `fx:id`.
- La macroestructura de los modulos debe montarse sobre componentes `App*`, no inventarse modulo por modulo.

## Principios De UX/UI

- Desktop-first real
- Estructura estable por modulo
- Color para informar, no para decorar
- Contexto persistente del caso cuando aplique
- Filtros visibles y reseteables
- Tabla como herramienta principal de trabajo
- Minimizar modales
- Priorizar panel lateral, split view y resumen persistente
- No construir pantallas baratas ni arcaicas

## Regla Sobre Reutilizacion

Estas piezas si deben tender a ser neutrales y copiables:

- shell
- navegacion
- contexto demo
- store demo
- reset demo
- query helpers
- design system `App*`
- componentes base del workbench administrativo

Estas piezas no deben entrar al nucleo reusable:

- entidades de AppDemo
- catalogos y seeds especificos
- modulos concretos
- branding
- textos y reglas del dominio

## Patrones Aprobados

- MVC ligero por modulo
- Facade por modulo
- Builder en componentes compuestos
- Factories y helpers pequenos
- Descriptor/configuration pattern
- Value objects para filtros, paginacion, badges y summaries

## Patrones Rechazados Para Esta Etapa

- Prototype para nodos JavaFX
- base controllers pesados
- DI framework
- event bus global
- CQRS
- arquitectura hexagonal
- factories abstractas por todo

## Escrito En Piedra

Estas decisiones quedan cerradas para la base del proyecto salvo conflicto fuerte con la documentacion oficial del blueprint:

- `ModuleRegistry` se usa para metadata estatica.
- `ModuleFactoryRegistry` se usa para crear modulos reales.
- `ModuleNavigator` navega y coordina ciclo de vida; no debe fabricar vistas de negocio de forma improvisada.
- `AppModuleScaffold` es la estructura oficial de modulo.
- El estado se divide entre `ShellState` y `ModuleStateRegistry`.
- La politica oficial es preservar estado, no cachear nodos JavaFX como estrategia principal.
- Todo modulo real entra a la app mediante `ModuleContext` y contrato de modulo.
- Todo submodulo o area de trabajo real entra mediante un contrato tipo `WorkspaceView`.
- El reset demo reinicia datos y estado visual-operativo.
- Ningun modulo real debe saltarse la capa transversal del shell y del workbench.

## Regla Final

AppDemo debe construirse como una app concreta con una base reusable bien pensada, no como un framework generico que luego trate de hospedar cualquier cosa.
