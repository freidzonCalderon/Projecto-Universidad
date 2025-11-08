package gui;

import model.*;

import javax.swing.*;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.stream.Collectors;

public class DashboardForm extends JFrame {

    private Usuario usuario;
    private List<Ejercicio> ejercicios;
    private List<Usuario> usuarios;

    private JPanel dashboardPanel;
    private JPanel topPanel;
    private JPanel bottomPanel;
    private JScrollPane scrollPanel;
    private JComboBox filtroMusculoCB;
    private JTable ejerciciosTable;
    private JButton misRutinasButton;
    private JButton crearRutinaButton;
    private JButton perfilButton;

    public DashboardForm(Usuario usuario, List<Ejercicio> ejercicios, List<Usuario> usuarios) {
        this.usuario = usuario;
        this.ejercicios = ejercicios;
        this.usuarios = usuarios;

        setTitle("Fidness - Dashboard");
        setContentPane(dashboardPanel);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        configurarFiltro();
        configurarTabla();
        configurarBotones();
        cargarEjercicios();
    }

    private void configurarFiltro() {
        filtroMusculoCB.addItem(null);
        for (TipoMusculo tm : TipoMusculo.values()) {
            filtroMusculoCB.addItem(tm);
        }
        filtroMusculoCB.addActionListener(e -> filtrarEjercicios());
    }

    private void configurarTabla() {
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Nombre", "Músculo", "Dificultad"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        ejerciciosTable.setModel(model);
        ejerciciosTable.setRowHeight(30);
        ejerciciosTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
    }

    private void configurarBotones() {
        misRutinasButton.addActionListener(e ->
                new MisRutinasForm(usuario, ejercicios, usuarios).setVisible(true)
        );

        crearRutinaButton.addActionListener(e ->
                new RutinaEditorForm(usuario, ejercicios, usuarios).setVisible(true)
        );

        perfilButton.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Usuario: " + usuario.getNombre() + "\nEmail: " + usuario.getEmail(),
                        "Perfil", JOptionPane.INFORMATION_MESSAGE)
        );
    }

    private void cargarEjercicios() {
        actualizarTabla(ejercicios);
    }

    private void filtrarEjercicios() {
        TipoMusculo seleccionado = (TipoMusculo) filtroMusculoCB.getSelectedItem();
        List<Ejercicio> filtrados = seleccionado == null
                ? ejercicios
                : ejercicios.stream()
                .filter(e -> e.getTipoMusculo() == seleccionado)
                .collect(Collectors.toList());
        actualizarTabla(filtrados);
    }

    private void actualizarTabla(List<Ejercicio> lista) {
        DefaultTableModel model = (DefaultTableModel) ejerciciosTable.getModel();
        model.setRowCount(0);

        for (Ejercicio e : lista) {
            model.addRow(new Object[]{
                    e.getNombre(),
                    e.getTipoMusculo(),
                    e.getDificultad()
            });
        }
    }
}