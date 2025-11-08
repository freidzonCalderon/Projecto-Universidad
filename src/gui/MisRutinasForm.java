package gui;

import model.*;
import persistence.DataManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.List;

public class MisRutinasForm extends JFrame {

    private JPanel misRutinasPanel;
    private JPanel topPanel;
    private JPanel bottomPanel;
    private JScrollPane scrollTabla;
    private JTable rutinasTable;
    private JButton verRutinaBtn;
    private JButton eliminarRutinaBtn;
    private JButton cerrarBtn;

    private Usuario usuario;
    private List<Ejercicio> ejercicios;
    private List<Usuario> usuarios;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public MisRutinasForm(Usuario usuario, List<Ejercicio> ejercicios, List<Usuario> usuarios) {
        this.usuario = usuario;
        this.ejercicios = ejercicios;
        this.usuarios = usuarios;

        setTitle("Mis Rutinas");
        setContentPane(misRutinasPanel);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        configurarTabla();
        cargarRutinas();
        configurarEventos();


    }

    private void configurarTabla() {
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Nombre", "Ejercicios", "Creada"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        rutinasTable.setModel(model);
        rutinasTable.setRowHeight(30);
        rutinasTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void cargarRutinas() {
        DefaultTableModel model = (DefaultTableModel) rutinasTable.getModel();
        model.setRowCount(0);

        for (Rutina r : usuario.verRutinas()) {
            model.addRow(new Object[]{
                    r.getNombre(),
                    r.getListaEjercicios().size(),
                    sdf.format(r.getFechaCreacion())
            });
        }
    }

    private void configurarEventos() {
        rutinasTable.getSelectionModel().addListSelectionListener(e -> {
            boolean seleccionado = rutinasTable.getSelectedRow() != -1;
            verRutinaBtn.setEnabled(seleccionado);
            eliminarRutinaBtn.setEnabled(seleccionado);
        });

        verRutinaBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                verRutinaSeleccionada();
            }
        });
        eliminarRutinaBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarRutinaSeleccionada();
            }
        });
        cerrarBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        verRutinaBtn.setEnabled(false);
        eliminarRutinaBtn.setEnabled(false);
    }

    private void verRutinaSeleccionada() {
        int row = rutinasTable.getSelectedRow();
        if (row == -1) return;

        String nombre = (String) rutinasTable.getValueAt(row, 0);
        Rutina rutina = usuario.verRutinas().stream()
                .filter(r -> r.getNombre().equals(nombre))
                .findFirst()
                .orElse(null);

        if (rutina != null) {
            new RutinaDetalleForm(this, rutina).setVisible(true);
        }
    }

    private void eliminarRutinaSeleccionada() {
        int row = rutinasTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una rutina para eliminar");
            return;
        }

        String nombre = (String) rutinasTable.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Estás seguro de eliminar la rutina '" + nombre + "'?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            usuario.eliminarRutina(nombre);
            DataManager.guardarUsuarios(usuarios);
            DataManager.guardarRutinas(usuarios);
            cargarRutinas();
            JOptionPane.showMessageDialog(this, "Rutina eliminada correctamente");
        }
    }

}
