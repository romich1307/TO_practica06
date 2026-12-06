# Explicación de los ejercicios

## Ejercicio 1 · MVC

**Problema y objetivo.** Un equipo necesita saber quién se encarga de cada tarea y para cuándo debe entregarla. El objetivo es gestionar esa información separando las reglas de negocio de la interacción gráfica.

**Diseño e implementación.** `Tarea` es un registro inmutable con los datos y sus validaciones. `Prioridad` y `Estado` definen las opciones disponibles. `GestorTareas` administra el `ArrayList`, asigna el ID y la fecha de creación, y reemplaza el registro al modificarlo. `VistaTareas` presenta el formulario, la tabla y los mensajes. `ControladorTareas` responde a los botones y conecta la vista al gestor. `Estilo` configura la presentación y `Main` abre la ventana en el hilo de eventos de Swing.

**Funcionamiento y patrón.** Al registrar, el controlador lee el formulario, interpreta la fecha y solicita al modelo crear la tarea. El modelo valida el título, el responsable y la fecha de entrega. Si la operación se completa, el controlador refresca la tabla. Consultar carga el registro por ID, modificar conserva la fecha de creación y eliminar solicita confirmación.

**Ventaja y conclusión.** El gestor se prueba sin Swing. Los cambios de presentación quedan en la vista, mientras que las reglas de una tarea se mantienen en el modelo.

[Diagrama de clases](diagramas/Ejercicio1-MVC.puml)

## Ejercicio 2 · Parte A.1 · Observer

**Problema y objetivo.** Un cambio de estado interesa a distintas secciones de la interfaz. El objetivo es distribuir el mismo cambio a varios receptores que puedan suscribirse de forma independiente.

**Diseño e implementación.** `Sujeto` define las operaciones de suscripción y `TareaObservable` mantiene el estado y los observadores. `Cambio` agrupa la tarea, el estado anterior, el nuevo y el momento. `ObservadorNotificaciones` genera un mensaje, `ObservadorHistorial` conserva el evento y `ObservadorEstadisticas` cuenta los cambios recibidos y recuerda si el último dejó la tarea completada. `Main` conecta los controles al sujeto y muestra los resultados con ayuda de `Estilo`.

**Funcionamiento y patrón.** `cambiarEstado` compara el valor recibido con el actual. Si difieren, cambia el estado y notifica por la interfaz `Observador`. Desmarcar una casilla quita a ese observador de la lista. La actividad anterior permanece visible y el panel desuscrito deja de recibir nuevos cambios.

**Ventaja y conclusión.** El sujeto conoce un contrato común. Una nueva reacción se incorpora mediante una implementación de ese contrato y su suscripción.

[Diagrama de clases](diagramas/Ejercicio2-A1-Observer.puml)

## Ejercicio 2 · Parte A.2 · Strategy

**Problema y objetivo.** El equipo consulta la misma lista con diferentes criterios. El objetivo es intercambiar el criterio activo durante la ejecución.

**Diseño e implementación.** `EstrategiaOrdenamiento` extiende `Comparator<Tarea>`. `OrdenarPorPrioridad`, `OrdenarPorFechaEntrega` y `OrdenarPorFechaCreacion` declaran sus comparadores y desempatan por ID ascendente. `OrganizadorTareas` mantiene la estrategia activa y ordena una copia de la lista. `Main` prepara los ejemplos, conecta el botón y muestra el criterio aplicado. `Estilo` configura la tabla.

**Funcionamiento y patrón.** Al pulsar **Ordenar**, la estrategia del selector pasa al contexto. Al ordenar, el contexto delega las comparaciones a esa instancia. El criterio de prioridad usa el orden Alta, Media, Baja, y los dos de fechas usan orden cronológico ascendente. Con los datos iniciales, los primeros IDs son respectivamente 3, 2 y 1.

**Ventaja y conclusión.** Cada criterio se puede revisar por separado y el código del contexto se mantiene al incorporar otro comparador.

[Diagrama de clases](diagramas/Ejercicio2-A2-Strategy.puml)

## Ejercicio 2 · Parte A.3 · Command

**Problema y objetivo.** Los botones solicitan distintas operaciones que deben ejecutarse y registrarse de forma uniforme. El objetivo es representar cada solicitud y sus datos como un objeto.

**Diseño e implementación.** `Comando` declara `ejecutar()`. `CrearTareaComando`, `ModificarTareaComando`, `EliminarTareaComando` y `CompletarTareaComando` conservan los datos de su solicitud y la referencia al receptor. `GestorTareas` es el receptor que valida y cambia las tareas. `EjecutorComandos` invoca el contrato y conserva los resultados correctos. `ControladorTareas` construye los comandos a partir de la selección y el formulario. `VistaTareas` presenta la colección y el registro de ejecuciones.

**Funcionamiento y patrón.** Al pulsar **Completar**, el controlador construye un comando con el ID seleccionado. El ejecutor lo llama y el comando solicita al gestor cambiar el estado a completada. Si el gestor valida la operación, el comando devuelve un texto con el ID y el título. Tras ese retorno, la interfaz actualiza la tabla y el registro.

**Ventaja y conclusión.** Invocar y registrar un comando requiere el mismo flujo para cada operación. Los datos y la llamada del receptor quedan en el comando concreto.

[Diagrama de clases](diagramas/Ejercicio2-A3-Command.puml)

## Ejercicio 2 · Parte B · Integración

**Problema y objetivo.** Cada operación debe reflejarse inmediatamente en la tabla ordenada y en el seguimiento del equipo. El objetivo es que Command, Observer y Strategy colaboren en un solo flujo.

**Diseño e implementación.** La vista muestra la tabla, el formulario, el criterio y los paneles de seguimiento. `ControladorTareas` registra los tres observadores en `GestorTareas` y mantiene un `OrganizadorTareas` para toda la sesión. Los comandos de registro, modificación, eliminación y cambio de estado pasan por `EjecutorComandos`. El gestor publica un `Evento` con los datos de la tarea, la operación, el momento y una instantánea de las tareas. Los observadores guardan avisos y actividades o recalculan los cuatro conteos.

**Funcionamiento y patrón.** Seleccionar **Fecha de entrega** activa el criterio en el contexto. Si se registra una tarea válida, el controlador envía `CrearTareaComando` al invocador. El comando llama al gestor, el gestor guarda la tarea y publica el evento. Al volver al controlador, los observadores ya actualizaron los datos que se muestran. La tabla se reconstruye con el mismo criterio. Al modificar se conservan el ID, la creación y el estado. El botón **Cambiar estado** tiene su propio comando. Al iniciar, los seis ejemplos también generan eventos de registro, lo que inicializa los conteos.

**Ventaja y conclusión.** Una misma operación deja la colección, los registros y los conteos sincronizados. Las validaciones se ejecutan antes de publicar, y cambiar el criterio de consulta se puede hacer en cualquier momento.

[Diagrama de clases](diagramas/Ejercicio2-B-Integracion.puml)
