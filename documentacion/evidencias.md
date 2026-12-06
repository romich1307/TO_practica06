# Evidencias de funcionamiento

Compila con `./scripts/compilar.sh`. Ejecuta `./scripts/ejecutar.sh` desde una sesión gráfica para elegir cada ejercicio. En los ejemplos, **hoy** significa escribir la fecha actual en formato `AAAA-MM-DD`. Conserva las capturas en una carpeta `evidencias/` del proyecto. Numéralas según el orden de la tabla y encuadra la ventana completa.

| Ejercicio | Escenario y captura recomendada |
| --- | --- |
| MVC | Registra «Revisar entregables» con Paola y fecha de hoy. Captura la fila nueva y el mensaje inferior de registro. Selecciónala y pulsa **Consultar**. Captura el formulario cargado y el mensaje de consulta. Cambia el responsable a Romina y pulsa **Modificar**. Captura el mismo ID con el nuevo responsable. Elimina esa tarea y confirma. Captura la tabla sin ese ID y el mensaje final. |
| Observer | Con los tres observadores suscritos, cambia a **En progreso**. Captura el aviso, la transición en el historial y el contador en 1. Desmarca **Notificaciones** y cambia a **Completada**. Captura la casilla desmarcada, el aviso anterior que permanece y los otros dos paneles actualizados. Repetir **Completada** deja los registros iguales y no requiere otra captura. |
| Strategy | Pulsa **Ordenar** con cada criterio y toma una captura por resultado. Comprueba el criterio activo y la secuencia de IDs. Prioridad da 3, 6, 1, 4, 2, 5. Fecha de entrega da 2, 5, 3, 6, 1, 4. Fecha de creación da 1, 4, 3, 6, 2, 5. |
| Command | Registra «Revisar entregables», modifica su título a «Revisar exposición», completa la tarea y elimínala con confirmación. Captura la fila completada junto con los tres primeros resultados. Tras la eliminación, captura el cuarto resultado en el registro y la ausencia del ID de la tabla. |
| Integración | Selecciona **Fecha de entrega** y registra una tarea pendiente para hoy. Captura la nueva primera fila, el criterio activo, el evento de registro y el aumento de total y pendientes. Selecciónala, fija **Completada** y pulsa **Cambiar estado**. Captura la tabla, el aviso, el historial, la disminución de pendientes y el aumento de completadas, con el mismo criterio. Cambia a **Prioridad** y captura la reordenación. |
| Validaciones | En la integración, intenta registrar con título vacío y fecha válida. Captura el diálogo de error con los conteos y registros previos visibles. En MVC, comprueba además que se rechace una fecha anterior a la creación y que consultar sin fila muestre el mensaje de selección. |

Las pruebas de negocio pueden ejecutarse con `./scripts/probar.sh`. En el entorno de desarrollo, Java no pudo conectarse al servidor gráfico X11. Por ello, las capturas y la comprobación visual quedan pendientes.
