package estructuras;

public class ListaEnlazada<T> {
    private NodoLista<T> cabeza;
    private int tamanio;

    public ListaEnlazada() {
        this.cabeza = null;
        this.tamanio = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void agregarAlFinal(T dato) {
        NodoLista<T> nuevo = new NodoLista<>(dato);
        if (estaVacia()) {
            cabeza = nuevo;
        } else {
            NodoLista<T> actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamanio++;
    }

    public void agregarAlInicio(T dato) {
        NodoLista<T> nuevo = new NodoLista<>(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        tamanio++;
    }

    public T obtener(int indice) {
        if (indice < 0 || indice >= tamanio) return null;
        NodoLista<T> actual = cabeza;
        for (int i = 0; i < indice; i++) {
            actual = actual.siguiente;
        }
        return actual.dato;
    }

    public boolean eliminar(T dato) {
        if (estaVacia()) return false;

        if (cabeza.dato.equals(dato)) {
            cabeza = cabeza.siguiente;
            tamanio--;
            return true;
        }

        NodoLista<T> actual = cabeza;
        while (actual.siguiente != null) {
            if (actual.siguiente.dato.equals(dato)) {
                actual.siguiente = actual.siguiente.siguiente;
                tamanio--;
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    public boolean contiene(T dato) {
        NodoLista<T> actual = cabeza;
        while (actual != null) {
            if (actual.dato.equals(dato)) return true;
            actual = actual.siguiente;
        }
        return false;
    }

    public void mostrar() {
        if (estaVacia()) {
            System.out.println("  (vacío)");
            return;
        }
        NodoLista<T> actual = cabeza;
        while (actual != null) {
            System.out.print("  -> " + actual.dato);
            actual = actual.siguiente;
        }
        System.out.println();
    }

    public NodoLista<T> getCabeza() {
        return cabeza;
    }
}