public class Verificar {
    public static void que(boolean condicion, String mensaje) {
        if (!condicion) throw new AssertionError(mensaje);
    }

    public static void invalida(Runnable operacion) {
        try {
            operacion.run();
        } catch (IllegalArgumentException esperada) {
            return;
        }
        throw new AssertionError("Se aceptó una operación inválida.");
    }
}
