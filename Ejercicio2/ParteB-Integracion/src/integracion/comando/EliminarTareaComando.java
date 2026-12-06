package integracion.comando;

import integracion.modelo.*;

public record EliminarTareaComando(GestorTareas gestor, int id) implements Comando {
    @Override public String ejecutar() {
        var tarea = gestor.eliminar(id);
        return "Eliminada #" + tarea.id() + " · " + tarea.titulo();
    }
}
