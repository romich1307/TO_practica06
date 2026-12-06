package observador;

import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;
import javax.swing.*;

public class Main {
    public static void main(String[] argumentos) { SwingUtilities.invokeLater(Main::mostrar); }

    private static void mostrar() {
        var tarea = new TareaObservable("Diseñar los diagramas UML");
        var avisos = new ObservadorNotificaciones();
        var historial = new ObservadorHistorial();
        var estadisticas = new ObservadorEstadisticas();
        var ventana = new JFrame();
        var contenido = Estilo.ventana(ventana, "Ejercicio 2 · A.1 · Observer");
        var centro = new JPanel(new BorderLayout(8, 8));
        var controles = new JPanel(new FlowLayout(FlowLayout.LEFT));
        var actual = new JLabel();
        var estados = new JComboBox<>(Estado.values());
        var cambiar = new JButton("Cambiar estado");
        var textoAvisos = Estilo.registro();
        var textoHistorial = Estilo.registro();
        var resumen = new JLabel();

        Runnable actualizar = () -> {
            actual.setText(tarea.titulo() + " · Estado actual: " + tarea.estado());
            actual.setOpaque(true);
            actual.setBackground(switch (tarea.estado()) {
                case PENDIENTE -> new Color(0xE7E7EB);
                case EN_PROGRESO -> new Color(0xFFE7C4);
                case COMPLETADA -> new Color(0xDDF1DF);
            });
            textoAvisos.setText(String.join("\n", avisos.registros()));
            var formato = DateTimeFormatter.ofPattern("HH:mm:ss");
            textoHistorial.setText(historial.registros().stream()
                    .map(cambio -> cambio.momento().format(formato) + " · " + cambio.anterior() + " → " + cambio.nuevo())
                    .collect(Collectors.joining("\n")));
            resumen.setText("Cambios observados: " + estadisticas.cambios()
                    + "   ·   Último estado observado completado: "
                    + (estadisticas.cambios() == 0 ? "Sin cambios" : estadisticas.completada() ? "Sí" : "No"));
        };
        cambiar.addActionListener(evento -> {
            tarea.cambiarEstado(estados.getItemAt(estados.getSelectedIndex()));
            actualizar.run();
        });
        controles.add(actual);
        controles.add(estados);
        controles.add(cambiar);
        var suscripciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        suscripciones.add(new JLabel("Observadores suscritos"));
        suscripciones.add(suscripcion("Notificaciones", tarea, avisos));
        suscripciones.add(suscripcion("Historial", tarea, historial));
        suscripciones.add(suscripcion("Estadísticas", tarea, estadisticas));
        var registros = new JPanel(new GridLayout(1, 2, 8, 0));
        registros.add(Estilo.panelRegistro("Notificaciones", textoAvisos));
        registros.add(Estilo.panelRegistro("Historial", textoHistorial));
        centro.add(controles, BorderLayout.NORTH);
        centro.add(registros, BorderLayout.CENTER);
        centro.add(suscripciones, BorderLayout.SOUTH);
        contenido.add(centro, BorderLayout.CENTER);
        contenido.add(resumen, BorderLayout.SOUTH);
        actualizar.run();
        Estilo.mostrar(ventana, 860, 430);
    }

    private static JCheckBox suscripcion(String nombre, Sujeto sujeto, Observador observador) {
        var casilla = new JCheckBox(nombre, true);
        sujeto.suscribir(observador);
        casilla.addActionListener(evento -> {
            if (casilla.isSelected()) sujeto.suscribir(observador);
            else sujeto.desuscribir(observador);
        });
        return casilla;
    }
}
