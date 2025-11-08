package app;

import gui.LoginForm;
import model.*;
import persistence.DataManager;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class Main {

    private static List<Ejercicio> ejercicios = new ArrayList<>();
    private static List<Usuario> usuarios = new ArrayList<>();

    public static void main(String[] args) {

        ejercicios = DataManager.cargarEjercicios();
        if (ejercicios.isEmpty()) {
            inicializarEjercicios();
            DataManager.guardarEjercicios(ejercicios);
        }
        usuarios = DataManager.cargarUsuarios();
        DataManager.cargarRutinas(usuarios, ejercicios);

        SwingUtilities.invokeLater(() -> {
            new LoginForm(usuarios, ejercicios).setVisible(true);
        });
    }

    private static void inicializarEjercicios() {
        int id = 1;
        ejercicios.add(new Ejercicio(id++, "Sentadilla", TipoMusculo.PIERNA,
                "Baja hasta 90°", Dificultad.INTERMEDIO));
        ejercicios.add(new Ejercicio(id++, "Prensa", TipoMusculo.PIERNA,
                "Empuja el peso con las piernas", Dificultad.PRINCIPIANTE));
        ejercicios.add(new Ejercicio(id++, "Dominadas", TipoMusculo.ESPALDA,
                "Sube hasta pasar la barra", Dificultad.AVANZADO));
        ejercicios.add(new Ejercicio(id++, "Remo con barra", TipoMusculo.ESPALDA,
                "Lleva la barra al abdomen", Dificultad.INTERMEDIO));
        ejercicios.add(new Ejercicio(id++, "Press Banca", TipoMusculo.PECHO,
                "Baja la barra al pecho", Dificultad.PRINCIPIANTE));
        ejercicios.add(new Ejercicio(id++, "Aperturas con mancuernas", TipoMusculo.PECHO,
                "Abre brazos hasta nivel del pecho", Dificultad.INTERMEDIO));
        ejercicios.add(new Ejercicio(id++, "Curl de Bíceps", TipoMusculo.BRAZOS,
                "Flexiona el codo y sube mancuernas", Dificultad.PRINCIPIANTE));
        ejercicios.add(new Ejercicio(id++, "Fondos en paralelas", TipoMusculo.BRAZOS,
                "Baja el cuerpo hasta 90° en codos", Dificultad.AVANZADO));
        ejercicios.add(new Ejercicio(id++, "Press Militar", TipoMusculo.HOMBROS,
                "Empuja barra hacia arriba", Dificultad.INTERMEDIO));
        ejercicios.add(new Ejercicio(id++, "Elevaciones Laterales", TipoMusculo.HOMBROS,
                "Elevar brazos hasta nivel de hombros", Dificultad.PRINCIPIANTE));
        ejercicios.add(new Ejercicio(id++, "Crunch Abdominal", TipoMusculo.ABDOMEN,
                "Eleva el tronco sin despegar lumbar", Dificultad.PRINCIPIANTE));
        ejercicios.add(new Ejercicio(id++, "Plancha", TipoMusculo.ABDOMEN,
                "Mantener posición rígida 45-60s", Dificultad.INTERMEDIO));
    }
}