package modelo;

public class Objeto implements Comparable<Objeto> {
    private int id;
    private String nombre;
    private TipoObjeto tipo;
    private int bonusDefensa;
    private int bonusVida;
    private int bonusMana;

    public Objeto(int id, String nombre, TipoObjeto tipo, int bonusDefensa, int bonusVida, int bonusMana) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.bonusDefensa = bonusDefensa;
        this.bonusVida = bonusVida;
        this.bonusMana = bonusMana;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public TipoObjeto getTipo() { return tipo; }
    public int getBonusDefensa() { return bonusDefensa; }
    public int getBonusVida() { return bonusVida; }
    public int getBonusMana() { return bonusMana; }

    @Override
    public int compareTo(Objeto otro) {
        return Integer.compare(this.id, otro.id);
    }

    @Override
    public String toString() {
        String detalle = "";
        switch (tipo) {
            case ARMADURA:
                detalle = "DEF: +" + bonusDefensa;
                break;
            case POCION_VIDA:
                detalle = "VIDA: +" + bonusVida;
                break;
            case POCION_MANA:
                detalle = "MANA: +" + bonusMana;
                break;
        }
        return "[" + id + "] " + nombre + " (" + tipo + ") | " + detalle;
    }
}