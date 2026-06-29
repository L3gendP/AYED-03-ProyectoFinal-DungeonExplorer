package estructuras;

public class NodoBMas<K extends Comparable<K>, V> {
    boolean esHoja;
    int cantidadClaves;
    K[] claves;
    V[] valores;
    NodoBMas<K, V>[] hijos;
    NodoBMas<K, V> siguiente;

    @SuppressWarnings("unchecked")
    public NodoBMas(int orden, boolean esHoja) {
        this.esHoja = esHoja;
        this.cantidadClaves = 0;
        this.claves = (K[]) new Comparable[orden - 1];
        this.valores = (V[]) new Object[orden - 1];
        this.hijos = new NodoBMas[orden];
        this.siguiente = null;
    }

    public boolean esHoja() {
        return esHoja;
    }
}