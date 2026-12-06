package integracion.estrategia;

import integracion.modelo.Tarea;
import java.util.Comparator;

public class OrdenarPorPrioridad implements EstrategiaOrdenamiento {
    private final Comparator<Tarea> criterio = Comparator.comparing(Tarea::prioridad).thenComparingInt(Tarea::id);

    @Override public int compare(Tarea primera, Tarea segunda) { return criterio.compare(primera, segunda); }
    @Override public String toString() { return "Prioridad"; }
}
