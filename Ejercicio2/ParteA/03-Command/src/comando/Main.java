package comando;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] argumentos) {
        SwingUtilities.invokeLater(() -> {
            var vista = new VistaTareas();
            new ControladorTareas(vista);
            Estilo.mostrar(vista, 1000, 590);
        });
    }
}
