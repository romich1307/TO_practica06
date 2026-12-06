package observador;

import java.util.ArrayList;
import java.util.List;

public class ObservadorHistorial implements Observador {
    private final ArrayList<Cambio> registros = new ArrayList<>();

    @Override public void actualizar(Cambio evento) { registros.add(evento); }
    public List<Cambio> registros() { return List.copyOf(registros); }
}
