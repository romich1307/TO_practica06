package estrategia;

import java.time.LocalDate;

public record Tarea(int id, String titulo, String responsable, Prioridad prioridad, Estado estado,
                    LocalDate creacion, LocalDate entrega) {}
