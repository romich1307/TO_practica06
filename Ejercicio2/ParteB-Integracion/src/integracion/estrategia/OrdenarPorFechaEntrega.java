package integracion.estrategia;

import integracion.modelo.Tarea;
import java.util.Comparator;

public class OrdenarPorFechaEntrega implements EstrategiaOrdenamiento {
    private final Comparator<Tarea> criterio = Comparator.comparing(Tarea::entrega).thenComparingInt(Tarea::id);

    @Override public int compare(Tarea primera, Tarea segunda) { return criterio.compare(primera, segunda); }
    @Override public String toString() { return "Fecha de entrega"; }
}
