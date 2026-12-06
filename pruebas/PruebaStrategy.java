import estrategia.*;
import java.util.List;

public class PruebaStrategy {
    public static void main(String[] argumentos) {
        var contexto = new OrganizadorTareas();
        var tareas = Main.ejemplos();
        esperar(contexto, tareas, List.of(3, 6, 1, 4, 2, 5));
        contexto.seleccionar(new OrdenarPorFechaEntrega());
        esperar(contexto, tareas, List.of(2, 5, 3, 6, 1, 4));
        contexto.seleccionar(new OrdenarPorFechaCreacion());
        esperar(contexto, tareas, List.of(1, 4, 3, 6, 2, 5));
        Verificar.que(tareas.stream().map(Tarea::id).toList().equals(List.of(1, 2, 3, 4, 5, 6)), "Copia de la lista");
        System.out.println("Strategy: tres órdenes distintos y desempates por ID correctos.");
    }

    private static void esperar(OrganizadorTareas contexto, List<Tarea> tareas, List<Integer> esperados) {
        Verificar.que(contexto.ordenar(tareas).stream().map(Tarea::id).toList().equals(esperados),
                "Orden incorrecto para " + contexto.estrategia());
    }
}
