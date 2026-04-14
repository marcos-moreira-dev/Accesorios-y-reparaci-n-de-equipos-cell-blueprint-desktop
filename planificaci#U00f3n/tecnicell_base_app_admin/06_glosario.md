# Glosario Tecnico Y Funcional

## Objetivo

Centralizar la terminologia tecnica y funcional usada por la base reusable de AppDemo.

Regla:

- este glosario manda sobre usos coloquiales o mezclas de terminos en conversaciones sueltas
- cuando un termino tenga equivalente en espanol, se debe preferir en documentacion funcional
- algunos terminos se conservan en ingles porque describen mejor una pieza tecnica concreta del sistema

## 1. Shell Y Navegacion

- `Shell`: equivalente recomendado `contenedor principal`; categoria `tecnico`; visible en UI `no`; definicion: estructura raiz de la app que contiene sidebar, topbar, host central y barra de estado.
- `Topbar`: equivalente recomendado `barra superior`; categoria `UI`; visible en UI `si`; definicion: franja superior global con titulo, contexto, sucursal, usuario y acciones globales.
- `Sidebar`: equivalente recomendado `barra lateral`; categoria `UI`; visible en UI `si`; definicion: navegacion principal persistente de la app.
- `Status bar`: equivalente recomendado `barra de estado`; categoria `UI`; visible en UI `si`; definicion: franja inferior con mensajes operativos, modo demo o estado tecnico.
- `Workspace host`: equivalente recomendado `contenedor del area de trabajo`; categoria `tecnico`; visible en UI `no`; definicion: zona donde se monta la vista activa del modulo.
- `Host`: equivalente recomendado `contenedor`; categoria `tecnico`; visible en UI `no`; definicion: nodo que aloja contenido dinamico.
- `Root node`: equivalente recomendado `nodo raiz`; categoria `tecnico`; visible en UI `no`; definicion: nodo principal de una vista o componente.
- `Mount`: equivalente recomendado `montar`; categoria `tecnico`; visible en UI `no`; definicion: insertar una vista en un host.
- `Unmount`: equivalente recomendado `desmontar`; categoria `tecnico`; visible en UI `no`; definicion: retirar una vista activa del host.
- `Navigation`: equivalente recomendado `navegacion`; categoria `tecnico/UI`; visible en UI `parcial`; definicion: cambio entre modulos, submodulos o vistas.
- `ModuleNavigator`: equivalente recomendado `navegador de modulos`; categoria `tecnico`; visible en UI `no`; definicion: servicio que coordina el cambio entre modulos.
- `ModuleRegistry`: equivalente recomendado `registro de modulos`; categoria `tecnico`; visible en UI `no`; definicion: catalogo estatico de modulos disponibles y su metadata.
- `ModuleFactoryRegistry`: equivalente recomendado `registro de fabricas de modulos`; categoria `tecnico`; visible en UI `no`; definicion: punto central que crea instancias reales de modulos.
- `ModuleDescriptor`: equivalente recomendado `descriptor de modulo`; categoria `tecnico`; visible en UI `no`; definicion: metadata fija del modulo, como id, titulo, grupo y descripcion.
- `SubmoduleDescriptor`: equivalente recomendado `descriptor de submodulo`; categoria `tecnico`; visible en UI `no`; definicion: metadata fija de un submodulo interno.
- `Active module`: equivalente recomendado `modulo activo`; categoria `tecnico/UI`; visible en UI `si`; definicion: modulo actualmente visible.
- `Active submodule`: equivalente recomendado `submodulo activo`; categoria `tecnico/UI`; visible en UI `si`; definicion: submodulo actualmente seleccionado dentro del modulo.
- `Global search`: equivalente recomendado `busqueda global`; categoria `UI`; visible en UI `si`; definicion: entrada transversal para localizar clientes, casos, ventas o referencias.

## 2. Modulos, Submodulos Y Workspaces

