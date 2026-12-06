package integracion.estrategia;

import integracion.modelo.Tarea;
import java.util.ArrayList;
import java.util.List;

public class OrganizadorTareas {
    private EstrategiaOrdenamiento estrategia = new OrdenarPorPrioridad();

    public void seleccionar(EstrategiaOrdenamiento estrategia) { this.estrategia = estrategia; }
    public EstrategiaOrdenamiento estrategia() { return estrategia; }

    public List<Tarea> ordenar(List<Tarea> tareas) {
        var ordenadas = new ArrayList<>(tareas);
        // El contexto delega la comparación en la estrategia activa.
        ordenadas.sort(estrategia);
        return ordenadas;
    }
}
