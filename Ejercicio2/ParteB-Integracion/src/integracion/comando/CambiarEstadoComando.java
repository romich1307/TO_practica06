package integracion.comando;

import integracion.modelo.*;

public record CambiarEstadoComando(GestorTareas gestor, int id, Estado estado) implements Comando {
    @Override public String ejecutar() {
        var tarea = gestor.cambiarEstado(id, estado);
        return "Estado actualizado #" + tarea.id() + " · " + tarea.titulo();
    }
}
