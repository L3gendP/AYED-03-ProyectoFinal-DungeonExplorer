package estructuras;

public class ArbolBMas<K extends Comparable<K>, V> {
    private NodoBMas<K, V> raiz;
    private int orden;

    public ArbolBMas(int orden) {
        this.orden = orden;
        this.raiz = new NodoBMas<>(orden, true);
    }

    public boolean estaVacio() {
        return raiz.cantidadClaves == 0;
    }

    // ── Buscar ──────────────────────────────────────────
    public V buscar(K clave) {
        return buscarRec(raiz, clave);
    }

    private V buscarRec(NodoBMas<K, V> nodo, K clave) {
        int i = 0;
        while (i < nodo.cantidadClaves && clave.compareTo(nodo.claves[i]) > 0) i++;

        if (nodo.esHoja) {
            if (i < nodo.cantidadClaves && clave.compareTo(nodo.claves[i]) == 0)
                return nodo.valores[i];
            return null;
        }

        if (i < nodo.cantidadClaves && clave.compareTo(nodo.claves[i]) == 0)
            return buscarRec(nodo.hijos[i + 1], clave);

        return buscarRec(nodo.hijos[i], clave);
    }

    // ── Insertar ────────────────────────────────────────
    public void insertar(K clave, V valor) {
        NodoBMas<K, V> r = raiz;
        if (r.cantidadClaves == orden - 1) {
            NodoBMas<K, V> nueva = new NodoBMas<>(orden, false);
            nueva.hijos[0] = raiz;
            dividirHijo(nueva, 0, raiz);
            raiz = nueva;
        }
        insertarNoLleno(raiz, clave, valor);
    }

    private void insertarNoLleno(NodoBMas<K, V> nodo, K clave, V valor) {
        int i = nodo.cantidadClaves - 1;

        if (nodo.esHoja) {
            while (i >= 0 && clave.compareTo(nodo.claves[i]) < 0) {
                nodo.claves[i + 1] = nodo.claves[i];
                nodo.valores[i + 1] = nodo.valores[i];
                i--;
            }
            nodo.claves[i + 1] = clave;
            nodo.valores[i + 1] = valor;
            nodo.cantidadClaves++;
        } else {
            while (i >= 0 && clave.compareTo(nodo.claves[i]) < 0) i--;
            i++;
            if (nodo.hijos[i].cantidadClaves == orden - 1) {
                dividirHijo(nodo, i, nodo.hijos[i]);
                if (clave.compareTo(nodo.claves[i]) > 0) i++;
            }
            insertarNoLleno(nodo.hijos[i], clave, valor);
        }
    }

    private void dividirHijo(NodoBMas<K, V> padre, int indice, NodoBMas<K, V> hijo) {
        int mitad = orden / 2;
        NodoBMas<K, V> nuevo = new NodoBMas<>(orden, hijo.esHoja);

        nuevo.cantidadClaves = hijo.cantidadClaves - mitad - (hijo.esHoja ? 0 : 1);

        for (int j = 0; j < nuevo.cantidadClaves; j++) {
            nuevo.claves[j] = hijo.claves[j + mitad + (hijo.esHoja ? 0 : 1)];
            nuevo.valores[j] = hijo.valores[j + mitad + (hijo.esHoja ? 0 : 1)];
        }

        if (!hijo.esHoja) {
            for (int j = 0; j <= nuevo.cantidadClaves; j++)
                nuevo.hijos[j] = hijo.hijos[j + mitad + 1];
        }

        // Enlazar hojas
        if (hijo.esHoja) {
            nuevo.siguiente = hijo.siguiente;
            hijo.siguiente = nuevo;
        }

        hijo.cantidadClaves = mitad;

        for (int j = padre.cantidadClaves; j >= indice + 1; j--)
            padre.hijos[j + 1] = padre.hijos[j];
        padre.hijos[indice + 1] = nuevo;

        for (int j = padre.cantidadClaves - 1; j >= indice; j--) {
            padre.claves[j + 1] = padre.claves[j];
            padre.valores[j + 1] = padre.valores[j];
        }

        padre.claves[indice] = hijo.esHoja ? nuevo.claves[0] : hijo.claves[mitad];
        padre.valores[indice] = hijo.esHoja ? nuevo.valores[0] : null;
        padre.cantidadClaves++;
    }

    // ── Mostrar hojas enlazadas ──────────────────────────
    public void mostrarHojas() {
        NodoBMas<K, V> actual = raiz;
        while (!actual.esHoja) actual = actual.hijos[0];

        System.out.print("Hojas: ");
        while (actual != null) {
            System.out.print("[");
            for (int i = 0; i < actual.cantidadClaves; i++) {
                System.out.print(actual.claves[i]);
                if (i < actual.cantidadClaves - 1) System.out.print(", ");
            }
            System.out.print("]");
            if (actual.siguiente != null) System.out.print(" -> ");
            actual = actual.siguiente;
        }
        System.out.println();
    }

    public NodoBMas<K, V> getRaiz() {
        return raiz;
    }
}