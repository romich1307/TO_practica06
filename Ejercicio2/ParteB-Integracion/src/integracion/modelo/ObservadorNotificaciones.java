package integracion.modelo;

import java.util.ArrayList;
import java.util.List;

public class ObservadorNotificaciones implements Observador {
    private final ArrayList<String> registros = new ArrayList<>();

    @Override public void actualizar(Evento evento) { registros.add(evento.detalle()); }
    public List<String> registros() { return List.copyOf(registros); }
}
