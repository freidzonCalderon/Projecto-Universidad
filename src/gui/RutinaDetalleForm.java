package gui;

import model.Rutina;

import javax.swing.*;
import java.awt.BorderLayout;

public class RutinaDetalleForm extends JDialog {
    private JTextArea detalleArea;

    public RutinaDetalleForm(JFrame parent, Rutina rutina) {
        super(parent, "Detalle de Rutina: " + rutina.getNombre(), true);

        detalleArea = new JTextArea();
        detalleArea.setEditable(false);
        detalleArea.setText(rutina.exportar());

        add(new JScrollPane(detalleArea), BorderLayout.CENTER);

        setSize(800, 600);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }
}