import integracion.modelo.*;
import integracion.comando.*;
import integracion.estrategia.*;
import java.time.LocalDate;
import java.util.List;

public class PruebaIntegracion {
    public static void main(String[] argumentos) {
        var gestor = new GestorTareas();
        var historial = new ObservadorHistorial();
        var avisos = new ObservadorNotificaciones();
        var estadisticas = new ObservadorEstadisticas();
        gestor.registrar(historial);
        gestor.registrar(avisos);
        gestor.registrar(estadisticas);
        var ejecutor = new EjecutorComandos();
        var contexto = new OrganizadorTareas();
        var estrategia = new OrdenarPorFechaEntrega();
        contexto.seleccionar(estrategia);
        var hoy = LocalDate.now();
        ejecutor.ejecutar(new CrearTareaComando(gestor, "UML", "", "Paola", Prioridad.Alta, Estado.PENDIENTE, hoy.plusDays(2)));
        ejecutor.ejecutar(new CrearTareaComando(gestor, "Modelo", "", "José", Prioridad.Baja, Estado.PENDIENTE, hoy.plusDays(1)));
        esperarOrden(contexto, gestor, List.of(2, 1));
        Verificar.que(estadisticas.total() == 2 && estadisticas.cantidad(Estado.PENDIENTE) == 2, "Conteos de registro");
        ejecutor.ejecutar(new ModificarTareaComando(gestor, 1, "Diagramas", "", "Romina", Prioridad.Alta, Estado.PENDIENTE, hoy));
        esperarOrden(contexto, gestor, List.of(1, 2));
        Verificar.que(contexto.estrategia() == estrategia, "Conservación de estrategia");
        ejecutor.ejecutar(new CambiarEstadoComando(gestor, 1, Estado.EN_PROGRESO));
        Verificar.que(estadisticas.cantidad(Estado.EN_PROGRESO) == 1 && estadisticas.cantidad(Estado.PENDIENTE) == 1, "Conteos de cambio");
        ejecutor.ejecutar(new CambiarEstadoComando(gestor, 1, Estado.COMPLETADA));
        ejecutor.ejecutar(new EliminarTareaComando(gestor, 2));
        esperarOrden(contexto, gestor, List.of(1));
        Verificar.que(estadisticas.total() == 1 && estadisticas.cantidad(Estado.COMPLETADA) == 1, "Conteos finales");
        Verificar.invalida(() -> ejecutor.ejecutar(new CambiarEstadoComando(gestor, 1, Estado.COMPLETADA)));
        Verificar.invalida(() -> ejecutor.ejecutar(new EliminarTareaComando(gestor, 2)));
        Verificar.invalida(() -> ejecutor.ejecutar(new CrearTareaComando(gestor, "", "", "José", Prioridad.Alta, Estado.PENDIENTE, hoy)));
        Verificar.que(ejecutor.resultados().size() == 6 && avisos.registros().size() == 6
                && historial.registros().stream().map(Evento::operacion).toList().equals(List.of(
                "Registro", "Registro", "Modificación", "Cambio de estado (Pendiente → En progreso)",
                "Cambio de estado (En progreso → Completada)", "Eliminación")), "Eventos correctos, solo tras el éxito");
        System.out.println("Integración: comandos, eventos, conteos y conservación del orden correctos.");
    }

    private static void esperarOrden(OrganizadorTareas contexto, GestorTareas gestor, List<Integer> ids) {
        Verificar.que(contexto.ordenar(gestor.listar()).stream().map(Tarea::id).toList().equals(ids), "Orden integrado");
    }
}
