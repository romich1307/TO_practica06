package integracion.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GestorTareas {
    private final ArrayList<Tarea> tareas = new ArrayList<>();
    private int siguienteId = 1;
    private final ArrayList<Observador> observadores = new ArrayList<>();

    public void registrar(Observador observador) {
        if (!observadores.contains(observador)) observadores.add(observador);
    }

    // Se publica después de modificar la colección, para que los conteos vean el nuevo estado.
    private void notificar(String operacion, Tarea tarea) {
        var evento = new Evento(operacion, tarea, java.time.LocalDateTime.now(), listar());
        List.copyOf(observadores).forEach(observador -> observador.actualizar(evento));
    }

    public List<Tarea> listar() { return List.copyOf(tareas); }

    public Tarea consultar(int id) {
        return tareas.stream().filter(tarea -> tarea.id() == id).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("La tarea ya no existe."));
    }

    public Tarea crear(String titulo, String descripcion, String responsable,
                       Prioridad prioridad, Estado estado, LocalDate entrega) {
        return registrar(titulo, descripcion, responsable, prioridad, estado, LocalDate.now(), entrega);
    }

    private Tarea registrar(String titulo, String descripcion, String responsable,
                            Prioridad prioridad, Estado estado, LocalDate creacion, LocalDate entrega) {
        var tarea = new Tarea(siguienteId, titulo, descripcion, responsable, prioridad, estado, creacion, entrega);
        tareas.add(tarea);
        siguienteId++;
        notificar("Registro", tarea);
        return tarea;
    }

    public Tarea modificar(int id, String titulo, String descripcion, String responsable,
                            Prioridad prioridad, Estado estado, LocalDate entrega) {
        var anterior = consultar(id);
        var tarea = new Tarea(id, titulo, descripcion, responsable, prioridad, estado, anterior.creacion(), entrega);
        tareas.set(tareas.indexOf(anterior), tarea);
        notificar("Modificación", tarea);
        return tarea;
    }

    public Tarea eliminar(int id) {
        var tarea = consultar(id);
        tareas.remove(tarea);
        notificar("Eliminación", tarea);
        return tarea;
    }

    public Tarea cambiarEstado(int id, Estado estado) {
        var anterior = consultar(id);
        if (anterior.estado() == estado) throw new IllegalArgumentException("La tarea ya tiene ese estado.");
        var tarea = new Tarea(id, anterior.titulo(), anterior.descripcion(), anterior.responsable(),
                anterior.prioridad(), estado, anterior.creacion(), anterior.entrega());
        tareas.set(tareas.indexOf(anterior), tarea);
        notificar("Cambio de estado (" + anterior.estado() + " → " + estado + ")", tarea);
        return tarea;
    }

    public void cargarEjemplos() {
        String[] titulos = {"Analizar los requisitos", "Diseñar los diagramas UML", "Implementar el modelo MVC",
                "Desarrollar los patrones de diseño", "Realizar las pruebas", "Preparar la exposición"};
        String[] responsables = {"Paola", "Romina", "José", "León"};
        int[] plazos = {2, 6, 3, 1, 5, 4};
        int[] antiguedad = {4, 2, 6, 1, 3, 0};
        var hoy = LocalDate.now();
        for (int indice = 0; indice < titulos.length; indice++) {
            registrar(titulos[indice], "", responsables[indice % 4], Prioridad.values()[(indice + 1) % 3],
                    Estado.values()[(indice + 2) % 3], hoy.minusDays(antiguedad[indice]), hoy.plusDays(plazos[indice]));
        }
    }
}
