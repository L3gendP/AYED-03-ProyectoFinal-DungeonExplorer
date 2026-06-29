package modelo;

public class Mago extends Heroe {

    public Mago(String nombre) {
        super(nombre, "Mago", 90, 35, 5, 120, 1);
        inicializarHabilidades();
    }

    private void inicializarHabilidades() {
        Habilidad bolaFuego = new Habilidad(3, "Bola de Fuego",
                "Lanza una esfera de fuego que quema al enemigo.", 55, 30, "Mago");
        Habilidad escudoArcano = new Habilidad(4, "Escudo Arcano",
                "Crea un escudo mágico que absorbe el próximo golpe.", 10, 20, "Mago");

        arbolHabilidades.insertar(bolaFuego);
        arbolHabilidades.insertar(escudoArcano);

        habilidadActiva1 = bolaFuego;
        habilidadActiva2 = escudoArcano;
    }
}