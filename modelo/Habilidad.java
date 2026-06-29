package modelo;

public class Habilidad implements Comparable<Habilidad> {
    private int id;
    private String nombre;
    private String descripcion;
    private int poder;
    private int costoMana;
    private String claseCorrespondiente; // "Guerrero", "Mago", "Arquero"

    public Habilidad(int id, String nombre, String descripcion, int poder, int costoMana, String claseCorrespondiente) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.poder = poder;
        this.costoMana = costoMana;
        this.claseCorrespondiente = claseCorrespondiente;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public int getPoder() { return poder; }
    public int getCostoMana() { return costoMana; }
    public String getClaseCorrespondiente() { return claseCorrespondiente; }

    @Override
    public int compareTo(Habilidad otra) {
        return Integer.compare(this.id, otra.id);
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nombre + " | Poder: " + poder + " | Mana: " + costoMana + " | Clase: " + claseCorrespondiente;
    }
}
