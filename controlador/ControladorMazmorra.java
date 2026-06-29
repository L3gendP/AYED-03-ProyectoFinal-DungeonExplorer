package controlador;

import estructuras.Cola;
import modelo.Enemigo;
import modelo.Habilidad;
import modelo.Heroe;
import modelo.Objeto;
import modelo.TipoObjeto;
import vista.Consola;

public class ControladorMazmorra {

    private Consola consola;
    private ControladorCombate controladorCombate;

    // Habilidades desbloqueables por jefe (una por piso)
    private Habilidad[] habilidadesPorJefe;

    // Objetos recompensa por jefe
    private Objeto[] recompensasPorJefe;

    public ControladorMazmorra(Consola consola, ControladorCombate controladorCombate) {
        this.consola = consola;
        this.controladorCombate = controladorCombate;
        inicializarRecompensas();
    }

    private void inicializarRecompensas() {
        // Habilidades que se desbloquean al derrotar a cada jefe (piso 1-5)
        habilidadesPorJefe = new Habilidad[]{
            new Habilidad(7,  "Golpe Sismico",   "Golpe que sacude la tierra.",           50, 25, "Guerrero"),
            new Habilidad(8,  "Rayo de Hielo",   "Congela al enemigo reduciendo su vel.", 55, 30, "Mago"),
            new Habilidad(9,  "Flecha Perforante","Ignora completamente la defensa.",      60, 35, "Arquero"),
            new Habilidad(10, "Grito de Guerra",  "Aumenta el ataque del héroe.",          45, 20, "Guerrero"),
            new Habilidad(11, "Nova Arcana",      "Explosion magica devastadora.",         80, 50, "Mago")
        };

        // Objetos recompensa por derrotar jefes
        recompensasPorJefe = new Objeto[]{
            new Objeto(1, "Armadura de Cuero",   TipoObjeto.ARMADURA,    8,  0,  0),
            new Objeto(2, "Pocion de Vida Mayor", TipoObjeto.POCION_VIDA, 0,  60, 0),
            new Objeto(3, "Armadura de Hierro",  TipoObjeto.ARMADURA,    15, 0,  0),
            new Objeto(4, "Pocion de Mana Mayor", TipoObjeto.POCION_MANA, 0,  0,  70),
            new Objeto(5, "Armadura de Dragon",  TipoObjeto.ARMADURA,    25, 0,  0)
        };
    }

    public boolean ejecutarMazmorra(Heroe heroe) {
        for (int piso = 1; piso <= 5; piso++) {
            boolean pisoCompletado = ejecutarPiso(heroe, piso);
            if (!pisoCompletado) return false;

            // Recuperar mana al completar el piso
            heroe.recuperarMana();
            consola.mostrarPisoCompletado(piso);

            if (piso < 5) {
                consola.mostrarMensaje("  Preparate para el piso " + (piso + 1) + "...");
                consola.leerTexto("  Presiona Enter para continuar...");
            }
        }
        return true;
    }

    private boolean ejecutarPiso(Heroe heroe, int piso) {
        for (int sala = 1; sala <= 3; sala++) {
            consola.mostrarEntradaSala(piso, sala);

            // Sala 3 siempre es el jefe
            boolean esJefe = (sala == 3);
            Cola<Enemigo> colaEnemigos = generarEnemigos(piso, esJefe);

            boolean salaCompletada = ejecutarSala(heroe, colaEnemigos, piso, sala, esJefe);
            if (!salaCompletada) return false;

            // Si derrotó al jefe, dar recompensas
            if (esJefe) {
                manejarRecompensaJefe(heroe, piso);
            }

            // Menú entre salas (excepto al final del piso)
            if (sala < 3) {
                menuEntreSalas(heroe);
            }
        }
        return true;
    }

    private boolean ejecutarSala(Heroe heroe, Cola<Enemigo> colaEnemigos, int piso, int sala, boolean esJefe) {
        consola.mostrarMensaje("  Enemigos en la sala:");
        colaEnemigos.mostrar();
        consola.lineaEnBlanco();

        while (!colaEnemigos.estaVacia()) {
            Enemigo enemigo = colaEnemigos.desencolar();

            if (esJefe) {
                consola.mostrarJefe(enemigo);
            } else {
                consola.mostrarEnemigo(enemigo);
            }

            consola.leerTexto("  Presiona Enter para iniciar el combate...");
            boolean victoria = controladorCombate.ejecutarCombate(heroe, enemigo);

            if (!victoria) return false;

            consola.lineaEnBlanco();
        }

        consola.mostrarMensaje("  ¡Sala " + sala + " del piso " + piso + " completada!");
        return true;
    }

