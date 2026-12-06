# Guía de exposición grupal

| Tiempo acumulado | Integrante | Demostración |
| --- | --- | --- |
| 0:00–2:00 | Paola | MVC |
| 2:00–4:00 | Romina | Observer |
| 4:00–6:00 | José | Strategy |
| 6:00–8:00 | León | Command |
| 8:00–10:00 | Paola | Integración |

Cada bloque reserva aproximadamente 1:30 para hablar y 0:30 para operar la aplicación y ceder el turno. Compilen antes de exponer y dejen las cinco ventanas abiertas mediante el menú, cada una desde su propia terminal. Tengan lista la fecha de hoy en formato `AAAA-MM-DD`. Las rutas y los fragmentos son material de apoyo.

## Paola · Ejercicio 1 · MVC · 2 minutos

**Guion hablado**

> Buenos días, profesor. Nuestro proyecto es el Sistema de Gestión y Seguimiento de Tareas Colaborativas. Lo planteamos para un equipo universitario que necesita revisar quién se encarga de cada actividad, qué prioridad tiene y cuándo debe entregarse. Empezamos con MVC para separar los datos, la presentación y la coordinación.
>
> En el modelo, una tarea guarda sus propios datos. El gestor mantiene una lista en memoria y asigna el ID y la fecha de creación en el registro. Cuando modificamos una tarea, el modelo valida los nuevos datos y conserva su identificación. Por ejemplo, si la entrega es anterior a la creación, el gestor rechaza la modificación y la tabla conserva los datos previos.
>
> La vista es la ventana. Recoge los datos de los campos, muestra la tabla y presenta los mensajes. El controlador recibe las acciones y decide qué operación pedirle al gestor. En Registrar, toma los campos, convierte la fecha y llama a crear. Después vuelve a cargar la tabla. Consultar usa el ID de la fila para recuperar la tarea y mostrar sus datos. Al eliminar, primero aparece una confirmación.
>
> Veamos cómo cambia la misma fila al pasar por las cuatro operaciones. Romina continuará con lo que ocurre cuando un cambio interesa a varios componentes.

**Archivos.** `Ejercicio1-MVC/src/mvc/modelo/GestorTareas.java`, `Ejercicio1-MVC/src/mvc/vista/VistaTareas.java` y `Ejercicio1-MVC/src/mvc/controlador/ControladorTareas.java`.

```java
gestor.crear(vista.titulo(), vista.descripcion(), vista.responsable(), vista.prioridad(), vista.estado(), fecha());
finalizar("Tarea registrada.");
```

**Demostración.** Prellenar «Revisar acta», Paola y fecha de hoy. Pulsar **Registrar**, seleccionar la nueva fila, pulsar **Consultar**, cambiar el responsable a Romina, pulsar **Modificar**, volver a seleccionar y confirmar **Eliminar**. La selección vuelve a empezar después de cada operación.

## Romina · Ejercicio 2, Parte A.1 · Observer · 2 minutos

**Guion hablado**

> En este ejercicio trabajamos con una tarea que cambia de estado. Ese cambio alimenta tres partes de la ventana. Queríamos que las tres reacciones nacieran del mismo cambio y que cada una se pudiera activar por separado. La clase TareaObservable es el sujeto y guarda las suscripciones. Las casillas de la ventana agregan o retiran las instancias de esa lista.
>
> Al pulsar Cambiar estado, la ventana envía el nuevo estado al sujeto. Si es distinto del actual, el sujeto crea un objeto Cambio con el estado anterior, el nuevo y el momento. Actualiza su estado y recorre la lista de observadores llamando a actualizar. Todos reciben el mismo objeto mediante la misma interfaz. La ventana lee los resultados después.
>
> Observen cómo cada clase usa esos datos. Notificaciones redacta un aviso. Historial conserva la transición con su hora. Estadísticas incrementa un contador e indica si el último estado recibido fue completada. Podemos quitar el observador de notificaciones y seguir viendo actividad en los otros dos. El aviso anterior se queda en pantalla para que podamos apreciar que no se añadió otro.
>
> Con esto vimos diferentes reacciones ante un evento. José mostrará cómo intercambiamos el criterio con el que se presenta una lista.

**Archivos.** `Ejercicio2/ParteA/01-Observer/src/observador/TareaObservable.java`, `Observador.java` y `ObservadorEstadisticas.java` en el mismo paquete.

```java
var cambio = new Cambio(titulo, estado, nuevo, LocalDateTime.now());
estado = nuevo;
notificar(cambio);
```

**Demostración.** Pasar de **Pendiente** a **En progreso** con las tres casillas marcadas. Desmarcar **Notificaciones** y pasar a **Completada**. Señalar el aviso anterior, las dos entradas del historial y el contador en 2.

## José · Ejercicio 2, Parte A.2 · Strategy · 2 minutos

**Guion hablado**

