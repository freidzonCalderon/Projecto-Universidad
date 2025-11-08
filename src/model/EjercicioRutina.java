package model;

public class EjercicioRutina {
    private final Ejercicio ejercicioBase;
    private final Integer sets;
    private final Integer repeticiones;

    public EjercicioRutina(Ejercicio ejercicioBase, Integer sets, Integer repeticiones) {
        this.ejercicioBase = ejercicioBase;
        this.sets = sets;
        this.repeticiones = repeticiones;
    }

    @Override
    public String toString() {
        return String.format("%s - %d sets x %d reps",
                ejercicioBase.getNombre(), sets, repeticiones);
    }

    public Ejercicio getEjercicioBase() { return ejercicioBase; }
    public Integer getSets() { return sets; }
    public Integer getRepeticiones() { return repeticiones; }
}