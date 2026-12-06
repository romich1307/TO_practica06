package integracion.modelo;

import java.util.ArrayList;
import java.util.List;

public class ObservadorHistorial implements Observador {
    private final ArrayList<Evento> registros = new ArrayList<>();

    @Override public void actualizar(Evento evento) { registros.add(evento); }
    public List<Evento> registros() { return List.copyOf(registros); }
}
