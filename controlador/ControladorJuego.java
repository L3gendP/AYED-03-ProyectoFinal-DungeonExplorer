package controlador;

import modelo.Arquero;
import modelo.Guerrero;
import modelo.Heroe;
import modelo.Mago;
import vista.Consola;

public class ControladorJuego {

    private Consola consola;
    private ControladorCombate controladorCombate;
    private ControladorMazmorra controladorMazmorra;
    private Heroe heroe;

    public ControladorJuego() {
        this.consola = new Consola();
        this.controladorCombate = new ControladorCombate(consola);
        this.controladorMazmorra = new ControladorMazmorra(consola, controladorCombate);
    }

    public void iniciar() {
        consola.mostrarBienvenida();
        crearHeroe();
        consola.mostrarEstadoHeroe(heroe);
        consola.leerTexto("  Presiona Enter para entrar a la mazmorra...");

        boolean victoria = controladorMazmorra.ejecutarMazmorra(heroe);

        if (victoria) {
            consola.mostrarVictoria(heroe);
        }
    }

    private void crearHeroe() {
        String nombre = consola.leerTexto("  Ingresa el nombre de tu heroe: ");
        while (nombre.isEmpty()) {
            consola.mostrarMensaje("  El nombre no puede estar vacío.");
            nombre = consola.leerTexto("  Ingresa el nombre de tu heroe: ");
        }

        consola.mostrarMenuClases();
        int clase = consola.leerEnteroEnRango("  Elige tu clase (1-3): ", 1, 3);

        switch (clase) {
            case 1:
                heroe = new Guerrero(nombre);
                break;
            case 2:
                heroe = new Mago(nombre);
                break;
            case 3:
                heroe = new Arquero(nombre);
                break;
        }

        consola.mostrarMensaje("\n  ¡" + heroe.getNombre() + " el " + heroe.getClase() + " ha nacido!");
    }
}