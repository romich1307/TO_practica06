package comando;


public record CompletarTareaComando(GestorTareas gestor, int id) implements Comando {
    @Override public String ejecutar() {
        var tarea = gestor.cambiarEstado(id, Estado.COMPLETADA);
        return "Completada #" + tarea.id() + " · " + tarea.titulo();
    }
}
