package modelo;

public class Guerrero extends Heroe {

    public Guerrero(String nombre) {
        super(nombre, "Guerrero", 150, 25, 15, 60, 1);
        inicializarHabilidades();
    }

    private void inicializarHabilidades() {
        Habilidad golpeBrutal = new Habilidad(1, "Golpe Brutal",
                "Un golpe devastador que ignora parte de la defensa enemiga.", 40, 20, "Guerrero");
        Habilidad escudoFerreo = new Habilidad(2, "Escudo Férreo",
                "Aumenta la defensa temporalmente y contraataca.", 15, 15, "Guerrero");

        arbolHabilidades.insertar(golpeBrutal);
        arbolHabilidades.insertar(escudoFerreo);

        habilidadActiva1 = golpeBrutal;
        habilidadActiva2 = escudoFerreo;
    }
}