> El mismo equipo puede mirar la lista con tres preguntas distintas. ¿Qué tiene mayor prioridad? ¿Qué vence primero? ¿Qué tarea se creó hace más tiempo? Para responderlas usamos la misma tabla y cambiamos el comparador que aplica el contexto.
>
> La interfaz EstrategiaOrdenamiento permite comparar dos tareas. OrdenarPorPrioridad sigue el orden Alta, Media y Baja. OrdenarPorFechaEntrega pone primero el vencimiento más próximo. OrdenarPorFechaCreacion empieza con las tareas más antiguas. En cualquiera de los tres casos, si dos tareas tienen el mismo valor, aparece primero la que tiene el ID menor. Podemos comprobar ese desempate con la estrategia de entrega, mirando los IDs 2 y 5.
>
> OrganizadorTareas guarda la estrategia activa. Al pulsar Ordenar, la ventana le pasa el objeto seleccionado y pide ordenar la lista. El contexto crea una copia y la ordena con ese comparador. Así podemos ver tres resultados diferentes usando los mismos seis registros. La etiqueta inferior nos permite comprobar qué criterio quedó activo después de pulsar el botón.
>
> En esta demostración cambia el orden de la lista. León explicará ahora cómo representamos las acciones que sí cambian sus datos.

**Archivos.** `Ejercicio2/ParteA/02-Strategy/src/estrategia/OrganizadorTareas.java`, `EstrategiaOrdenamiento.java` y `OrdenarPorFechaEntrega.java` en el mismo paquete.

```java
var ordenadas = new ArrayList<>(tareas);
ordenadas.sort(estrategia);
return ordenadas;
```

**Demostración.** Mostrar el orden inicial por **Prioridad**, con el ID 3 primero. Elegir **Fecha de entrega**, pulsar **Ordenar** y mostrar el ID 2 primero. Repetir con **Fecha de creación** y señalar el ID 1.

## León · Ejercicio 2, Parte A.3 · Command · 2 minutos

**Guion hablado**

> En esta ventana usamos objetos comando para registrar, modificar, eliminar y completar tareas. Cada acción lleva los datos que necesita. Por ejemplo, el comando de registro recibe los datos del formulario y el comando de completar solo necesita el gestor y el ID de la tarea seleccionada.
>
> El contrato se llama Comando y declara ejecutar. El controlador crea el comando correspondiente y se lo entrega a EjecutorComandos, nuestro invocador. Este le llama por esa interfaz. Por ejemplo, CompletarTareaComando traduce ejecutar en una llamada al gestor para cambiar el estado a completada.
>
> El gestor es el receptor porque ahí se realiza la operación real. Busca la tarea en el ArrayList y guarda el nuevo estado. Si todo sale bien, el comando devuelve un texto con el ID y el título y el invocador lo agrega al registro. Si intentamos completar otra vez esa tarea, la validación del gestor interrumpe la ejecución y el registro mantiene el resultado anterior.
>
> Ahora voy a completar una tarea y a señalar el cambio tanto en la tabla como en la lista de ejecuciones. Paola retomará este recorrido para mostrar cómo se conecta con los otros dos patrones.

**Archivos.** `Ejercicio2/ParteA/03-Command/src/comando/EjecutorComandos.java`, `CompletarTareaComando.java` y `GestorTareas.java` en el mismo paquete.

```java
resultados.add(comando.ejecutar());
```

**Demostración.** Seleccionar una tarea pendiente, pulsar **Completar** y mostrar el nuevo estado junto con el resultado. Seleccionar la misma fila y repetir para mostrar el error y comprobar que solo aparece un resultado.

## Paola · Ejercicio 2, Parte B · Integración · 2 minutos

**Guion hablado**

> Aquí están reunidas las tres ideas anteriores. La parte superior muestra los conteos y el orden elegido. Debajo tenemos la tabla y el formulario, y al pie aparecen los avisos y el historial. Voy a elegir Fecha de entrega y registrar una tarea que vence hoy. Fíjense en su posición y en el total de pendientes.
>
> Al pulsar Registrar, el controlador crea el comando y lo pasa al invocador. El comando pide al gestor que guarde la tarea. En cuanto el gestor la agrega, publica un evento con el ID, el título y la operación. Los tres observadores reciben ese evento. Por eso aparecen el aviso y la entrada de historial y sube el conteo de pendientes en el mismo paso.
>
> Cuando el comando termina, el controlador vuelve a solicitar la lista al contexto de ordenamiento. Sigue activo el criterio que elegí al inicio. La nueva tarea aparece arriba por tener el plazo más cercano. Ahora la marco como completada. El total se conserva y una tarea pasa de pendientes a completadas. El historial recoge también esa transición.
>
> Con este recorrido mostramos cómo una sola acción actualiza los datos y el seguimiento, manteniendo el orden que eligió el equipo. Gracias.

**Archivos.** `Ejercicio2/ParteB-Integracion/src/integracion/controlador/ControladorTareas.java` y `Ejercicio2/ParteB-Integracion/src/integracion/modelo/GestorTareas.java`.

```java
tareas.add(tarea);
siguienteId++;
notificar("Registro", tarea);
```

```java
vista.mostrar(organizador.ordenar(gestor.listar()));
```

**Demostración.** Elegir **Fecha de entrega**, registrar con fecha de hoy y estado **Pendiente**, y señalar la primera fila, el nuevo aviso y el conteo. Seleccionar la tarea, elegir **Completada** y pulsar **Cambiar estado**. Señalar el nuevo historial y que el criterio sigue activo.
