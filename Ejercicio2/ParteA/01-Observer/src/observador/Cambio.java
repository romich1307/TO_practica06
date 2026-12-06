package observador;

import java.time.LocalDateTime;

public record Cambio(String titulo, Estado anterior, Estado nuevo, LocalDateTime momento) {}
