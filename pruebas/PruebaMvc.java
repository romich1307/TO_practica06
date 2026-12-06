import mvc.modelo.*;
import java.time.LocalDate;

public class PruebaMvc {
    public static void main(String[] argumentos) {
        var gestor = new GestorTareas();
        var hoy = LocalDate.now();
        var tarea = gestor.crear("UML", "", "Paola", Prioridad.Alta, Estado.PENDIENTE, hoy.plusDays(1));
        int id = tarea.id();
        Verificar.que(id > 0 && gestor.consultar(id).equals(tarea) && gestor.listar().size() == 1, "Registro y consulta");
        var cambio = gestor.modificar(id, "Diagramas", "Revisar", "Romina", Prioridad.Baja, Estado.EN_PROGRESO, hoy);
        Verificar.que(cambio.equals(gestor.consultar(id)) && cambio.creacion().equals(tarea.creacion())
                && cambio.titulo().equals("Diagramas") && cambio.responsable().equals("Romina"), "Modificación");
        Verificar.invalida(() -> gestor.crear(" ", "", "Paola", Prioridad.Alta, Estado.PENDIENTE, hoy));
        Verificar.invalida(() -> gestor.modificar(id, "UML", "", " ", Prioridad.Alta, Estado.PENDIENTE, hoy));
        Verificar.invalida(() -> gestor.modificar(id, "UML", "", "Paola", Prioridad.Alta, Estado.PENDIENTE, hoy.minusDays(1)));
        Verificar.que(cambio.equals(gestor.consultar(id)), "La validación conserva los cambios previos");
        gestor.eliminar(id);
        Verificar.que(gestor.listar().isEmpty(), "Eliminación");
        Verificar.invalida(() -> gestor.consultar(id));
        System.out.println("MVC: CRUD y validaciones correctos.");
    }
}
