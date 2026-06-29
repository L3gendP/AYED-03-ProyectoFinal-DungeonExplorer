package estructuras;

public class ColaPrioridad<T> {
    private EntradaPrioridad<T>[] heap;
    private int tamanio;
    private int capacidad;

    @SuppressWarnings("unchecked")
    public ColaPrioridad(int capacidad) {
        this.capacidad = capacidad;
        this.heap = new EntradaPrioridad[capacidad];
        this.tamanio = 0;
    }

    public boolean estaVacia() {
        return tamanio == 0;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void insertar(T dato, int prioridad) {
        if (tamanio == capacidad) {
            System.out.println("Cola de prioridad llena.");
            return;
        }
        heap[tamanio] = new EntradaPrioridad<>(dato, prioridad);
        int i = tamanio;
        tamanio++;

        while (i > 0) {
            int padre = (i - 1) / 2;
            if (heap[i].prioridad > heap[padre].prioridad) {
                intercambiar(i, padre);
                i = padre;
            } else {
                break;
            }
        }
    }

    public T extraerMaximo() {
        if (estaVacia()) return null;
        T dato = heap[0].dato;
        heap[0] = heap[tamanio - 1];
        heap[tamanio - 1] = null;
        tamanio--;

        int i = 0;
        while (true) {
            int izq = 2 * i + 1;
            int der = 2 * i + 2;
            int mayor = i;

            if (izq < tamanio && heap[izq].prioridad > heap[mayor].prioridad) mayor = izq;
            if (der < tamanio && heap[der].prioridad > heap[mayor].prioridad) mayor = der;
            if (mayor == i) break;

            intercambiar(i, mayor);
            i = mayor;
        }
        return dato;
    }

    public T verMaximo() {
        if (estaVacia()) return null;
        return heap[0].dato;
    }

    private void intercambiar(int i, int j) {
        EntradaPrioridad<T> temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    public void mostrarOrden() {
        if (estaVacia()) {
            System.out.println("  (vacía)");
            return;
        }
        // Copia para no modificar el heap original
        ColaPrioridad<T> copia = new ColaPrioridad<>(capacidad);
        for (int i = 0; i < tamanio; i++) {
            copia.insertar(heap[i].dato, heap[i].prioridad);
        }
        int turno = 1;
        while (!copia.estaVacia()) {
            T dato = copia.extraerMaximo();
            System.out.println("  Turno " + turno + ": " + dato);
            turno++;
        }
    }
}