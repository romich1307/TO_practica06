package integracion.comando;

import integracion.modelo.*;
import java.time.LocalDate;

public record CrearTareaComando(GestorTareas gestor, String titulo, String descripcion, String responsable,
                          Prioridad prioridad, Estado estado, LocalDate entrega) implements Comando {
    @Override public String ejecutar() {
        var tarea = gestor.crear(titulo, descripcion, responsable, prioridad, estado, entrega);
        return "Registrada #" + tarea.id() + " · " + tarea.titulo();
    }
}