- `Module`: equivalente recomendado `modulo`; categoria `tecnico/funcional`; visible en UI `si`; definicion: unidad funcional principal del sistema, por ejemplo Recepcion o Caja.
- `Submodule`: equivalente recomendado `submodulo`; categoria `tecnico/funcional`; visible en UI `si`; definicion: subarea estable dentro de un modulo.
- `Workspace`: equivalente recomendado `area de trabajo`; categoria `tecnico/funcional`; visible en UI `si`; definicion: region operativa principal donde ocurre el trabajo real.
- `WorkspaceView`: equivalente recomendado `contrato de area de trabajo`; categoria `tecnico`; visible en UI `no`; definicion: interfaz o acuerdo tecnico que define que aporta un workspace.
- `Workbench`: equivalente recomendado `entorno de trabajo`; categoria `tecnico`; visible en UI `no`; definicion: conjunto de shell, scaffold y herramientas transversales para operar modulos.
- `Scaffold`: equivalente recomendado `estructura base`; categoria `tecnico`; visible en UI `parcial`; definicion: armazon fijo de un modulo o pantalla.
- `AppModuleScaffold`: equivalente recomendado `estructura base de modulo`; categoria `tecnico`; visible en UI `si`; definicion: componente oficial que organiza header, filtros, submodulos, contenido, summary y footer.
- `Slot`: equivalente recomendado `hueco reservado`; categoria `tecnico`; visible en UI `no`; definicion: espacio previsto dentro de una estructura para insertar una pieza concreta.
- `Content slot`: equivalente recomendado `slot de contenido`; categoria `tecnico`; visible en UI `no`; definicion: hueco reservado para el workspace principal.
- `Summary slot`: equivalente recomendado `slot de resumen`; categoria `tecnico`; visible en UI `no`; definicion: hueco reservado para el panel lateral.
- `Filter slot`: equivalente recomendado `slot de filtros`; categoria `tecnico`; visible en UI `no`; definicion: hueco reservado para filtros visibles.
- `Footer slot`: equivalente recomendado `slot inferior`; categoria `tecnico`; visible en UI `no`; definicion: hueco reservado para paginacion, contadores o acciones finales.
- `AppModule`: equivalente recomendado `contrato de modulo`; categoria `tecnico`; visible en UI `no`; definicion: interfaz o clase base minima que representa un modulo real montable.
- `ModuleContext`: equivalente recomendado `contexto del modulo`; categoria `tecnico`; visible en UI `no`; definicion: dependencias compartidas que recibe un modulo, sin tocar directamente el shell.
- `ModuleAction`: equivalente recomendado `accion de modulo`; categoria `tecnico/UI`; visible en UI `si`; definicion: accion declarada por el modulo para aparecer en header o toolbar.
- `CRUD workspace`: equivalente recomendado `area de trabajo CRUD`; categoria `funcional`; visible en UI `parcial`; definicion: patron de alta, consulta, edicion y baja.
- `Dashboard workspace`: equivalente recomendado `area de tablero`; categoria `funcional`; visible en UI `parcial`; definicion: workspace orientado a KPIs, alertas y actividad.
- `Wizard workspace`: equivalente recomendado `area guiada por pasos`; categoria `funcional`; visible en UI `si`; definicion: workspace de flujo secuencial con pasos.
- `Master-detail`: equivalente recomendado `listado y detalle`; categoria `UX/UI`; visible en UI `si`; definicion: patron con listado a un lado y detalle contextual al otro.
- `Split view`: equivalente recomendado `vista partida`; categoria `UX/UI`; visible en UI `si`; definicion: pantalla dividida en dos regiones principales.

## 3. Orquestacion Y Estado

