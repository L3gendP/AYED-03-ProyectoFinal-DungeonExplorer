package vista;

import modelo.Enemigo;
import modelo.Habilidad;
import modelo.Heroe;
import modelo.Objeto;
import estructuras.ListaEnlazada;
import estructuras.NodoLista;
import java.util.Scanner;

public class Consola {

    private Scanner scanner;

    public Consola() {
        this.scanner = new Scanner(System.in);
    }

    // ── Entrada ─────────────────────────────────────────
    public String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    public int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("  Entrada inválida. Ingresa un número.");
            }
        }
    }

    public int leerEnteroEnRango(String mensaje, int min, int max) {
        while (true) {
            int valor = leerEntero(mensaje);
            if (valor >= min && valor <= max) return valor;
            System.out.println("  Opción inválida. Ingresa un número entre " + min + " y " + max + ".");
        }
    }

    // ── Separadores ─────────────────────────────────────
    public void separador() {
        System.out.println("============================================");
    }

    public void separadorDelgado() {
        System.out.println("--------------------------------------------");
    }

    public void lineaEnBlanco() {
        System.out.println();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    // ── Pantalla de bienvenida ───────────────────────────
    public void mostrarBienvenida() {
        separador();
        System.out.println("       DUNGEON EXPLORER - RPG CONSOLA       ");
        separador();
        System.out.println("  Aventurero, la mazmorra te espera...");
        System.out.println("  Sobrevive 5 pisos y derrota a los jefes.");
        separador();
        lineaEnBlanco();
    }

    // ── Selección de clase ───────────────────────────────
    public void mostrarMenuClases() {
        separador();
        System.out.println("         ELIGE TU CLASE DE HEROE            ");
        separador();
        System.out.println("  1. Guerrero");
        System.out.println("     HP: 150 | ATQ: 25 | DEF: 15 | Mana: 60");
        System.out.println("     Habilidades: Golpe Brutal, Escudo Ferreo");
        separadorDelgado();
        System.out.println("  2. Mago");
        System.out.println("     HP: 90  | ATQ: 35 | DEF: 5  | Mana: 120");
        System.out.println("     Habilidades: Bola de Fuego, Escudo Arcano");
        separadorDelgado();
        System.out.println("  3. Arquero");
        System.out.println("     HP: 110 | ATQ: 30 | DEF: 10 | Mana: 80");
        System.out.println("     Habilidades: Lluvia de Flechas, Trampa Explosiva");
        separador();
    }

    // ── Estado del héroe ────────────────────────────────
    public void mostrarEstadoHeroe(Heroe heroe) {
        separador();
        System.out.println("  HEROE: " + heroe.getNombre() + " (" + heroe.getClase() + ")");
        separadorDelgado();
        System.out.println("  HP   : " + heroe.getVida() + "/" + heroe.getVidaMax());
        System.out.println("  Mana : " + heroe.getMana() + "/" + heroe.getManaMax());
        System.out.println("  ATQ  : " + heroe.getAtaque());
        System.out.println("  DEF  : " + heroe.getDefensa());
        System.out.println("  VEL  : " + heroe.getVelocidad());
        System.out.println("  Nivel: " + heroe.getNivel());
        separadorDelgado();
        System.out.println("  Armadura equipada: " +
                (heroe.getArmaduraEquipada() != null ? heroe.getArmaduraEquipada().getNombre() : "Ninguna"));
        separadorDelgado();
        System.out.println("  Habilidades activas:");
        System.out.println("    [1] " + (heroe.getHabilidadActiva1() != null
                ? heroe.getHabilidadActiva1().getNombre() + " (Mana: " + heroe.getHabilidadActiva1().getCostoMana() + ")"
                : "Vacío"));
        System.out.println("    [2] " + (heroe.getHabilidadActiva2() != null
                ? heroe.getHabilidadActiva2().getNombre() + " (Mana: " + heroe.getHabilidadActiva2().getCostoMana() + ")"
                : "Vacío"));
        separador();
    }

    // ── Inventario ──────────────────────────────────────
    public void mostrarInventario(Heroe heroe) {
        separador();
        System.out.println("  INVENTARIO DE " + heroe.getNombre().toUpperCase());
        separadorDelgado();
        ListaEnlazada<Objeto> inv = heroe.getInventario();
        if (inv.estaVacia()) {
            System.out.println("  (inventario vacío)");
        } else {
            NodoLista<Objeto> actual = inv.getCabeza();
            int i = 1;
            while (actual != null) {
                System.out.println("  " + i + ". " + actual.dato);
                actual = actual.siguiente;
                i++;
            }
        }
        separador();
    }

    // ── Árbol de habilidades ────────────────────────────
    public void mostrarArbolHabilidades(Heroe heroe) {
        separador();
        System.out.println("  ARBOL DE HABILIDADES - " + heroe.getNombre().toUpperCase());
        separadorDelgado();
        heroe.getArbolHabilidades().mostrarArbol();
        separadorDelgado();
        System.out.println("  Habilidades en orden:");
        heroe.getArbolHabilidades().enOrden();
        separador();
    }

    // ── Sala y enemigos ─────────────────────────────────
    public void mostrarEntradaSala(int piso, int sala) {
        separador();
        System.out.println("  PISO " + piso + "  |  SALA " + sala);
        separador();
    }

    public void mostrarEnemigo(Enemigo enemigo) {
        System.out.println("  " + enemigo);
    }

    public void mostrarJefe(Enemigo jefe) {
        separador();
        System.out.println("  ¡¡ JEFE DEL PISO !! -> " + jefe.getNombre());
        separador();
    }

    // ── Menú de combate ─────────────────────────────────
    public void mostrarMenuCombate(Heroe heroe, Enemigo enemigo) {
        separador();
        System.out.println("  COMBATE");
        separadorDelgado();
        System.out.println("  " + heroe);
        System.out.println("  vs");
        System.out.println("  " + enemigo);
        separadorDelgado();
        System.out.println("  Acciones:");
        System.out.println("  1. Atacar");
        System.out.println("  2. Usar Habilidad 1: " + (heroe.getHabilidadActiva1() != null
                ? heroe.getHabilidadActiva1().getNombre() + " (Mana: " + heroe.getHabilidadActiva1().getCostoMana() + ")"
                : "Vacío"));
        System.out.println("  3. Usar Habilidad 2: " + (heroe.getHabilidadActiva2() != null
                ? heroe.getHabilidadActiva2().getNombre() + " (Mana: " + heroe.getHabilidadActiva2().getCostoMana() + ")"
                : "Vacío"));
        System.out.println("  4. Usar Poción del inventario");
        separadorDelgado();
        System.out.println("  Mana actual: " + heroe.getMana() + "/" + heroe.getManaMax());
        separador();
    }

    // ── Orden de turnos ─────────────────────────────────
    public void mostrarOrdenTurnos(Heroe heroe, Enemigo enemigo) {
        separadorDelgado();
        System.out.println("  Orden de turnos:");
        if (heroe.getVelocidad() >= enemigo.getVelocidad()) {
            System.out.println("    1. " + heroe.getNombre() + " (VEL: " + heroe.getVelocidad() + ")");
            System.out.println("    2. " + enemigo.getNombre() + " (VEL: " + enemigo.getVelocidad() + ")");
        } else {
            System.out.println("    1. " + enemigo.getNombre() + " (VEL: " + enemigo.getVelocidad() + ")");
            System.out.println("    2. " + heroe.getNombre() + " (VEL: " + heroe.getVelocidad() + ")");
        }
        separadorDelgado();
    }

    // ── Resultados de combate ───────────────────────────
    public void mostrarAtaqueHeroe(Heroe heroe, Enemigo enemigo, int danio) {
        System.out.println("  " + heroe.getNombre() + " ataca a " + enemigo.getNombre()
                + " causando " + danio + " de daño. (HP enemigo: " + enemigo.getVida() + ")");
    }

    public void mostrarAtaqueEnemigo(Enemigo enemigo, Heroe heroe, int danio) {
        System.out.println("  " + enemigo.getNombre() + " ataca a " + heroe.getNombre()
                + " causando " + danio + " de daño. (HP heroe: " + heroe.getVida() + ")");
    }

    public void mostrarEnemigoderrotado(Enemigo enemigo) {
        System.out.println("  ¡" + enemigo.getNombre() + " ha sido derrotado!");
    }

    public void mostrarHeroeDerotado(Heroe heroe) {
        separador();
        System.out.println("  ¡" + heroe.getNombre() + " ha caído en combate!");
        System.out.println("            GAME OVER");
        separador();
    }

    // ── Recompensas y habilidades ───────────────────────
    public void mostrarRecompensa(Objeto objeto) {
        separadorDelgado();
        System.out.println("  ¡Recompensa obtenida!: " + objeto);
        separadorDelgado();
    }

    public void mostrarNuevaHabilidad(Habilidad habilidad) {
        separador();
        System.out.println("  ¡NUEVA HABILIDAD DESBLOQUEADA!");
        System.out.println("  " + habilidad);
        separador();
    }

    public void mostrarMenuCambioHabilidad(Heroe heroe, Habilidad nueva) {
        separador();
        System.out.println("  ¿Deseas equipar la nueva habilidad?");
        separadorDelgado();
        System.out.println("  Nueva: " + nueva.getNombre() + " (Mana: " + nueva.getCostoMana() + ")");
        separadorDelgado();
        System.out.println("  1. Reemplazar Habilidad 1: " +
                (heroe.getHabilidadActiva1() != null ? heroe.getHabilidadActiva1().getNombre() : "Vacío"));
        System.out.println("  2. Reemplazar Habilidad 2: " +
                (heroe.getHabilidadActiva2() != null ? heroe.getHabilidadActiva2().getNombre() : "Vacío"));
        System.out.println("  3. Guardar en árbol sin equipar");
        separador();
    }

    // ── Menú entre salas ────────────────────────────────
    public void mostrarMenuEntreSalas(Heroe heroe) {
        separador();
        System.out.println("  ¿Qué deseas hacer antes de continuar?");
        separadorDelgado();
        System.out.println("  1. Ver estado del héroe");
        System.out.println("  2. Ver inventario");
        System.out.println("  3. Equipar armadura del inventario");
        System.out.println("  4. Ver árbol de habilidades");
        System.out.println("  5. Continuar");
        separador();
    }

    // ── Menú selección de poción ─────────────────────────
    public void mostrarPocionesDisponibles(Heroe heroe) {
        separador();
        System.out.println("  POCIONES EN INVENTARIO:");
        separadorDelgado();
        ListaEnlazada<Objeto> inv = heroe.getInventario();
        NodoLista<Objeto> actual = inv.getCabeza();
        int i = 1;
        boolean hayPociones = false;
        while (actual != null) {
            if (actual.dato.getTipo() == modelo.TipoObjeto.POCION_VIDA ||
                actual.dato.getTipo() == modelo.TipoObjeto.POCION_MANA) {
                System.out.println("  " + i + ". " + actual.dato);
                hayPociones = true;
            }
            actual = actual.siguiente;
            i++;
        }
        if (!hayPociones) System.out.println("  No tienes pociones.");
        separador();
    }

    // ── Fin del juego ───────────────────────────────────
    public void mostrarVictoria(Heroe heroe) {
        separador();
        System.out.println("  ¡FELICIDADES, " + heroe.getNombre().toUpperCase() + "!");
        System.out.println("  Has conquistado la mazmorra completa.");
        System.out.println("  Eres el verdadero campeon del Dungeon Explorer.");
        separador();
    }

    public void mostrarPisoCompletado(int piso) {
        separador();
        System.out.println("  ¡PISO " + piso + " COMPLETADO!");
        System.out.println("  El mana se ha recuperado por completo.");
        separador();
    }
}