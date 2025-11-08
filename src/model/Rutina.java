package model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Rutina {
    private final Integer id;
    private final String nombre;
    private final Integer userId;
    private final Date fechaCreacion;
    private final List<EjercicioRutina> listaEjercicios;

    public Rutina(Integer id, String nombre, Integer userId) {
        this.id = id;
        this.nombre = nombre;
        this.userId = userId;
        this.fechaCreacion = new Date();
        this.listaEjercicios = new ArrayList<>();
    }

    public void agregarEjercicio(EjercicioRutina ejercicioRutina) {
        listaEjercicios.add(ejercicioRutina);
    }

    public void agregarEjercicios(List<EjercicioRutina> ejercicios) {
        this.listaEjercicios.addAll(ejercicios);
    }

    public String exportar() {
        StringBuilder sb = new StringBuilder();
        sb.append("════════════════════════════════\n");
        sb.append("     RUTINA: ").append(nombre.toUpperCase()).append("\n");
        sb.append("   Creada: ").append(fechaCreacion).append("\n");
        sb.append("════════════════════════════════\n\n");

        if (listaEjercicios.isEmpty()) {
            sb.append("   (Rutina vacía)\n");
        } else {
            for (int i = 0; i < listaEjercicios.size(); i++) {
                sb.append((i + 1)).append(". ").append(listaEjercicios.get(i)).append("\n");
            }
        }
        sb.append("════════════════════════════════\n");
        return sb.toString();
    }

    public Integer getId() { return id; }
    public String getNombre() { return nombre; }
    public Integer getUserId() { return userId; }
    public Date getFechaCreacion() { return fechaCreacion; }
    public List<EjercicioRutina> getListaEjercicios() { return new ArrayList<>(listaEjercicios); }
}