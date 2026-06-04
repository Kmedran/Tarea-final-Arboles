package umg.edu.progra.arboles;

/**
 * Arbol Binario de Busqueda (BST) implementado manualmente,
 * sin utilizar java.util ni librerias externas.
 *
 * Reglas del BST:
 *  - Para cada nodo N, todos los valores del subarbol izquierdo
 *    son MENORES que N.dato.
 *  - Para cada nodo N, todos los valores del subarbol derecho
 *    son MAYORES que N.dato.
 *  - No se permiten duplicados (se ignoran al insertar).
 *
 * @author Walter Cordova
 */
public class ArbolBinarioBusqueda {

    private Nodo raiz;
    private int tamanio;

    public ArbolBinarioBusqueda() {
        this.raiz = null;
        this.tamanio = 0;
    }

    public Nodo getRaiz() {
        return raiz;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    public int tamanio() {
        return tamanio;
    }

    /**
     * Inserta un valor en el arbol respetando la propiedad del BST.
     * Si el valor ya existe se ignora (no se insertan duplicados).
     */
    public void insertar(int valor) {
        if (raiz == null) {
            raiz = new Nodo(valor);
            tamanio++;
            return;
        }
        raiz = insertarRecursivo(raiz, valor);
    }

    private Nodo insertarRecursivo(Nodo actual, int valor) {
        if (actual == null) {
            tamanio++;
            return new Nodo(valor);
        }
        if (valor < actual.dato) {
            actual.izquierdo = insertarRecursivo(actual.izquierdo, valor);
        } else if (valor > actual.dato) {
            actual.derecho = insertarRecursivo(actual.derecho, valor);
        }
        return actual;
    }

    /**
     * Busca un valor dentro del arbol. Devuelve el Nodo si existe
     * o null si no se encuentra.
     */
    public Nodo buscar(int valor) {
        return buscarRecursivo(raiz, valor);
    }

    private Nodo buscarRecursivo(Nodo actual, int valor) {
        if (actual == null) {
            return null;
        }
        if (valor == actual.dato) {
            return actual;
        }
        if (valor < actual.dato) {
            return buscarRecursivo(actual.izquierdo, valor);
        }
        return buscarRecursivo(actual.derecho, valor);
    }

    public boolean contiene(int valor) {
        return buscar(valor) != null;
    }

    /**
     * Elimina un valor del arbol. Cubre los 3 casos clasicos:
     *  1. Nodo hoja (sin hijos)
     *  2. Nodo con un solo hijo
     *  3. Nodo con dos hijos (se reemplaza por el sucesor inorden:
     *     el menor del subarbol derecho).
     */
    public boolean eliminar(int valor) {
        int tamanioPrevio = tamanio;
        raiz = eliminarRecursivo(raiz, valor);
        return tamanio < tamanioPrevio;
    }

    private Nodo eliminarRecursivo(Nodo actual, int valor) {
        if (actual == null) {
            return null;
        }
        if (valor < actual.dato) {
            actual.izquierdo = eliminarRecursivo(actual.izquierdo, valor);
        } else if (valor > actual.dato) {
            actual.derecho = eliminarRecursivo(actual.derecho, valor);
        } else {
            // Nodo encontrado
            if (actual.izquierdo == null && actual.derecho == null) {
                tamanio--;
                return null;
            }
            if (actual.izquierdo == null) {
                tamanio--;
                return actual.derecho;
            }
            if (actual.derecho == null) {
                tamanio--;
                return actual.izquierdo;
            }
            // Nodo con dos hijos: se reemplaza con el sucesor inorden
            int sucesor = minimo(actual.derecho);
            actual.dato = sucesor;
            actual.derecho = eliminarRecursivo(actual.derecho, sucesor);
        }
        return actual;
    }

    /**
     * Devuelve el valor minimo del arbol (el nodo mas a la izquierda).
     */
    public int minimo() {
        if (raiz == null) {
            throw new IllegalStateException("El arbol esta vacio");
        }
        return minimo(raiz);
    }

    private int minimo(Nodo nodo) {
        Nodo actual = nodo;
        while (actual.izquierdo != null) {
            actual = actual.izquierdo;
        }
        return actual.dato;
    }

    /**
     * Devuelve el valor maximo del arbol (el nodo mas a la derecha).
     */
    public int maximo() {
        if (raiz == null) {
            throw new IllegalStateException("El arbol esta vacio");
        }
        Nodo actual = raiz;
        while (actual.derecho != null) {
            actual = actual.derecho;
        }
        return actual.dato;
    }

    /**
     * Altura del arbol: cantidad de aristas del camino mas largo
     * desde la raiz hasta una hoja. Un arbol vacio tiene altura -1.
     * Un arbol con solo raiz tiene altura 0.
     */
    public int altura() {
        return alturaRecursiva(raiz);
    }

    private int alturaRecursiva(Nodo nodo) {
        if (nodo == null) {
            return -1;
        }
        int izq = alturaRecursiva(nodo.izquierdo);
        int der = alturaRecursiva(nodo.derecho);
        return 1 + (izq > der ? izq : der);
    }

    /**
     * Cuenta cuantos nodos hoja (sin hijos) tiene el arbol.
     */
    public int contarHojas() {
        return contarHojasRecursivo(raiz);
    }

    private int contarHojasRecursivo(Nodo nodo) {
        if (nodo == null) {
            return 0;
        }
        if (nodo.izquierdo == null && nodo.derecho == null) {
            return 1;
        }
        return contarHojasRecursivo(nodo.izquierdo) + contarHojasRecursivo(nodo.derecho);
    }

    // ============================================================
    // RECORRIDOS DEL ARBOL
    // ============================================================

    /**
     * Recorrido InOrden: Izquierdo -> Raiz -> Derecho.
     * En un BST imprime los valores ordenados de menor a mayor.
     */
    public void inOrden() {
        inOrdenRecursivo(raiz);
        System.out.println();
    }

    private void inOrdenRecursivo(Nodo nodo) {
        if (nodo == null) {
            return;
        }
        inOrdenRecursivo(nodo.izquierdo);
        System.out.print(nodo.dato + " ");
        inOrdenRecursivo(nodo.derecho);
    }

    /**
     * Recorrido PreOrden: Raiz -> Izquierdo -> Derecho.
     * Util para clonar el arbol.
     */
    public void preOrden() {
        preOrdenRecursivo(raiz);
        System.out.println();
    }

    private void preOrdenRecursivo(Nodo nodo) {
        if (nodo == null) {
            return;
        }
        System.out.print(nodo.dato + " ");
        preOrdenRecursivo(nodo.izquierdo);
        preOrdenRecursivo(nodo.derecho);
    }

    /**
     * Recorrido PostOrden: Izquierdo -> Derecho -> Raiz.
     * Util para liberar/eliminar el arbol.
     */
    public void postOrden() {
        postOrdenRecursivo(raiz);
        System.out.println();
    }

    private void postOrdenRecursivo(Nodo nodo) {
        if (nodo == null) {
            return;
        }
        postOrdenRecursivo(nodo.izquierdo);
        postOrdenRecursivo(nodo.derecho);
        System.out.print(nodo.dato + " ");
    }

    /**
     * Recorrido por niveles (BFS) implementado con una cola casera
     * (sin usar java.util). Imprime el arbol por anchura.
     */
    public void recorridoPorNiveles() {
        if (raiz == null) {
            System.out.println();
            return;
        }
        ColaNodos cola = new ColaNodos();
        cola.encolar(raiz);
        while (!cola.estaVacia()) {
            Nodo actual = cola.desencolar();
            System.out.print(actual.dato + " ");
            if (actual.izquierdo != null) {
                cola.encolar(actual.izquierdo);
            }
            if (actual.derecho != null) {
                cola.encolar(actual.derecho);
            }
        }
        System.out.println();
    }

    /**
     * Imprime el arbol de forma jerarquica y visual en consola
     * (rotado 90 grados: la raiz queda a la izquierda).
     */
    public void imprimirArbol() {
        if (raiz == null) {
            System.out.println("(arbol vacio)");
            return;
        }
        imprimirArbolRecursivo(raiz, 0);
    }

    private void imprimirArbolRecursivo(Nodo nodo, int nivel) {
        if (nodo == null) {
            return;
        }
        imprimirArbolRecursivo(nodo.derecho, nivel + 1);
        for (int i = 0; i < nivel; i++) {
            System.out.print("     ");
        }
        System.out.println("-> " + nodo.dato);
        imprimirArbolRecursivo(nodo.izquierdo, nivel + 1);
    }

    // ============================================================
    // PROBLEMA 1 — Contar nodos recursivamente
    // ============================================================

    /**
     * Cuenta el total de nodos del arbol usando recursividad pura.
     * No usa el campo 'tamanio'.
     */
    public int contarNodos() {
        return contarNodosRecursivo(raiz);
    }

    private int contarNodosRecursivo(Nodo nodo) {
        if (nodo == null) {
            return 0;
        }
        // Cada nodo vale 1 mas la suma de todos sus descendientes
        return 1 + contarNodosRecursivo(nodo.izquierdo)
                 + contarNodosRecursivo(nodo.derecho);
    }

    // ============================================================
    // PROBLEMA 2 — ¿Esta balanceado?
    // ============================================================

    /**
     * Devuelve true si el arbol esta balanceado en altura:
     * para cada nodo, la diferencia de altura entre su subarbol
     * izquierdo y derecho es <= 1.
     *
     * Usa un helper que devuelve -2 como codigo de error cuando
     * detecta que algun subarbol ya no esta balanceado, evitando
     * recalcular alturas repetidamente.
     */
    public boolean esBalanceado() {
        return alturaBalanceada(raiz) != -2;
    }

    /**
     * Devuelve la altura real del nodo si el subarbol esta balanceado,
     * o -2 como centinela si encontro un desbalance.
     */
    private int alturaBalanceada(Nodo nodo) {
        if (nodo == null) {
            return -1;
        }
        int altIzq = alturaBalanceada(nodo.izquierdo);
        if (altIzq == -2) return -2; // ya hay desbalance, propagar

        int altDer = alturaBalanceada(nodo.derecho);
        if (altDer == -2) return -2;

        int diferencia = altIzq - altDer;
        if (diferencia < -1 || diferencia > 1) {
            return -2; // desbalanceado en este nodo
        }
        return 1 + (altIzq > altDer ? altIzq : altDer);
    }

    // ============================================================
    // PROBLEMA 3 — Validar que sea un BST
    // ============================================================

    /**
     * Verifica que el arbol cumple la propiedad de BST:
     * para cada nodo, todo el subarbol izquierdo tiene valores
     * menores y todo el subarbol derecho tiene valores mayores.
     *
     * Pasa un rango (min, max) valido en cada llamada recursiva.
     * Se usan Integer.MIN_VALUE / MAX_VALUE como limites iniciales.
     */
    public boolean esBSTValido() {
        return esBSTValidoRecursivo(raiz, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private boolean esBSTValidoRecursivo(Nodo nodo, int min, int max) {
        if (nodo == null) {
            return true; // caso base: arbol vacio es valido
        }
        // El dato debe estar estrictamente dentro del rango permitido
        if (nodo.dato <= min || nodo.dato >= max) {
            return false;
        }
        // Al ir a la izquierda, el maximo permitido es el dato actual
        // Al ir a la derecha, el minimo permitido es el dato actual
        return esBSTValidoRecursivo(nodo.izquierdo, min, nodo.dato)
            && esBSTValidoRecursivo(nodo.derecho, nodo.dato, max);
    }

    // ============================================================
    // PROBLEMA 4 — Ancestro Comun Mas Bajo (LCA)
    // ============================================================

    /**
     * Devuelve el dato del nodo que es el Ancestro Comun Mas Bajo
     * (Lowest Common Ancestor) de los valores a y b.
     *
     * Aprovecha la propiedad del BST:
     *  - Si ambos son menores que el nodo actual -> buscar izquierda
     *  - Si ambos son mayores               -> buscar derecha
     *  - En otro caso, el nodo actual ES el LCA
     *
     * @throws IllegalArgumentException si a o b no existen en el arbol
     */
    public int ancestroComunMasBajo(int a, int b) {
        if (!contiene(a)) {
            throw new IllegalArgumentException("El valor " + a + " no existe en el arbol");
        }
        if (!contiene(b)) {
            throw new IllegalArgumentException("El valor " + b + " no existe en el arbol");
        }
        return lcaRecursivo(raiz, a, b);
    }

    private int lcaRecursivo(Nodo nodo, int a, int b) {
        if (nodo == null) {
            throw new IllegalStateException("No se encontro el LCA (arbol inconsistente)");
        }
        if (a < nodo.dato && b < nodo.dato) {
            // Ambos valores estan en el subarbol izquierdo
            return lcaRecursivo(nodo.izquierdo, a, b);
        }
        if (a > nodo.dato && b > nodo.dato) {
            // Ambos valores estan en el subarbol derecho
            return lcaRecursivo(nodo.derecho, a, b);
        }
        // Un valor esta a cada lado (o uno de ellos ES el nodo actual):
        // este nodo es el LCA
        return nodo.dato;
    }

    // ============================================================
    // PROBLEMA 5 — Espejo del arbol (inversion)
    // ============================================================

    /**
     * Invierte el arbol: intercambia los subarboles izquierdo y
     * derecho en todos los nodos (reflejo / espejo).
     * Modifica el arbol en su lugar.
     */
    public void invertir() {
        invertirRecursivo(raiz);
    }

    private void invertirRecursivo(Nodo nodo) {
        if (nodo == null) {
            return;
        }
        // Intercambiar hijos
        Nodo temporal = nodo.izquierdo;
        nodo.izquierdo = nodo.derecho;
        nodo.derecho = temporal;

        // Continuar recursivamente en ambos subarboles
        invertirRecursivo(nodo.izquierdo);
        invertirRecursivo(nodo.derecho);
    }

    // ============================================================
    // EXTRA E1 — K-esimo valor mas pequeño
    // ============================================================

    /**
     * Devuelve el k-esimo valor mas pequeño del arbol (1-indexado).
     * Usa un recorrido inOrden y un contador manual (sin arreglos).
     *
     * @throws IllegalArgumentException si k <= 0 o k > tamanio
     */
    public int kEsimoMenor(int k) {
        if (k <= 0 || k > tamanio) {
            throw new IllegalArgumentException(
                "k debe estar entre 1 y " + tamanio + " (tamanio del arbol)");
        }
        // Usamos un arreglo de 1 entero como contador mutable en la recursion
        int[] contador = { 0 };
        int[] resultado = { Integer.MIN_VALUE };
        kEsimoMenorRecursivo(raiz, k, contador, resultado);
        return resultado[0];
    }

    private void kEsimoMenorRecursivo(Nodo nodo, int k, int[] contador, int[] resultado) {
        if (nodo == null || contador[0] >= k) {
            return;
        }
        kEsimoMenorRecursivo(nodo.izquierdo, k, contador, resultado);
        contador[0]++;
        if (contador[0] == k) {
            resultado[0] = nodo.dato;
            return;
        }
        kEsimoMenorRecursivo(nodo.derecho, k, contador, resultado);
    }

    // ============================================================
    // EXTRA E2 — Imprimir rango ordenado [min, max]
    // ============================================================

    /**
     * Imprime en orden todos los valores dentro del rango [min, max].
     * Aprovecha la propiedad del BST para podar ramas innecesarias:
     * no baja por la izquierda si el nodo actual ya es <= min,
     * ni por la derecha si el nodo actual es >= max.
     */
    public void imprimirRangoOrdenado(int min, int max) {
        imprimirRangoRecursivo(raiz, min, max);
        System.out.println();
    }

    private void imprimirRangoRecursivo(Nodo nodo, int min, int max) {
        if (nodo == null) {
            return;
        }
        // Solo explorar izquierda si puede haber valores >= min
        if (nodo.dato > min) {
            imprimirRangoRecursivo(nodo.izquierdo, min, max);
        }
        // Imprimir el nodo actual si cae dentro del rango
        if (nodo.dato >= min && nodo.dato <= max) {
            System.out.print(nodo.dato + " ");
        }
        // Solo explorar derecha si puede haber valores <= max
        if (nodo.dato < max) {
            imprimirRangoRecursivo(nodo.derecho, min, max);
        }
    }

    // ============================================================
    // EXTRA E3 — Diametro del arbol
    // ============================================================

    /**
     * Devuelve el diametro del arbol: la cantidad de aristas del
     * camino mas largo entre dos nodos cualesquiera.
     * El camino puede o no pasar por la raiz.
     */
    public int diametro() {
        int[] maxDiametro = { 0 };
        diametroRecursivo(raiz, maxDiametro);
        return maxDiametro[0];
    }

    /**
     * Calcula la altura del subarbol y actualiza maxDiametro
     * si el camino que pasa por este nodo es mas largo.
     */
    private int diametroRecursivo(Nodo nodo, int[] maxDiametro) {
        if (nodo == null) {
            return -1;
        }
        int altIzq = diametroRecursivo(nodo.izquierdo, maxDiametro);
        int altDer = diametroRecursivo(nodo.derecho, maxDiametro);

        // El camino que pasa por este nodo tiene longitud:
        // (altIzq + 1) aristas hacia la izquierda + (altDer + 1) aristas hacia la derecha
        int diametroActual = (altIzq + 1) + (altDer + 1);
        if (diametroActual > maxDiametro[0]) {
            maxDiametro[0] = diametroActual;
        }
        return 1 + (altIzq > altDer ? altIzq : altDer);
    }

    // ============================================================
    // EXTRA E4 — Construir BST desde args[]
    // ============================================================

    /**
     * Construye un nuevo ArbolBinarioBusqueda a partir de un arreglo
     * de strings (como los recibidos por main(String[] args)).
     * Cada elemento debe ser un entero valido.
     *
     * @throws NumberFormatException si algun argumento no es un entero
     */
    public static ArbolBinarioBusqueda desdeArgs(String[] args) {
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
        for (int i = 0; i < args.length; i++) {
            arbol.insertar(Integer.parseInt(args[i].trim()));
        }
        return arbol;
    }

    // ============================================================
    // COLA INTERNA (lista enlazada simple) usada para BFS.
    // Se implementa aqui para NO depender de java.util.
    // ============================================================

    private static class NodoCola {
        Nodo valor;
        NodoCola siguiente;

        NodoCola(Nodo valor) {
            this.valor = valor;
        }
    }

    private static class ColaNodos {
        private NodoCola frente;
        private NodoCola fondo;

        boolean estaVacia() {
            return frente == null;
        }

        void encolar(Nodo n) {
            NodoCola nuevo = new NodoCola(n);
            if (frente == null) {
                frente = fondo = nuevo;
            } else {
                fondo.siguiente = nuevo;
                fondo = nuevo;
            }
        }

        Nodo desencolar() {
            if (frente == null) {
                throw new IllegalStateException("Cola vacia");
            }
            Nodo valor = frente.valor;
            frente = frente.siguiente;
            if (frente == null) {
                fondo = null;
            }
            return valor;
        }
    }
}
