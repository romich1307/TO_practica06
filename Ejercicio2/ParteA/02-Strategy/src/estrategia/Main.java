package estrategia;

import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Main {
    public static void main(String[] argumentos) { SwingUtilities.invokeLater(Main::mostrar); }

    public static List<Tarea> ejemplos() {
        var hoy = LocalDate.now();
        String[] titulos = {"Analizar los requisitos", "Diseñar los diagramas UML", "Implementar el modelo MVC",
                "Desarrollar los patrones de diseño", "Realizar las pruebas", "Preparar la exposición"};
        String[] responsables = {"Paola", "Romina", "José", "León"};
        int[] antiguedad = {8, 2, 5, 8, 1, 4};
        int[] plazos = {5, 1, 3, 6, 1, 4};
        var tareas = new ArrayList<Tarea>();
        for (int indice = 0; indice < titulos.length; indice++)
            tareas.add(new Tarea(indice + 1, titulos[indice], responsables[indice % 4],
                    Prioridad.values()[(indice + 1) % 3], Estado.values()[(indice + 2) % 3],
                    hoy.minusDays(antiguedad[indice]), hoy.plusDays(plazos[indice])));
        return tareas;
    }

    private static void mostrar() {
        var ventana = new JFrame();
        var contenido = Estilo.ventana(ventana, "Ejercicio 2 · A.2 · Strategy");
        var organizador = new OrganizadorTareas();
        var tareas = ejemplos();
        var filas = new DefaultTableModel(new String[]{"ID", "Título", "Responsable", "Prioridad", "Estado", "Creación", "Entrega"}, 0) {
            @Override public boolean isCellEditable(int fila, int columna) { return false; }
        };
        var tabla = new JTable(filas);
        Estilo.tabla(tabla);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(270);
        var selector = new JComboBox<>(new EstrategiaOrdenamiento[]{
                new OrdenarPorPrioridad(), new OrdenarPorFechaEntrega(), new OrdenarPorFechaCreacion()});
        var ordenar = new JButton("Ordenar");
        var activa = new JLabel();
        Runnable actualizar = () -> {
            filas.setRowCount(0);
            for (var tarea : organizador.ordenar(tareas)) filas.addRow(new Object[]{
                    tarea.id(), tarea.titulo(), tarea.responsable(), tarea.prioridad(),
                    tarea.estado(), tarea.creacion(), tarea.entrega()});
            activa.setText("Estrategia activa: " + organizador.estrategia());
        };
        ordenar.addActionListener(evento -> {
            organizador.seleccionar(selector.getItemAt(selector.getSelectedIndex()));
            actualizar.run();
        });
        var controles = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controles.add(new JLabel("Criterio"));
        controles.add(selector);
        controles.add(ordenar);
        controles.add(activa);
        contenido.add(new JScrollPane(tabla), BorderLayout.CENTER);
        contenido.add(controles, BorderLayout.SOUTH);
        actualizar.run();
        Estilo.mostrar(ventana, 950, 415);
    }
}
