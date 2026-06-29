package modelo;

public class Arquero extends Heroe {

    public Arquero(String nombre) {
        super(nombre, "Arquero", 110, 30, 10, 80, 1);
        inicializarHabilidades();
    }

    private void inicializarHabilidades() {
        Habilidad lluviaFlechas = new Habilidad(5, "Lluvia de Flechas",
                "Dispara múltiples flechas al enemigo en rápida sucesión.", 45, 25, "Arquero");
        Habilidad trampaExplosiva = new Habilidad(6, "Trampa Explosiva",
                "Coloca una trampa que explota al paso del enemigo.", 50, 30, "Arquero");

        arbolHabilidades.insertar(lluviaFlechas);
        arbolHabilidades.insertar(trampaExplosiva);

        habilidadActiva1 = lluviaFlechas;
        habilidadActiva2 = trampaExplosiva;
    }
}