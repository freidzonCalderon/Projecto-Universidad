package gui;

import model.Ejercicio;
import model.Usuario;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class LoginForm extends JFrame {
    private List<Usuario> usuarios;
    private List<Ejercicio> ejercicios;
    private JPanel loginPanel;
    private JTextField emailInput;
    private JPasswordField passwordInput;
    private JButton logInBtn;
    private JButton registrarBtn;

    public LoginForm(List<Usuario> usuarios, List<Ejercicio> ejercicios) {
        this.usuarios = usuarios;
        this.ejercicios = ejercicios;

        setContentPane(loginPanel);
        setTitle("Fidness - Iniciar Sesión");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 250);
        setLocationRelativeTo(null);

        logInBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                intentarLogin();
            }
        });
        registrarBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirRegistro();
            }
        });
    }

    private void intentarLogin() {
        String email = emailInput.getText().trim();
        String pass = new String(passwordInput.getPassword());

        Usuario usuario = usuarios.stream()
                .filter(u -> u.autenticar(email, pass))
                .findFirst()
                .orElse(null);

        if (usuario != null) {
            new DashboardForm(usuario, ejercicios, usuarios).setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Credenciales incorrectas",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void abrirRegistro() {
        this.setVisible(false);
        new RegistroForm(this, usuarios, ejercicios, (nuevoUsuario) -> {
            new DashboardForm(nuevoUsuario, ejercicios, usuarios).setVisible(true);
            dispose();
        }).setVisible(true);

        if (isDisplayable()) {
            this.setVisible(true);
        }
    }
}