- `Orquestacion`: equivalente recomendado `coordinacion de app`; categoria `tecnico`; visible en UI `no`; definicion: forma en que shell, navegacion, estado y modulos trabajan juntos.
- `AppContext`: equivalente recomendado `contexto global`; categoria `tecnico`; visible en UI `no`; definicion: objeto raiz que agrupa servicios y estado compartido de la aplicacion.
- `AppState`: equivalente recomendado `estado global basico`; categoria `tecnico`; visible en UI `no`; definicion: estado principal de la app, como el modulo activo.
- `ShellState`: equivalente recomendado `estado del shell`; categoria `tecnico`; visible en UI `parcial`; definicion: estado visible del contenedor principal, por ejemplo titulo, busy state o mensaje global.
- `ModuleState`: equivalente recomendado `estado del modulo`; categoria `tecnico`; visible en UI `parcial`; definicion: estado persistente de cada modulo, como filtros, pagina, seleccion y submodulo activo.
- `ModuleStateRegistry`: equivalente recomendado `registro de estado de modulos`; categoria `tecnico`; visible en UI `no`; definicion: almacen central del estado transitorio por modulo.
- `SelectionState`: equivalente recomendado `estado de seleccion`; categoria `tecnico`; visible en UI `parcial`; definicion: item activo o caso seleccionado dentro de una bandeja o tabla.
- `Busy state`: equivalente recomendado `estado ocupado`; categoria `tecnico/UI`; visible en UI `si`; definicion: senal de que una parte del sistema esta cargando o procesando.
- `Lifecycle`: equivalente recomendado `ciclo de vida`; categoria `tecnico`; visible en UI `no`; definicion: eventos de entrada, salida y refresco de modulo o workspace.
- `onEnter`: equivalente recomendado `al entrar`; categoria `tecnico`; visible en UI `no`; definicion: logica que corre cuando un modulo o submodulo se activa.
- `onExit`: equivalente recomendado `al salir`; categoria `tecnico`; visible en UI `no`; definicion: logica que corre al abandonar un modulo o vista.
- `onRefresh`: equivalente recomendado `al refrescar`; categoria `tecnico`; visible en UI `no`; definicion: logica explicita de recarga.
- `Refresh`: equivalente recomendado `refresco`; categoria `tecnico/UI`; visible en UI `si`; definicion: actualizacion de contenido o estado visible.
- `NavigationService`: equivalente recomendado `servicio de navegacion`; categoria `tecnico`; visible en UI `no`; definicion: API transversal para cambiar modulos o submodulos.
- `StatusBarService`: equivalente recomendado `servicio de barra de estado`; categoria `tecnico`; visible en UI `no`; definicion: API transversal para publicar mensajes operativos.
- `DialogService`: equivalente recomendado `servicio de dialogos`; categoria `tecnico`; visible en UI `no`; definicion: API transversal para confirmaciones, avisos o errores.
- `DemoResetOrchestrator`: equivalente recomendado `orquestador de reset demo`; categoria `tecnico`; visible en UI `no`; definicion: coordina reinicio de datos y estado UI.
- `Cache`: equivalente recomendado `cache`; categoria `tecnico`; visible en UI `no`; definicion: memoria temporal reutilizable; en este proyecto no debe ser la base de la navegacion.
- `Preservar estado`: equivalente recomendado `preservar estado`; categoria `tecnico`; visible en UI `no`; definicion: guardar filtros, seleccion y pagina aunque la vista se reconstruya.
- `Preservar nodos`: equivalente recomendado `preservar arbol visual`; categoria `tecnico`; visible en UI `no`; definicion: reusar nodos JavaFX existentes; no es la politica principal del proyecto.

## 4. Datos Demo, Seeds Y Catalogos

- `DemoStore`: equivalente recomendado `almacen demo en memoria`; categoria `tecnico`; visible en UI `no`; definicion: memoria central del demo.
- `Seed`: equivalente recomendado `semilla`; categoria `tecnico`; visible en UI `no`; definicion: dato inicial precargado para el demo.
- `Seeded data`: equivalente recomendado `datos sembrados`; categoria `tecnico`; visible en UI `parcial`; definicion: conjunto de datos iniciales cargados al arrancar o resetear.
- `DemoDataInitializer`: equivalente recomendado `inicializador de demo`; categoria `tecnico`; visible en UI `no`; definicion: clase que carga seeds y deja el store listo.
- `DemoResetService`: equivalente recomendado `servicio de reset demo`; categoria `tecnico`; visible en UI `no`; definicion: resetea el store a su estado base.
- `Scenario`: equivalente recomendado `escenario demo`; categoria `tecnico/funcional`; visible en UI `no`; definicion: conjunto coherente de datos que cuenta una historia operativa.
- `Catalog`: equivalente recomendado `catalogo`; categoria `funcional`; visible en UI `parcial`; definicion: lista oficial de tipos, estados o valores controlados.
- `SeedRegistry`: equivalente recomendado `registro de seeds`; categoria `tecnico`; visible en UI `no`; definicion: catalogo interno de seeds o escenarios disponibles.
- `In-memory`: equivalente recomendado `en memoria`; categoria `tecnico`; visible en UI `no`; definicion: dato que vive en RAM y no se persiste externamente.
- `Reset demo`: equivalente recomendado `reinicio demo`; categoria `funcional/tecnico`; visible en UI `si`; definicion: volver el demo a un estado inicial conocido.
- `Reference data`: equivalente recomendado `datos de referencia`; categoria `funcional`; visible en UI `no`; definicion: catalogos y valores estables de apoyo.
- `RowModel`: equivalente recomendado `modelo de fila`; categoria `tecnico/UI`; visible en UI `no`; definicion: representacion visual de una entidad en una tabla.
- `SummaryModel`: equivalente recomendado `modelo de resumen`; categoria `tecnico/UI`; visible en UI `no`; definicion: representacion visual de informacion resumida para panel lateral.
- `View model`: equivalente recomendado `modelo de vista`; categoria `tecnico`; visible en UI `no`; definicion: dato transformado especificamente para UI.

