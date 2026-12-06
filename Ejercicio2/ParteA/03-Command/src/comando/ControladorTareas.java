package comando;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class ControladorTareas {
    private final GestorTareas gestor = new GestorTareas();
    private final VistaTareas vista;
    private final EjecutorComandos ejecutor = new EjecutorComandos();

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
        vista.alPulsar("Completar", () -> intentar(() -> ejecutar(new CompletarTareaComando(gestor, seleccion()))));
        vista.alPulsar("Limpiar", () -> { vista.limpiar(); vista.mensaje("Formulario limpio."); });
        actualizar();
    }

    private void registrar() {
        ejecutar(new CrearTareaComando(gestor, vista.titulo(), vista.descripcion(), vista.responsable(),
                vista.prioridad(), vista.estado(), fecha()));
    }

    private void modificar() {
        int id = seleccion();
        ejecutar(new ModificarTareaComando(gestor, id, vista.titulo(), vista.descripcion(), vista.responsable(),
                vista.prioridad(), vista.estado(), fecha()));
    }

    private void eliminar() {
        int id = seleccion();
        if (!vista.confirmarEliminacion(id)) return;
        ejecutar(new EliminarTareaComando(gestor, id));
    }

    private void ejecutar(Comando comando) {
        ejecutor.ejecutar(comando);
        var resultados = ejecutor.resultados();
        finalizar(resultados.get(resultados.size() - 1));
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
        vista.mostrarComandos(ejecutor.resultados());
    }
}
