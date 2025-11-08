package gui;

import model.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import persistence.DataManager;

public class RutinaEditorForm extends JFrame {

    private Usuario usuario;
    private List<Ejercicio> ejercicios;
    private List<Usuario> usuarios;
    private List<EjercicioRutina> ejerciciosEnRutina = new ArrayList<>();

    private JPanel rutinaEditorPanel;
    private JPanel topPanel;
    private JPanel centerPanel;
    private JPanel bottomPanel;
    private JTextField nombreField;
    private JComboBox ejercicioCB;
    private JSpinner setsSpinner;
    private JSpinner repsSpinner;
    private JButton agregarBtn;
    private JScrollPane scrollTabla;
    private JTable rutinaTable;
    private JButton guardarBtn;
    private JButton cancelarBtn;

    public RutinaEditorForm(Usuario usuario, List<Ejercicio> ejercicios, List<Usuario> usuarios) {
        this.usuario = usuario;
        this.ejercicios = ejercicios;
        this.usuarios = usuarios;

        setTitle("Crear Rutina");
        setContentPane(rutinaEditorPanel);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        configurarComponentes();

        agregarBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                añadirEjercicio();
            }
        });
        guardarBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarRutina();
            }
        });
        cancelarBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void configurarComponentes() {
        for (Ejercicio e : ejercicios) {
            ejercicioCB.addItem(e);
        }

        setsSpinner.setModel(new SpinnerNumberModel(3, 1, 10, 1));
        repsSpinner.setModel(new SpinnerNumberModel(10, 1, 50, 1));

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Ejercicio", "Sets", "Reps"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        rutinaTable.setModel(model);
    }

    private void añadirEjercicio() {
        Ejercicio ej = (Ejercicio) ejercicioCB.getSelectedItem();
        int sets = (Integer) setsSpinner.getValue();
        int reps = (Integer) repsSpinner.getValue();

        ejerciciosEnRutina.add(new EjercicioRutina(ej, sets, reps));

        DefaultTableModel model = (DefaultTableModel) rutinaTable.getModel();
        model.addRow(new Object[]{ej.getNombre(), sets, reps});
    }

    private void guardarRutina() {
        String nombre = nombreField.getText().trim();
        if (nombre.isEmpty() || ejerciciosEnRutina.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa nombre y al menos un ejercicio");
            return;
        }

        Rutina nueva = new Rutina(usuarios.size() + 1000, nombre, usuario.getId());
        nueva.agregarEjercicios(ejerciciosEnRutina);
        usuario.guardarRutina(nueva);
        
        DataManager.guardarUsuarios(usuarios);
        DataManager.guardarRutinas(usuarios);

        JOptionPane.showMessageDialog(this, "¡Rutina guardada!");
        dispose();
    }
}
