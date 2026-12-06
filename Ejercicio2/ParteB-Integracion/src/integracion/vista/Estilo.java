package integracion.vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;

public final class Estilo {
    private Estilo() {}

    public static JPanel ventana(JFrame ventana, String ejercicio) {
        ventana.setTitle(ejercicio);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        var contenido = new JPanel(new BorderLayout(12, 12));
        contenido.setBackground(new Color(0xF7F4FB));
        contenido.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        var encabezado = new JLabel("<html>Sistema de Gestión y Seguimiento de Tareas Colaborativas<br>"
                + ejercicio + "</html>");
        encabezado.setOpaque(true);
        encabezado.setBackground(new Color(0x43245E));
        encabezado.setForeground(Color.WHITE);
        encabezado.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 19));
        encabezado.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        contenido.add(encabezado, BorderLayout.NORTH);
        ventana.setContentPane(contenido);
        return contenido;
    }

    public static void mostrar(JFrame ventana, int ancho, int alto) {
        ventana.setSize(ancho, alto);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }

    public static void tabla(JTable tabla) {
        tabla.setRowHeight(25);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable t, Object valor, boolean seleccionado,
                                                                       boolean foco, int fila, int columna) {
                super.getTableCellRendererComponent(t, valor, false, false, fila, columna);
                setBackground(new Color(0xE8DDF3));
                setFont(getFont().deriveFont(Font.BOLD));
                return this;
            }
        });
        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable t, Object valor, boolean seleccionado,
                                                                       boolean foco, int fila, int columna) {
                super.getTableCellRendererComponent(t, valor, seleccionado, foco, fila, columna);
                if (!seleccionado) setBackground(switch (String.valueOf(valor)) {
                    case "Alta" -> new Color(0xFADADD);
                    case "Media", "En progreso" -> new Color(0xFFE7C4);
                    case "Baja", "Completada" -> new Color(0xDDF1DF);
                    case "Pendiente" -> new Color(0xE7E7EB);
                    default -> Color.WHITE;
                });
                return this;
            }
        });
    }

    public static JTextArea registro() {
        var texto = new JTextArea(5, 20);
        texto.setEditable(false);
        texto.setLineWrap(true);
        texto.setWrapStyleWord(true);
        return texto;
    }

    public static JScrollPane panelRegistro(String titulo, JTextArea texto) {
        var panel = new JScrollPane(texto);
        panel.setBorder(BorderFactory.createTitledBorder(titulo));
        return panel;
    }
}
