package integracion.modelo;

import java.time.LocalDateTime;
import java.util.List;

public record Evento(String operacion, Tarea tarea, LocalDateTime momento, List<Tarea> tareas) {
    public String detalle() { return operacion + " · #" + tarea.id() + " · " + tarea.titulo(); }
}
