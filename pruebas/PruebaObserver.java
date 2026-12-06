import observador.*;

public class PruebaObserver {
    public static void main(String[] argumentos) {
        var tarea = new TareaObservable("Diagramas");
        var avisos = new ObservadorNotificaciones();
        var historial = new ObservadorHistorial();
        var estadisticas = new ObservadorEstadisticas();
        tarea.suscribir(avisos);
        tarea.suscribir(avisos);
        tarea.suscribir(historial);
        tarea.suscribir(estadisticas);
        tarea.cambiarEstado(Estado.EN_PROGRESO);
        tarea.cambiarEstado(Estado.EN_PROGRESO);
        Verificar.que(avisos.registros().size() == 1 && avisos.registros().get(0).contains("Diagramas"), "Aviso único");
        var cambio = historial.registros().get(0);
        Verificar.que(historial.registros().size() == 1 && cambio.anterior() == Estado.PENDIENTE
                && cambio.nuevo() == Estado.EN_PROGRESO && cambio.momento() != null, "Historial");
        Verificar.que(estadisticas.cambios() == 1 && !estadisticas.completada(), "Estadísticas");
        tarea.desuscribir(avisos);
        tarea.cambiarEstado(Estado.COMPLETADA);
        Verificar.que(avisos.registros().size() == 1 && historial.registros().size() == 2
                && estadisticas.cambios() == 2 && estadisticas.completada(), "Desuscripción selectiva");
        System.out.println("Observer: suscripción, reacciones y desuscripción correctas.");
    }
}
