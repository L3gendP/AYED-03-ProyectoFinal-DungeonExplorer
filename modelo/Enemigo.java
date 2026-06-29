package modelo;

public class Enemigo {
    private String nombre;
    private String tipo; // "normal" o "jefe"
    private int vida;
    private int vidaMax;
    private int ataque;
    private int defensa;
    private int nivel;
    private Objeto recompensa; // puede ser null

    public Enemigo(String nombre, String tipo, int vida, int ataque, int defensa, int nivel, Objeto recompensa) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.vida = vida;
        this.vidaMax = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.nivel = nivel;
        this.recompensa = recompensa;
    }

    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public int getVida() { return vida; }
    public int getVidaMax() { return vidaMax; }
    public int getAtaque() { return ataque; }
    public int getDefensa() { return defensa; }
    public int getNivel() { return nivel; }
    public int getVelocidad() { return nivel * 10; }
    public Objeto getRecompensa() { return recompensa; }
    public boolean estaVivo() { return vida > 0; }
    public boolean esJefe() { return tipo.equals("jefe"); }

    public void recibirDanio(int danio) {
        int danioReal = danio - defensa;
        if (danioReal < 1) danioReal = 1;
        vida -= danioReal;
        if (vida < 0) vida = 0;
    }

    @Override
    public String toString() {
        return nombre + " [HP: " + vida + "/" + vidaMax + " | ATQ: " + ataque + " | DEF: " + defensa + " | VEL: " + getVelocidad() + "]";
    }
}