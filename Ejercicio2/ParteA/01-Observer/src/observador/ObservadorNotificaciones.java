package observador;

import java.util.ArrayList;
import java.util.List;

public class ObservadorNotificaciones implements Observador {
    private final ArrayList<String> registros = new ArrayList<>();

    @Override public void actualizar(Cambio evento) { registros.add(evento.titulo() + " cambió de " + evento.anterior() + " a " + evento.nuevo()); }
    public List<String> registros() { return List.copyOf(registros); }
}
