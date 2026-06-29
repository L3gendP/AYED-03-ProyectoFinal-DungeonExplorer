package estructuras;

public class ArbolAVL<T extends Comparable<T>> {
    private NodoAVL<T> raiz;

    public ArbolAVL() {
        this.raiz = null;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    // ── Altura ──────────────────────────────────────────
    private int altura(NodoAVL<T> nodo) {
        return nodo == null ? 0 : nodo.altura;
    }

    private void actualizarAltura(NodoAVL<T> nodo) {
        nodo.altura = 1 + Math.max(altura(nodo.izquierda), altura(nodo.derecha));
    }

    // ── Balance ─────────────────────────────────────────
    private int factorBalance(NodoAVL<T> nodo) {
        return nodo == null ? 0 : altura(nodo.izquierda) - altura(nodo.derecha);
    }

    // ── Rotaciones ──────────────────────────────────────
    private NodoAVL<T> rotarDerecha(NodoAVL<T> y) {
        NodoAVL<T> x = y.izquierda;
        NodoAVL<T> t2 = x.derecha;
        x.derecha = y;
        y.izquierda = t2;
        actualizarAltura(y);
        actualizarAltura(x);
        return x;
    }

    private NodoAVL<T> rotarIzquierda(NodoAVL<T> x) {
        NodoAVL<T> y = x.derecha;
        NodoAVL<T> t2 = y.izquierda;
        y.izquierda = x;
        x.derecha = t2;
        actualizarAltura(x);
        actualizarAltura(y);
        return y;
    }

    // ── Balancear ───────────────────────────────────────
    private NodoAVL<T> balancear(NodoAVL<T> nodo) {
        actualizarAltura(nodo);
        int balance = factorBalance(nodo);

        // Izquierda-Izquierda
        if (balance > 1 && factorBalance(nodo.izquierda) >= 0)
            return rotarDerecha(nodo);

        // Izquierda-Derecha
        if (balance > 1 && factorBalance(nodo.izquierda) < 0) {
            nodo.izquierda = rotarIzquierda(nodo.izquierda);
            return rotarDerecha(nodo);
        }

        // Derecha-Derecha
        if (balance < -1 && factorBalance(nodo.derecha) <= 0)
            return rotarIzquierda(nodo);

        // Derecha-Izquierda
        if (balance < -1 && factorBalance(nodo.derecha) > 0) {
            nodo.derecha = rotarDerecha(nodo.derecha);
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    // ── Insertar ────────────────────────────────────────
    public void insertar(T dato) {
        raiz = insertarRec(raiz, dato);
    }

    private NodoAVL<T> insertarRec(NodoAVL<T> nodo, T dato) {
        if (nodo == null) return new NodoAVL<>(dato);

        int cmp = dato.compareTo(nodo.dato);
        if (cmp < 0)
            nodo.izquierda = insertarRec(nodo.izquierda, dato);
        else if (cmp > 0)
            nodo.derecha = insertarRec(nodo.derecha, dato);
        else
            return nodo; // duplicado, no se inserta

        return balancear(nodo);
    }

    // ── Buscar ──────────────────────────────────────────
    public boolean buscar(T dato) {
        return buscarRec(raiz, dato);
    }

    private boolean buscarRec(NodoAVL<T> nodo, T dato) {
        if (nodo == null) return false;
        int cmp = dato.compareTo(nodo.dato);
        if (cmp == 0) return true;
        if (cmp < 0) return buscarRec(nodo.izquierda, dato);
        return buscarRec(nodo.derecha, dato);
    }

    // ── Eliminar ────────────────────────────────────────
    public void eliminar(T dato) {
        raiz = eliminarRec(raiz, dato);
    }

    private NodoAVL<T> eliminarRec(NodoAVL<T> nodo, T dato) {
        if (nodo == null) return null;

        int cmp = dato.compareTo(nodo.dato);
        if (cmp < 0)
            nodo.izquierda = eliminarRec(nodo.izquierda, dato);
        else if (cmp > 0)
            nodo.derecha = eliminarRec(nodo.derecha, dato);
        else {
            if (nodo.izquierda == null) return nodo.derecha;
            if (nodo.derecha == null) return nodo.izquierda;

            NodoAVL<T> sucesor = minimoNodo(nodo.derecha);
            nodo.dato = sucesor.dato;
            nodo.derecha = eliminarRec(nodo.derecha, sucesor.dato);
        }
        return balancear(nodo);
    }

    private NodoAVL<T> minimoNodo(NodoAVL<T> nodo) {
        while (nodo.izquierda != null) nodo = nodo.izquierda;
        return nodo;
    }

    // ── Recorridos ──────────────────────────────────────
    public void enOrden() {
        enOrdenRec(raiz);
        System.out.println();
    }

    private void enOrdenRec(NodoAVL<T> nodo) {
        if (nodo == null) return;
        enOrdenRec(nodo.izquierda);
        System.out.print("  [" + nodo.dato + "]");
        enOrdenRec(nodo.derecha);
    }

    public void preOrden() {
        preOrdenRec(raiz);
        System.out.println();
    }

    private void preOrdenRec(NodoAVL<T> nodo) {
        if (nodo == null) return;
        System.out.print("  [" + nodo.dato + "]");
        preOrdenRec(nodo.izquierda);
        preOrdenRec(nodo.derecha);
    }

    public void mostrarArbol() {
        if (estaVacio()) {
            System.out.println("  (árbol vacío)");
            return;
        }
        mostrarArbolRec(raiz, "", true);
    }

    private void mostrarArbolRec(NodoAVL<T> nodo, String prefijo, boolean esUltimo) {
        if (nodo == null) return;
        System.out.println(prefijo + (esUltimo ? "└── " : "├── ") + nodo.dato);
        String nuevoPrefijo = prefijo + (esUltimo ? "    " : "│   ");
        if (nodo.izquierda != null || nodo.derecha != null) {
            if (nodo.derecha != null)
                mostrarArbolRec(nodo.derecha, nuevoPrefijo, nodo.izquierda == null);
            if (nodo.izquierda != null)
                mostrarArbolRec(nodo.izquierda, nuevoPrefijo, true);
        }
    }

    public NodoAVL<T> getRaiz() {
        return raiz;
    }
}