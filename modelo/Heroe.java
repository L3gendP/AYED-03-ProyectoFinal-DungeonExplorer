package modelo;

import estructuras.ArbolAVL;
import estructuras.ListaEnlazada;

public abstract class Heroe {
    protected String nombre;
    protected String clase;
    protected int vida;
    protected int vidaMax;
    protected int ataque;
    protected int defensa;
    protected int nivel;
    protected int mana;
    protected int manaMax;

    // Habilidades activas en combate (máximo 2)
    protected Habilidad habilidadActiva1;
    protected Habilidad habilidadActiva2;

    // Árbol AVL con todas las habilidades desbloqueadas
    protected ArbolAVL<Habilidad> arbolHabilidades;

    // Inventario (lista enlazada de objetos)
    protected ListaEnlazada<Objeto> inventario;

    // Armadura equipada
    protected Objeto armaduraEquipada;

    public Heroe(String nombre, String clase, int vida, int ataque, int defensa, int mana, int nivel) {
        this.nombre = nombre;
        this.clase = clase;
        this.vida = vida;
        this.vidaMax = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.mana = mana;
        this.manaMax = mana;
        this.nivel = nivel;
        this.arbolHabilidades = new ArbolAVL<>();
        this.inventario = new ListaEnlazada<>();
        this.armaduraEquipada = null;
    }

    // ── Combate ─────────────────────────────────────────
    public void recibirDanio(int danio) {
        int danioReal = danio - defensa;
        if (danioReal < 1) danioReal = 1;
        vida -= danioReal;
        if (vida < 0) vida = 0;
    }

    public boolean estaVivo() { return vida > 0; }

    public int getVelocidad() { return nivel * 10; }

    // ── Habilidades ─────────────────────────────────────
    public void agregarHabilidad(Habilidad h) {
        arbolHabilidades.insertar(h);
    }

    public boolean usarHabilidad(int numero, Enemigo enemigo) {
        Habilidad habilidad = (numero == 1) ? habilidadActiva1 : habilidadActiva2;

        if (habilidad == null) {
            System.out.println("No tienes una habilidad en ese slot.");
            return false;
        }

        if (mana < habilidad.getCostoMana()) {
            System.out.println("No tienes suficiente mana para usar " + habilidad.getNombre() + ".");
            return false;
        }

        int poder = habilidad.getPoder();

        // Si la habilidad no es de la clase del héroe, daño reducido al 50%
        if (!habilidad.getClaseCorrespondiente().equals(clase)) {
            poder = poder / 2;
            System.out.println("(Habilidad de otra clase, daño reducido al 50%)");
        }

        mana -= habilidad.getCostoMana();
        enemigo.recibirDanio(ataque + poder);
        System.out.println(nombre + " usa " + habilidad.getNombre() + " causando " + (ataque + poder) + " de daño. (Mana restante: " + mana + ")");
        return true;
    }

    public boolean equiparHabilidad(int slot, Habilidad h) {
        if (slot == 1) {
            habilidadActiva1 = h;
            return true;
        } else if (slot == 2) {
            habilidadActiva2 = h;
            return true;
        }
        return false;
    }

    // ── Inventario y objetos ─────────────────────────────
    public void agregarObjeto(Objeto o) {
        inventario.agregarAlFinal(o);
        System.out.println(o.getNombre() + " agregado al inventario.");
    }

    public boolean equiparArmadura(Objeto o) {
        if (o.getTipo() != TipoObjeto.ARMADURA) {
            System.out.println("Ese objeto no es una armadura.");
            return false;
        }
        // La armadura anterior vuelve al inventario
        if (armaduraEquipada != null) {
            inventario.agregarAlFinal(armaduraEquipada);
            System.out.println(armaduraEquipada.getNombre() + " devuelta al inventario.");
        }
        armaduraEquipada = o;
        defensa += o.getBonusDefensa();
        inventario.eliminar(o);
        System.out.println(nombre + " equipa " + o.getNombre() + " (+DEF: " + o.getBonusDefensa() + ")");
        return true;
    }

    public boolean usarPocion(Objeto o) {
        if (o.getTipo() == TipoObjeto.POCION_VIDA) {
            vida = Math.min(vida + o.getBonusVida(), vidaMax);
            inventario.eliminar(o);
            System.out.println(nombre + " usa " + o.getNombre() + " y recupera " + o.getBonusVida() + " de vida. (HP: " + vida + "/" + vidaMax + ")");
            return true;
        } else if (o.getTipo() == TipoObjeto.POCION_MANA) {
            mana = Math.min(mana + o.getBonusMana(), manaMax);
            inventario.eliminar(o);
            System.out.println(nombre + " usa " + o.getNombre() + " y recupera " + o.getBonusMana() + " de mana. (Mana: " + mana + "/" + manaMax + ")");
            return true;
        }
        System.out.println("Ese objeto no es una poción.");
        return false;
    }

    public void recuperarMana() {
        mana = manaMax;
        System.out.println(nombre + " recupera todo el mana al completar el piso. (Mana: " + mana + "/" + manaMax + ")");
    }

    // ── Getters ─────────────────────────────────────────
    public String getNombre() { return nombre; }
    public String getClase() { return clase; }
    public int getVida() { return vida; }
    public int getVidaMax() { return vidaMax; }
    public int getAtaque() { return ataque; }
    public int getDefensa() { return defensa; }
    public int getNivel() { return nivel; }
    public int getMana() { return mana; }
    public int getManaMax() { return manaMax; }
    public Habilidad getHabilidadActiva1() { return habilidadActiva1; }
    public Habilidad getHabilidadActiva2() { return habilidadActiva2; }
    public ArbolAVL<Habilidad> getArbolHabilidades() { return arbolHabilidades; }
    public ListaEnlazada<Objeto> getInventario() { return inventario; }
    public Objeto getArmaduraEquipada() { return armaduraEquipada; }

    public void setNivel(int nivel) { this.nivel = nivel; }

    @Override
    public String toString() {
        return nombre + " (" + clase + ") [HP: " + vida + "/" + vidaMax +
               " | ATQ: " + ataque + " | DEF: " + defensa +
               " | Mana: " + mana + "/" + manaMax +
               " | VEL: " + getVelocidad() + "]";
    }
}
