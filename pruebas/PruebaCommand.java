import comando.*;
import java.time.LocalDate;

public class PruebaCommand {
    public static void main(String[] argumentos) {
        var gestor = new GestorTareas();
        var ejecutor = new EjecutorComandos();
        var entrega = LocalDate.now().plusDays(1);
        ejecutor.ejecutar(new CrearTareaComando(gestor, "UML", "", "León", Prioridad.Alta, Estado.PENDIENTE, entrega));
        int id = gestor.listar().get(0).id();
        ejecutor.ejecutar(new ModificarTareaComando(gestor, id, "Diagramas", "", "Paola", Prioridad.Baja,
                Estado.EN_PROGRESO, entrega));
        Verificar.que(gestor.consultar(id).titulo().equals("Diagramas"), "Modificación real");
        ejecutor.ejecutar(new CompletarTareaComando(gestor, id));
        Verificar.que(gestor.consultar(id).estado() == Estado.COMPLETADA, "Tarea completada");
        Verificar.invalida(() -> ejecutor.ejecutar(new CompletarTareaComando(gestor, id)));
        ejecutor.ejecutar(new EliminarTareaComando(gestor, id));
        Verificar.que(gestor.listar().isEmpty() && ejecutor.resultados().size() == 4, "Eliminación y registro de éxitos");
        ejecutor.ejecutar(() -> "Resultado de un comando alternativo");
        Verificar.que(ejecutor.resultados().get(4).startsWith("Resultado"), "El invocador delega mediante la interfaz");
        System.out.println("Command: cuatro comandos, delegación y registro correctos.");
    }
}
