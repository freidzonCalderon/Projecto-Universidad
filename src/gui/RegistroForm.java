package gui;

import model.*;
import persistence.DataManager;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.function.Consumer;

public class RegistroForm extends JDialog {
    private JPanel registroPanel;
    private JPasswordField passwordInput;
    private JTextField emailInput;
    private JTextField nameInput;
    private JButton registrarBtn;
    private JButton logInBtn;
    private List<Usuario> usuarios;
    private List<Ejercicio> ejercicios;
    private Consumer<Usuario> onSuccess;


    public RegistroForm(JFrame parent, List<Usuario> usuarios, List<Ejercicio> ejercicios, Consumer<Usuario> onSuccess) {
        super(parent, "Registrarse", true);
        this.usuarios = usuarios;
        this.ejercicios = ejercicios;
        this.onSuccess = onSuccess;

        setContentPane(registroPanel);
        setSize(400, 300);
        setLocationRelativeTo(parent);

        registrarBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrar();
            }
        });
        logInBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getParent().setVisible(true);
                dispose();
            }
        });
    }

    private void registrar() {
        String nombre = nameInput.getText().trim();
        String email = emailInput.getText().trim();
        String password = new String(passwordInput.getPassword());

        if (nombre.isEmpty() || email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios");
            return;
        }

        if (usuarios.stream().anyMatch(u -> u.getEmail().equals(email))) {
            JOptionPane.showMessageDialog(this, "Email ya registrado");
            return;
        }

        int id = usuarios.stream().mapToInt(Usuario::getId).max().orElse(0) + 1;
        Usuario nuevo = new Usuario(id, nombre, email, password);
        usuarios.add(nuevo);
        DataManager.guardarUsuarios(usuarios);

        JOptionPane.showMessageDialog(this, "¡Registro exitoso!");
        onSuccess.accept(nuevo);
        dispose();

    }
}