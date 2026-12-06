package comando;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VistaTareas extends JFrame {
    private final DefaultTableModel filas = new DefaultTableModel(
            new String[]{"ID", "Título", "Responsable", "Prioridad", "Estado", "Creación", "Entrega"}, 0) {
        @Override public boolean isCellEditable(int fila, int columna) { return false; }
    };
    private final JTable tabla = new JTable(filas);
    private final JTextField titulo = new JTextField(18), descripcion = new JTextField(18),
            responsable = new JTextField(18), entrega = new JTextField(18);
    private final JComboBox<Prioridad> prioridad = new JComboBox<>(Prioridad.values());
    private final JComboBox<Estado> estado = new JComboBox<>(Estado.values());
    private final JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
    private final JLabel mensaje = new JLabel(" ");
    private final JTextArea comandos = Estilo.registro();

    public VistaTareas() {
        var contenido = Estilo.ventana(this, "Ejercicio 2 · A.3 · Command");
        Estilo.tabla(tabla);
        tabla.getColumnModel().getColumn(0).setPreferredWidth(35);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(230);
        var formulario = new JPanel(new GridLayout(0, 2, 6, 5));
        formulario.setBorder(BorderFactory.createTitledBorder("Datos de la tarea"));
        campo(formulario, "Título", titulo);
        campo(formulario, "Descripción", descripcion);
        campo(formulario, "Responsable", responsable);
        campo(formulario, "Prioridad", prioridad);
        campo(formulario, "Estado", estado);
        campo(formulario, "Entrega (AAAA-MM-DD)", entrega);
        var centro = new JPanel(new BorderLayout(8, 8));
        centro.add(new JScrollPane(tabla), BorderLayout.CENTER);
        var lateral = new JPanel(new BorderLayout());
        lateral.add(formulario, BorderLayout.NORTH);
        centro.add(lateral, BorderLayout.EAST);
        contenido.add(centro, BorderLayout.CENTER);
        var inferior = new JPanel(new BorderLayout());
        inferior.add(acciones, BorderLayout.NORTH);
        inferior.add(mensaje, BorderLayout.SOUTH);
        contenido.add(inferior, BorderLayout.SOUTH);
        inferior.add(Estilo.panelRegistro("Comandos ejecutados", comandos), BorderLayout.CENTER);
    }

    private void campo(JPanel panel, String nombre, JComponent entrada) {
        var etiqueta = new JLabel(nombre);
        etiqueta.setLabelFor(entrada);
        panel.add(etiqueta);
        panel.add(entrada);
    }

    public void alPulsar(String texto, Runnable accion) {
        var boton = new JButton(texto);
        boton.addActionListener(evento -> accion.run());
        acciones.add(boton);
    }

    public void mostrar(List<Tarea> tareas) {
        tabla.clearSelection();
        filas.setRowCount(0);
        for (var tarea : tareas) filas.addRow(new Object[]{tarea.id(), tarea.titulo(), tarea.responsable(),
                tarea.prioridad(), tarea.estado(), tarea.creacion(), tarea.entrega()});
    }

    public void alSeleccionar(Runnable accion) {
        tabla.getSelectionModel().addListSelectionListener(evento -> {
            if (!evento.getValueIsAdjusting() && idSeleccionado() != null) accion.run();
        });
    }

    public Integer idSeleccionado() {
        int fila = tabla.getSelectedRow();
        return fila < 0 ? null : (Integer) tabla.getValueAt(fila, 0);
    }

    public void cargar(Tarea tarea) {
        titulo.setText(tarea.titulo());
        descripcion.setText(tarea.descripcion());
        responsable.setText(tarea.responsable());
        prioridad.setSelectedItem(tarea.prioridad());
        estado.setSelectedItem(tarea.estado());
        entrega.setText(tarea.entrega().toString());
    }

    public void limpiar() {
        titulo.setText("");
        descripcion.setText("");
        responsable.setText("");
        entrega.setText("");
        prioridad.setSelectedIndex(0);
        estado.setSelectedIndex(0);
        tabla.clearSelection();
    }

    public String titulo() { return titulo.getText(); }
    public String descripcion() { return descripcion.getText(); }
    public String responsable() { return responsable.getText(); }
    public String entrega() { return entrega.getText().strip(); }
    public Prioridad prioridad() { return prioridad.getItemAt(prioridad.getSelectedIndex()); }
    public Estado estado() { return estado.getItemAt(estado.getSelectedIndex()); }
    public void mensaje(String texto) { mensaje.setText(texto); }

    public boolean confirmarEliminacion(int id) {
        return JOptionPane.showOptionDialog(this, "¿Eliminar la tarea #" + id + "?", "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null,
                new String[]{"Sí, eliminar", "Cancelar"}, "Cancelar") == JOptionPane.YES_OPTION;
    }

    public void error(String texto) {
        JOptionPane.showMessageDialog(this, texto, "Revisa los datos", JOptionPane.ERROR_MESSAGE);
    }

    public void mostrarComandos(List<String> resultados) {
        comandos.setText(String.join("\n", resultados));
        comandos.setCaretPosition(comandos.getDocument().getLength());
    }
}
