package integracion.modelo;

public enum Estado {
    PENDIENTE("Pendiente"), EN_PROGRESO("En progreso"), COMPLETADA("Completada");

    private final String texto;
    Estado(String texto) { this.texto = texto; }
    @Override public String toString() { return texto; }
}