## 5. Query, Filtros Y Tabla

- `PageRequest`: equivalente recomendado `solicitud de pagina`; categoria `tecnico`; visible en UI `no`; definicion: define pagina, tamano y orden solicitado.
- `PageResult`: equivalente recomendado `resultado paginado`; categoria `tecnico`; visible en UI `no`; definicion: devuelve items, total y metadatos de paginacion.
- `Pagination`: equivalente recomendado `paginacion`; categoria `UI/tecnico`; visible en UI `si`; definicion: division de un conjunto en paginas navegables.
- `SortSpec`: equivalente recomendado `especificacion de orden`; categoria `tecnico`; visible en UI `no`; definicion: campo y direccion de ordenamiento.
- `SortDirection`: equivalente recomendado `direccion de orden`; categoria `tecnico`; visible en UI `no`; definicion: ascendente o descendente.
- `FilterSupport`: equivalente recomendado `soporte de filtros`; categoria `tecnico`; visible en UI `no`; definicion: helpers comunes para aplicar filtros.
- `Quick filter`: equivalente recomendado `filtro rapido`; categoria `UI`; visible en UI `si`; definicion: filtro frecuente, visible y de acceso directo.
- `Filter strip`: equivalente recomendado `barra de filtros`; categoria `UI`; visible en UI `si`; definicion: zona donde viven los filtros visibles del workspace.
- `AppFilterStrip`: equivalente recomendado `barra de filtros App`; categoria `tecnico/UI`; visible en UI `si`; definicion: componente estandar de filtros visibles.
- `Pagination bar`: equivalente recomendado `barra de paginacion`; categoria `UI`; visible en UI `si`; definicion: zona con conteo, pagina actual y navegacion.
- `AppPaginationBar`: equivalente recomendado `barra de paginacion App`; categoria `tecnico/UI`; visible en UI `si`; definicion: componente transversal estandar para paginar.
- `TableView`: equivalente recomendado `tabla`; categoria `UI`; visible en UI `si`; definicion: componente principal para bandejas y listados.
- `Cell factory`: equivalente recomendado `fabrica de celdas`; categoria `tecnico`; visible en UI `no`; definicion: logica que define como se renderiza una celda.
- `Placeholder`: equivalente recomendado `vista temporal`; categoria `tecnico/UI`; visible en UI `si`; definicion: contenido transitorio mientras aun no existe una vista real.

## 6. UX/UI Operativa

