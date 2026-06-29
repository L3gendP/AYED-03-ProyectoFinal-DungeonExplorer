package estructuras;

public class NodoAVL<T extends Comparable<T>> {
    T dato;
    NodoAVL<T> izquierda;
    NodoAVL<T> derecha;
    int altura;

    public NodoAVL(T dato) {
        this.dato = dato;
        this.izquierda = null;
        this.derecha = null;
        this.altura = 1;
    }
}