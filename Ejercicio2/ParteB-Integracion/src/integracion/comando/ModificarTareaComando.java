package integracion.comando;

import integracion.modelo.*;
import java.time.LocalDate;

public record ModificarTareaComando(GestorTareas gestor, int id, String titulo, String descripcion, String responsable,
                          Prioridad prioridad, Estado estado, LocalDate entrega) implements Comando {
    @Override public String ejecutar() {
        var tarea = gestor.modificar(id, titulo, descripcion, responsable, prioridad, estado, entrega);
        return "Modificada #" + tarea.id() + " · " + tarea.titulo();
    }
}
