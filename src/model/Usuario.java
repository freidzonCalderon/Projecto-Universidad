package model;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private final Integer id;
    private final String nombre;
    private final String email;
    private final String password;
    private final List<Rutina> rutinasGuardadas;

    public Usuario(Integer id, String nombre, String email, String password) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.rutinasGuardadas = new ArrayList<>();
    }

    public boolean autenticar(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    public void guardarRutina(Rutina rutina) {
        rutinasGuardadas.add(rutina);
    }

    public List<Rutina> verRutinas() {
        return new ArrayList<>(rutinasGuardadas);
    }

    public void eliminarRutina(String nombreRutina) {
        rutinasGuardadas.removeIf(rutina -> rutina.getNombre().equals(nombreRutina));
    }

    public Integer getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getPassword() {
        return password;
    }
}