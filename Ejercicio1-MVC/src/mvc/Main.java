package mvc;

import mvc.controlador.ControladorTareas;
import mvc.vista.*;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] argumentos) {
        SwingUtilities.invokeLater(() -> {
            var vista = new VistaTareas();
            new ControladorTareas(vista);
            Estilo.mostrar(vista, 1000, 480);
        });
    }
}