- `Dashboard`: equivalente recomendado `tablero operativo`; categoria `UI`; visible en UI `si`; definicion: pantalla de inicio con KPIs, alertas y actividad.
- `KPI`: equivalente recomendado `indicador clave`; categoria `funcional/UI`; visible en UI `si`; definicion: metrica importante para operacion o gestion.
- `KPI card`: equivalente recomendado `tarjeta KPI`; categoria `UI`; visible en UI `si`; definicion: bloque visual compacto para una metrica clave.
- `AppKpiCard`: equivalente recomendado `tarjeta KPI App`; categoria `tecnico/UI`; visible en UI `si`; definicion: componente estandar de metrica.
- `Status badge`: equivalente recomendado `etiqueta de estado`; categoria `UI`; visible en UI `si`; definicion: pieza visual compacta para mostrar estado.
- `AppStatusBadge`: equivalente recomendado `etiqueta App de estado`; categoria `tecnico/UI`; visible en UI `si`; definicion: implementacion estandar de badge.
- `Chip`: equivalente recomendado `etiqueta compacta`; categoria `UI`; visible en UI `si`; definicion: etiqueta corta para clasificacion, contexto o filtro rapido.
- `Context bar`: equivalente recomendado `barra contextual`; categoria `UI`; visible en UI `si`; definicion: franja que resume el contexto principal del caso activo.
- `AppContextBar`: equivalente recomendado `barra contextual App`; categoria `tecnico/UI`; visible en UI `si`; definicion: componente estandar para ese contexto.
- `Summary panel`: equivalente recomendado `panel de resumen`; categoria `UI`; visible en UI `si`; definicion: lateral persistente con datos clave y acciones.
- `AppSummaryPanel`: equivalente recomendado `panel App de resumen`; categoria `tecnico/UI`; visible en UI `si`; definicion: componente transversal estandar de resumen.
- `Section card`: equivalente recomendado `tarjeta de seccion`; categoria `UI`; visible en UI `si`; definicion: agrupador visual sobrio para bloques de contenido.
- `AppSectionCard`: equivalente recomendado `tarjeta App de seccion`; categoria `tecnico/UI`; visible en UI `si`; definicion: implementacion estandar de bloque agrupado.
- `Empty state`: equivalente recomendado `estado vacio`; categoria `UI`; visible en UI `si`; definicion: mensaje operativo mostrado cuando no hay contenido.
- `AppEmptyState`: equivalente recomendado `estado vacio App`; categoria `tecnico/UI`; visible en UI `si`; definicion: componente estandar de vacio.
- `Wizard`: equivalente recomendado `flujo guiado`; categoria `UX/UI`; visible en UI `si`; definicion: proceso secuencial dividido en pasos.
- `Stepper`: equivalente recomendado `indicador de pasos`; categoria `UI`; visible en UI `si`; definicion: representacion visual del avance en un wizard.
- `Timeline`: equivalente recomendado `linea de tiempo`; categoria `UI`; visible en UI `si`; definicion: secuencia de hitos o eventos.
- `Aging bar`: equivalente recomendado `indicador de antiguedad`; categoria `UI`; visible en UI `si`; definicion: visualizacion compacta del tiempo transcurrido o retraso.
- `Heat indicator`: equivalente recomendado `indicador de criticidad`; categoria `UI`; visible en UI `si`; definicion: senal visual de riesgo, urgencia o saturacion.
- `Contextual detail`: equivalente recomendado `detalle contextual`; categoria `UI`; visible en UI `si`; definicion: informacion dependiente del item seleccionado.
- `Primary action`: equivalente recomendado `accion principal`; categoria `UI`; visible en UI `si`; definicion: accion mas importante de una pantalla o bloque.
- `Secondary action`: equivalente recomendado `accion secundaria`; categoria `UI`; visible en UI `si`; definicion: accion util, pero no dominante.
- `Inline validation`: equivalente recomendado `validacion en linea`; categoria `UI`; visible en UI `si`; definicion: validacion visible cerca del campo o paso.
- `Operative counter`: equivalente recomendado `contador operativo`; categoria `UI`; visible en UI `si`; definicion: conteo breve con utilidad real, como bloqueados o pendientes.

## 7. Patrones De Implementacion

- `MVC ligero`: equivalente recomendado `modelo-vista-controlador ligero`; categoria `tecnico`; visible en UI `no`; definicion: separacion simple entre vista, controlador y logica cercana.
- `Facade`: equivalente recomendado `fachada`; categoria `tecnico`; visible en UI `no`; definicion: capa que simplifica acceso a logica y datos para un modulo.
- `Builder`: equivalente recomendado `constructor fluido`; categoria `tecnico`; visible en UI `no`; definicion: patron para ensamblar componentes compuestos paso a paso.
- `Factory`: equivalente recomendado `fabrica`; categoria `tecnico`; visible en UI `no`; definicion: patron para crear objetos o vistas de forma centralizada.
- `Wrapper`: equivalente recomendado `envoltorio fino`; categoria `tecnico`; visible en UI `no`; definicion: clase ligera que envuelve un control base para aplicar estilo o reglas comunes.
- `Composition over inheritance`: equivalente recomendado `composicion sobre herencia`; categoria `tecnico`; visible en UI `no`; definicion: preferir ensamblar piezas a crear jerarquias rigidas.
- `Contract`: equivalente recomendado `contrato tecnico`; categoria `tecnico`; visible en UI `no`; definicion: interfaz o acuerdo minimo que una pieza debe cumplir.
- `Descriptor`: equivalente recomendado `descriptor`; categoria `tecnico`; visible en UI `no`; definicion: objeto de metadata declarativa.
- `Configuration pattern`: equivalente recomendado `patron de configuracion`; categoria `tecnico`; visible en UI `no`; definicion: uso de objetos descriptivos en vez de logica dura repartida.
- `Thin wrapper`: equivalente recomendado `wrapper fino`; categoria `tecnico`; visible en UI `no`; definicion: envoltorio sin logica pesada.
- `Bootstrap`: equivalente recomendado `base inicial`; categoria `tecnico`; visible en UI `no`; definicion: primera capa funcional minima del proyecto.
- `Reusable core`: equivalente recomendado `nucleo reusable`; categoria `tecnico`; visible en UI `no`; definicion: conjunto de piezas neutrales copiables a otros proyectos.
- `Business-specific`: equivalente recomendado `especifico del negocio`; categoria `tecnico`; visible en UI `no`; definicion: pieza atada al dominio AppDemo y no copiable tal cual.

