package persistence;

import model.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataManager {

    private static final String DIR = "data";
    private static final String USUARIOS_FILE = DIR + "/usuarios.txt";
    private static final String EJERCICIOS_FILE = DIR + "/ejercicios.txt";
    private static final String RUTINAS_FILE = DIR + "/rutinas.txt";

    static {
        new File(DIR).mkdirs();
    }

    public static void guardarUsuarios(List<Usuario> usuarios) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(USUARIOS_FILE))) {
            for (Usuario u : usuarios) {
                pw.println(u.getId() + "|" + u.getNombre() + "|" + u.getEmail() + "|" + u.getPassword());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar usuarios");
        }
    }

    public static void guardarRutinas(List<Usuario> usuarios) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(RUTINAS_FILE))) {
            for (Usuario u : usuarios) {
                for (Rutina r : u.verRutinas()) {
                    pw.println(r.getId() + "|" + r.getNombre() + "|" + r.getUserId());
                    for (EjercicioRutina er : r.getListaEjercicios()) {
                        Ejercicio e = er.getEjercicioBase();
                        pw.println("EJ:" + e.getId() + "|" + er.getSets() + "|" + er.getRepeticiones());
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error al guardar rutinas");
        }
    }

    public static List<Usuario> cargarUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        File file = new File(USUARIOS_FILE);
        if (!file.exists()) return usuarios;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length == 4) {
                    Usuario user = new Usuario(Integer.parseInt(p[0]), p[1], p[2], p[3]);
                    usuarios.add(user);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar usuarios");
        }
        return usuarios;
    }

    public static void cargarRutinas(List<Usuario> usuarios, List<Ejercicio> ejercicios) {
        File file = new File(RUTINAS_FILE);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            Rutina currentRutina = null;

            while ((line = br.readLine()) != null) {
                if (line.startsWith("EJ:")) {
                    if (currentRutina != null) {
                        String[] p = line.substring(3).split("\\|");
                        Ejercicio ej = buscarEjercicioPorId(ejercicios, Integer.parseInt(p[0]));
                        if (ej != null) {
                            currentRutina.agregarEjercicio(new EjercicioRutina(ej, Integer.parseInt(p[1]), Integer.parseInt(p[2])));
                        }
                    }
                } else {
                    String[] p = line.split("\\|");
                    if (p.length == 3) {
                        int rutinaId = Integer.parseInt(p[0]);
                        String rutinaNombre = p[1];
                        int userId = Integer.parseInt(p[2]);

                        Rutina nuevaRutina = new Rutina(rutinaId, rutinaNombre, userId);
                        currentRutina = nuevaRutina;
                        
                        usuarios.stream()
                                .filter(u -> u.getId() == userId)
                                .findFirst()
                                .ifPresent(owner -> owner.guardarRutina(nuevaRutina));
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar rutinas");
        }
    }

    public static void guardarEjercicios(List<Ejercicio> ejercicios) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(EJERCICIOS_FILE))) {
            for (Ejercicio e : ejercicios) {
                pw.println(
                        e.getId() + "|" +
                                e.getNombre() + "|" +
                                e.getTipoMusculo().name() + "|" +
                                e.getDificultad().name() + "|" +
                                e.getDescripcion().replace("|", " ")
                );
            }
        } catch (IOException e) {
            System.out.println("Error al guardar ejercicios");
        }
    }

    public static List<Ejercicio> cargarEjercicios() {
        List<Ejercicio> ejercicios = new ArrayList<>();
        File file = new File(EJERCICIOS_FILE);
        if (!file.exists()) return ejercicios;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] partes = line.split("\\|", 5);
                if (partes.length < 5) {
                    System.out.println("Línea inválida en ejercicios.txt: " + line);
                    continue;
                }

                try {
                    int id = Integer.parseInt(partes[0].trim());
                    String nombre = partes[1].trim();
                    TipoMusculo tipo = TipoMusculo.valueOf(partes[2].trim());
                    Dificultad dificultad = Dificultad.valueOf(partes[3].trim());
                    String descripcion = partes[4].trim();

                    ejercicios.add(new Ejercicio(id, nombre, tipo, descripcion, dificultad));
                } catch (NumberFormatException e) {
                    System.out.println("ID inválido: " + partes[0]);
                } catch (IllegalArgumentException e) {
                    System.out.println("Enum inválido en línea: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer ejercicios.txt: " + e.getMessage());
        }
        return ejercicios;
    }

    private static Ejercicio buscarEjercicioPorId(List<Ejercicio> lista, int id) {
        return lista.stream().filter(e -> e.getId() == id).findFirst().orElse(null);
    }
}