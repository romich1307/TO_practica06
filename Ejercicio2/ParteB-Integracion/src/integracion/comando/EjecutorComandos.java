package integracion.comando;

import java.util.ArrayList;
import java.util.List;

public class EjecutorComandos {
    private final ArrayList<String> resultados = new ArrayList<>();

    public void ejecutar(Comando comando) {
        // Si el receptor rechaza la operación, la excepción impide registrar un éxito.
        resultados.add(comando.ejecutar());
    }

    public List<String> resultados() { return List.copyOf(resultados); }
}