## 8. JavaFX Y Construccion De Vistas

- `FXML`: equivalente recomendado `vista declarativa JavaFX`; categoria `tecnico`; visible en UI `no`; definicion: definicion XML de interfaz usada en piezas estructurales o estaticas.
- `Programmatic UI`: equivalente recomendado `UI programatica`; categoria `tecnico`; visible en UI `no`; definicion: interfaz armada en Java, recomendada para workspaces complejos.
- `Controller`: equivalente recomendado `controlador`; categoria `tecnico`; visible en UI `no`; definicion: clase que reacciona a la UI y coordina comportamiento cercano a la vista.
- `Node`: equivalente recomendado `nodo`; categoria `tecnico`; visible en UI `no`; definicion: unidad base visual en JavaFX.
- `Scene`: equivalente recomendado `escena`; categoria `tecnico`; visible en UI `no`; definicion: superficie visual principal cargada en la ventana.
- `Stage`: equivalente recomendado `ventana`; categoria `tecnico`; visible en UI `si`; definicion: contenedor nativo de la app JavaFX.
- `BorderPane`: equivalente recomendado `layout de bordes`; categoria `tecnico/UI`; visible en UI `no`; definicion: layout con top, left, center, right y bottom.
- `VBox`: equivalente recomendado `contenedor vertical`; categoria `tecnico/UI`; visible en UI `no`; definicion: layout vertical.
- `HBox`: equivalente recomendado `contenedor horizontal`; categoria `tecnico/UI`; visible en UI `no`; definicion: layout horizontal.
- `StackPane`: equivalente recomendado `contenedor apilado`; categoria `tecnico/UI`; visible en UI `no`; definicion: layout para superponer o reemplazar contenido.
- `SplitPane`: equivalente recomendado `panel dividido`; categoria `tecnico/UI`; visible en UI `si`; definicion: layout con areas redimensionables.
- `ScrollPane`: equivalente recomendado `contenedor scrollable`; categoria `tecnico/UI`; visible en UI `si`; definicion: contenedor con desplazamiento.
- `StyleClass`: equivalente recomendado `clase de estilo`; categoria `tecnico`; visible en UI `no`; definicion: nombre CSS aplicado a un nodo.
- `Theme`: equivalente recomendado `tema visual`; categoria `tecnico/UI`; visible en UI `parcial`; definicion: conjunto coherente de reglas visuales.
- `Tokens`: equivalente recomendado `tokens visuales`; categoria `tecnico/UI`; visible en UI `no`; definicion: variables base de color, spacing, tipografia y radios.

## 9. Terminos Recomendados Para Documentacion Funcional

Estos terminos se deben preferir cuando el documento apunte a producto, UX o negocio:

- `area de trabajo`
- `barra contextual`
- `panel de resumen`
- `flujo guiado`
- `indicador de pasos`
- `listado y detalle`
- `estado vacio`
- `tarjeta KPI`
- `filtros rapidos`
- `modulo`
- `submodulo`

## 10. Terminos Reservados Para Documentacion Tecnica

Estos terminos pueden usarse en documentacion tecnica, arquitectura o codigo, pero no conviene convertirlos en lenguaje funcional para usuario final:

- `ModuleFactoryRegistry`
- `ModuleStateRegistry`
- `AppModule`
- `WorkspaceView`
- `Lifecycle`
- `Builder`
- `Factory`
- `Wrapper`
- `Mount`
- `Unmount`
- `ShellState`

## Regla Final

La app puede usar terminos en ingles a nivel tecnico, pero la documentacion funcional y de UX debe preferir espanol claro cuando no se pierda precision.
