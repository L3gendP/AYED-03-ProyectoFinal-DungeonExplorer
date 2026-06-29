package estructuras;

public class Cola<T> {
    private NodoCola<T> frente;
    private NodoCola<T> final_;
    private int tamanio;

    public Cola() {
        this.frente = null;
        this.final_ = null;
        this.tamanio = 0;
    }

    public boolean estaVacia() {
        return tamanio == 0;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void encolar(T dato) {
        NodoCola<T> nuevo = new NodoCola<>(dato);
        if (estaVacia()) {
            frente = nuevo;
            final_ = nuevo;
        } else {
            final_.siguiente = nuevo;
            final_ = nuevo;
        }
        tamanio++;
    }

    public T desencolar() {
        if (estaVacia()) return null;
        T dato = frente.dato;
        frente = frente.siguiente;
        if (frente == null) final_ = null;
        tamanio--;
        return dato;
    }

    public T verFrente() {
        if (estaVacia()) return null;
        return frente.dato;
    }

    public void mostrar() {
        if (estaVacia()) {
            System.out.println("  (vacía)");
            return;
        }
        NodoCola<T> actual = frente;
        while (actual != null) {
            System.out.print("  [" + actual.dato + "]");
            if (actual.siguiente != null) System.out.print(" -> ");
            actual = actual.siguiente;
        }
        System.out.println();
    }
}