package mvc.controlador;

import mvc.modelo.*;
import mvc.vista.VistaTareas;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class ControladorTareas {
    private final GestorTareas gestor = new GestorTareas();
    private final VistaTareas vista;

    public ControladorTareas(VistaTareas vista) {
        this.vista = vista;
        gestor.cargarEjemplos();
        vista.alSeleccionar(() -> vista.cargar(gestor.consultar(seleccion())));
        vista.alPulsar("Registrar", () -> intentar(this::registrar));
        vista.alPulsar("Consultar", () -> intentar(() -> {
            vista.cargar(gestor.consultar(seleccion()));
            vista.mensaje("Datos de la tarea cargados.");
        }));
        vista.alPulsar("Modificar", () -> intentar(this::modificar));
        vista.alPulsar("Eliminar", () -> intentar(this::eliminar));
        vista.alPulsar("Limpiar", () -> { vista.limpiar(); vista.mensaje("Formulario limpio."); });
        actualizar();
    }

    private void registrar() {
        gestor.crear(vista.titulo(), vista.descripcion(), vista.responsable(), vista.prioridad(), vista.estado(), fecha());
        finalizar("Tarea registrada.");
    }

    private void modificar() {
        int id = seleccion();
        gestor.modificar(id, vista.titulo(), vista.descripcion(), vista.responsable(),
                vista.prioridad(), vista.estado(), fecha());
        finalizar("Tarea modificada.");
    }

    private void eliminar() {
        int id = seleccion();
        if (!vista.confirmarEliminacion(id)) return;
        gestor.eliminar(id);
        finalizar("Tarea eliminada.");
    }

    private int seleccion() {
        Integer id = vista.idSeleccionado();
        if (id == null) throw new IllegalArgumentException("Selecciona una tarea de la tabla.");
        return id;
    }

    private LocalDate fecha() { return LocalDate.parse(vista.entrega()); }

    private void intentar(Runnable accion) {
        try {
            accion.run();
        } catch (DateTimeParseException error) {
            vista.error("Ingresa una fecha válida en formato AAAA-MM-DD.");
        } catch (IllegalArgumentException error) {
            vista.error(error.getMessage());
        }
    }

    private void finalizar(String mensaje) {
        vista.limpiar();
        actualizar();
        vista.mensaje(mensaje);
    }

    private void actualizar() {
        vista.mostrar(gestor.listar());
    }
}
