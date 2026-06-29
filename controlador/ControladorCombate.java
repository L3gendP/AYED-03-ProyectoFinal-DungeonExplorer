package controlador;

import modelo.Enemigo;
import modelo.Heroe;
import modelo.Objeto;
import modelo.TipoObjeto;
import estructuras.ColaPrioridad;
import estructuras.ListaEnlazada;
import estructuras.NodoLista;
import vista.Consola;

public class ControladorCombate {

    private Consola consola;

    public ControladorCombate(Consola consola) {
        this.consola = consola;
    }

    public boolean ejecutarCombate(Heroe heroe, Enemigo enemigo) {
        consola.mostrarOrdenTurnos(heroe, enemigo);

        while (heroe.estaVivo() && enemigo.estaVivo()) {

            // Construir cola de prioridad con heroe y enemigo
            ColaPrioridad<Object> turnos = new ColaPrioridad<>(2);
            turnos.insertar(heroe, heroe.getVelocidad());
            turnos.insertar(enemigo, enemigo.getVelocidad());

            // Procesar turno del héroe
            Object primero = turnos.extraerMaximo();
            if (primero == heroe) {
                boolean sigueVivo = turnoHeroe(heroe, enemigo);
                if (!sigueVivo) break;
                if (enemigo.estaVivo()) turnoEnemigo(heroe, enemigo);
            } else {
                turnoEnemigo(heroe, enemigo);
                if (heroe.estaVivo()) {
                    boolean sigueVivo = turnoHeroe(heroe, enemigo);
                    if (!sigueVivo) break;
                }
            }

            consola.separadorDelgado();
        }

        if (!heroe.estaVivo()) {
            consola.mostrarHeroeDerotado(heroe);
            return false;
        }

        consola.mostrarEnemigoderrotado(enemigo);
        return true;
    }

    private boolean turnoHeroe(Heroe heroe, Enemigo enemigo) {
        consola.mostrarMenuCombate(heroe, enemigo);
        int accion = consola.leerEnteroEnRango("  Tu accion: ", 1, 4);

        switch (accion) {
            case 1:
                // Ataque normal
                int danio = heroe.getAtaque();
                int danioReal = danio - enemigo.getDefensa();
                if (danioReal < 1) danioReal = 1;
                enemigo.recibirDanio(danio);
                consola.mostrarAtaqueHeroe(heroe, enemigo, danioReal);
                break;

            case 2:
                // Habilidad 1
                if (heroe.getHabilidadActiva1() == null) {
                    consola.mostrarMensaje("  No tienes habilidad en el slot 1.");
                } else if (heroe.getMana() < heroe.getHabilidadActiva1().getCostoMana()) {
                    consola.mostrarMensaje("  No tienes suficiente mana. Ataque normal.");
                    enemigo.recibirDanio(heroe.getAtaque());
                    consola.mostrarAtaqueHeroe(heroe, enemigo, heroe.getAtaque());
                } else {
                    heroe.usarHabilidad(1, enemigo);
                }
                break;

            case 3:
                // Habilidad 2
                if (heroe.getHabilidadActiva2() == null) {
                    consola.mostrarMensaje("  No tienes habilidad en el slot 2.");
                } else if (heroe.getMana() < heroe.getHabilidadActiva2().getCostoMana()) {
                    consola.mostrarMensaje("  No tienes suficiente mana. Ataque normal.");
                    enemigo.recibirDanio(heroe.getAtaque());
                    consola.mostrarAtaqueHeroe(heroe, enemigo, heroe.getAtaque());
                } else {
                    heroe.usarHabilidad(2, enemigo);
                }
                break;

            case 4:
                // Usar poción
                boolean usada = seleccionarYUsarPocion(heroe);
                if (!usada) {
                    consola.mostrarMensaje("  No usaste ninguna poción. Pierdes el turno.");
                }
                break;
        }

        if (!enemigo.estaVivo()) {
            consola.mostrarEnemigoderrotado(enemigo);
            return false;
        }
        return true;
    }

    private void turnoEnemigo(Heroe heroe, Enemigo enemigo) {
        if (!enemigo.estaVivo()) return;
        int danio = enemigo.getAtaque();
        int danioReal = danio - heroe.getDefensa();
        if (danioReal < 1) danioReal = 1;
        heroe.recibirDanio(danio);
        consola.mostrarAtaqueEnemigo(enemigo, heroe, danioReal);
    }

    private boolean seleccionarYUsarPocion(Heroe heroe) {
        consola.mostrarPocionesDisponibles(heroe);

        ListaEnlazada<Objeto> inventario = heroe.getInventario();
        if (inventario.estaVacia()) return false;

        // Recolectar solo pociones
        ListaEnlazada<Objeto> pociones = new ListaEnlazada<>();
        NodoLista<Objeto> actual = inventario.getCabeza();
        while (actual != null) {
            if (actual.dato.getTipo() == TipoObjeto.POCION_VIDA ||
                actual.dato.getTipo() == TipoObjeto.POCION_MANA) {
                pociones.agregarAlFinal(actual.dato);
            }
            actual = actual.siguiente;
        }

        if (pociones.estaVacia()) {
            consola.mostrarMensaje("  No tienes pociones disponibles.");
            return false;
        }

        int opcion = consola.leerEnteroEnRango(
                "  Elige poción (1-" + pociones.getTamanio() + ") o 0 para cancelar: ",
                0, pociones.getTamanio());

        if (opcion == 0) return false;

        Objeto pocion = pociones.obtener(opcion - 1);
        return heroe.usarPocion(pocion);
    }
}