    private void manejarRecompensaJefe(Heroe heroe, int piso) {
        int indice = piso - 1;

        // Dar objeto recompensa
        Objeto recompensa = recompensasPorJefe[indice];
        consola.mostrarRecompensa(recompensa);
        heroe.agregarObjeto(recompensa);

        // Desbloquear habilidad
        Habilidad nuevaHabilidad = habilidadesPorJefe[indice];
        heroe.agregarHabilidad(nuevaHabilidad);
        consola.mostrarNuevaHabilidad(nuevaHabilidad);

        // Preguntar si quiere equiparla
        consola.mostrarMenuCambioHabilidad(heroe, nuevaHabilidad);
        int opcion = consola.leerEnteroEnRango("  Tu eleccion: ", 1, 3);

        switch (opcion) {
            case 1:
                heroe.equiparHabilidad(1, nuevaHabilidad);
                consola.mostrarMensaje("  Habilidad equipada en slot 1.");
                break;
            case 2:
                heroe.equiparHabilidad(2, nuevaHabilidad);
                consola.mostrarMensaje("  Habilidad equipada en slot 2.");
                break;
            case 3:
                consola.mostrarMensaje("  Habilidad guardada en el árbol sin equipar.");
                break;
        }
    }

    private void menuEntreSalas(Heroe heroe) {
        boolean continuar = false;
        while (!continuar) {
            consola.mostrarMenuEntreSalas(heroe);
            int opcion = consola.leerEnteroEnRango("  Tu eleccion: ", 1, 5);

            switch (opcion) {
                case 1:
                    consola.mostrarEstadoHeroe(heroe);
                    break;
                case 2:
                    consola.mostrarInventario(heroe);
                    break;
                case 3:
                    equiparArmaduraDesdeInventario(heroe);
                    break;
                case 4:
                    consola.mostrarArbolHabilidades(heroe);
                    break;
                case 5:
                    continuar = true;
                    break;
            }
        }
    }

    private void equiparArmaduraDesdeInventario(Heroe heroe) {
        consola.mostrarInventario(heroe);
        if (heroe.getInventario().estaVacia()) return;

        // Filtrar solo armaduras
        ListaArmaduras listaArmaduras = new ListaArmaduras();
        estructuras.NodoLista<Objeto> actual = heroe.getInventario().getCabeza();
        while (actual != null) {
            if (actual.dato.getTipo() == TipoObjeto.ARMADURA) {
                listaArmaduras.agregar(actual.dato);
            }
            actual = actual.siguiente;
        }

        if (listaArmaduras.tamanio == 0) {
            consola.mostrarMensaje("  No tienes armaduras en el inventario.");
            return;
        }

        consola.mostrarMensaje("  Armaduras disponibles:");
        for (int i = 0; i < listaArmaduras.tamanio; i++) {
            consola.mostrarMensaje("  " + (i + 1) + ". " + listaArmaduras.obtener(i));
        }

        int opcion = consola.leerEnteroEnRango(
                "  Elige armadura (1-" + listaArmaduras.tamanio + ") o 0 para cancelar: ",
                0, listaArmaduras.tamanio);

        if (opcion == 0) return;

        Objeto armadura = listaArmaduras.obtener(opcion - 1);
        heroe.equiparArmadura(armadura);
    }

    private Cola<Enemigo> generarEnemigos(int piso, boolean esJefe) {
        Cola<Enemigo> cola = new Cola<>();

        if (esJefe) {
            cola.encolar(crearJefe(piso));
        } else {
            int cantidad = 2 + (piso / 2);
            for (int i = 0; i < cantidad; i++) {
                cola.encolar(crearEnemigo(piso, i));
            }
        }
        return cola;
    }

    private Enemigo crearEnemigo(int piso, int indice) {
        String[] nombresNormales = {"Goblin", "Esqueleto", "Orco", "Zombi", "Troll"};
        String nombre = nombresNormales[piso - 1] + " " + (indice + 1);
        int vida    = 40  + (piso * 15);
        int ataque  = 10  + (piso * 5);
        int defensa = 2   + (piso * 2);
        return new Enemigo(nombre, "normal", vida, ataque, defensa, piso, null);
    }

    private Enemigo crearJefe(int piso) {
        String[] nombresJefes = {
            "Jefe Goblin",
            "Liche Oscuro",
            "Ogro Berserker",
            "Dragon Menor",
            "Senor de las Sombras"
        };
        int vida    = 120 + (piso * 40);
        int ataque  = 20  + (piso * 8);
        int defensa = 8   + (piso * 3);
        return new Enemigo(nombresJefes[piso - 1], "jefe", vida, ataque, defensa, piso, null);
    }

    // Clase auxiliar interna para manejar armaduras sin usar java.util
    private static class ListaArmaduras {
        private Objeto[] datos = new Objeto[10];
        private int tamanio = 0;

        public void agregar(Objeto o) {
            if (tamanio < datos.length) datos[tamanio++] = o;
        }

        public Objeto obtener(int i) {
            return datos[i];
        }
    }
}