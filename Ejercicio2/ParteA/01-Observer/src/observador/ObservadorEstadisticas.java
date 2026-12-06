package observador;

public class ObservadorEstadisticas implements Observador {
    private int cambios;
    private boolean completada;

    @Override public void actualizar(Cambio cambio) {
        cambios++;
        completada = cambio.nuevo() == Estado.COMPLETADA;
    }

    public int cambios() { return cambios; }
    public boolean completada() { return completada; }
}
