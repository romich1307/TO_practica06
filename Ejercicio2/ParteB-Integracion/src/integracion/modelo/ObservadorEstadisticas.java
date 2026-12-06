package integracion.modelo;

public class ObservadorEstadisticas implements Observador {
    private final int[] cantidades = new int[Estado.values().length];
    private int total;

    @Override public void actualizar(Evento evento) {
        java.util.Arrays.fill(cantidades, 0);
        total = evento.tareas().size();
        evento.tareas().forEach(tarea -> cantidades[tarea.estado().ordinal()]++);
    }

    public int total() { return total; }
    public int cantidad(Estado estado) { return cantidades[estado.ordinal()]; }
}
