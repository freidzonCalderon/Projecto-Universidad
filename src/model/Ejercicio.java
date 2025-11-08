package model;

public class Ejercicio {
    private final Integer id;
    private final String nombre;
    private final TipoMusculo tipoMusculo;
    private final String descripcion;
    private final Dificultad dificultad;

    public Ejercicio(Integer id, String nombre, TipoMusculo tipoMusculo,
                     String descripcion, Dificultad dificultad) {
        this.id = id;
        this.nombre = nombre;
        this.tipoMusculo = tipoMusculo;
        this.descripcion = descripcion;
        this.dificultad = dificultad;
    }

    @Override
    public String toString() {
        return nombre;
    }
    public Integer getId() { return id; }
    public String getNombre() { return nombre; }
    public TipoMusculo getTipoMusculo() { return tipoMusculo; }
    public Dificultad getDificultad() { return dificultad; }
    public String getDescripcion() { return descripcion; }
}