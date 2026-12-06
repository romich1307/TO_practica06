package integracion.modelo;

import java.time.LocalDate;

public record Tarea(int id, String titulo, String descripcion, String responsable,
                    Prioridad prioridad, Estado estado, LocalDate creacion, LocalDate entrega) {
    public Tarea {
        if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("Escribe un título.");
        if (responsable == null || responsable.isBlank()) throw new IllegalArgumentException("Escribe un responsable.");
        if (entrega == null || creacion == null || entrega.isBefore(creacion))
            throw new IllegalArgumentException("La entrega debe ser igual o posterior a la creación.");
        if (prioridad == null || estado == null)
            throw new IllegalArgumentException("Selecciona una prioridad y un estado.");
        titulo = titulo.strip();
        responsable = responsable.strip();
    }
}
