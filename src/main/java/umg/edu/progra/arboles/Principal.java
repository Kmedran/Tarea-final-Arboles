package umg.edu.progra.arboles;

/**
 * Clase principal que demuestra el uso del Arbol Binario de Busqueda (BST)
 * implementado manualmente, sin usar librerias como java.util.
 *
 * Ejecucion:
 *   mvn compile
 *   java -cp target/classes umg.edu.progra.arboles.Principal
 *
 * Para el Extra E4 (BST desde argumentos):
 *   java -cp target/classes umg.edu.progra.arboles.Principal 15 8 22 3 11
 *
 * @author Walter Cordova
 */
public class Principal {

    public static void main(String[] args) {

        // =========================================================
        // ARBOL BASE DEL ENUNCIADO
        // =========================================================
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();

        /*
         * Insertamos estos valores para formar el BST:
         *
         *               50
         *              /  \
         *            30    70
         *           /  \   / \
         *          20  40 60  80
         *         /
         *        10
         */
        int[] valores = { 50, 30, 70, 20, 40, 60, 80, 10 };
        for (int v : valores) {
            arbol.insertar(v);
        }

        System.out.println("===== Arbol Binario de Busqueda =====");
        System.out.println("Tamanio: " + arbol.tamanio());
        System.out.println("Altura:  " + arbol.altura());
        System.out.println("Minimo:  " + arbol.minimo());
        System.out.println("Maximo:  " + arbol.maximo());
        System.out.println("Hojas:   " + arbol.contarHojas());

        System.out.println("\n--- Representacion visual (rotada 90 grados) ---");
        arbol.imprimirArbol();

        System.out.println("\n--- Recorridos ---");
        System.out.print("InOrden    (ascendente): ");
        arbol.inOrden();
        System.out.print("PreOrden   (raiz primero): ");
        arbol.preOrden();
        System.out.print("PostOrden  (raiz al final): ");
        arbol.postOrden();
        System.out.print("Por niveles (BFS):         ");
        arbol.recorridoPorNiveles();

        System.out.println("\n--- Busquedas ---");
        System.out.println("Contiene 40? " + arbol.contiene(40));
        System.out.println("Contiene 99? " + arbol.contiene(99));

        System.out.println("\n--- Eliminacion ---");
        System.out.println("Eliminando 20 (nodo con 1 hijo)...");
        arbol.eliminar(20);
        System.out.print("InOrden tras eliminar 20: ");
        arbol.inOrden();

        System.out.println("Eliminando 30 (nodo con 2 hijos)...");
        arbol.eliminar(30);
        System.out.print("InOrden tras eliminar 30: ");
        arbol.inOrden();

        System.out.println("Eliminando 50 (raiz)...");
        arbol.eliminar(50);
        System.out.print("InOrden tras eliminar la raiz: ");
        arbol.inOrden();

        System.out.println("\n--- Estado final ---");
        arbol.imprimirArbol();
        System.out.println("Tamanio final: " + arbol.tamanio());
        System.out.println("Altura final:  " + arbol.altura());

        // =========================================================
        // Reconstruir arbol completo para los problemas
        // =========================================================
        ArbolBinarioBusqueda arbol2 = new ArbolBinarioBusqueda();
        for (int v : valores) {
            arbol2.insertar(v);
        }

        // =========================================================
        // PROBLEMA 1 — contarNodos recursivo
        // =========================================================
        System.out.println("\n========================================");
        System.out.println("PROBLEMA 1 — contarNodos recursivo");
        System.out.println("========================================");
        System.out.println("tamanio() (campo): " + arbol2.tamanio());
        System.out.println("contarNodos() (recursivo): " + arbol2.contarNodos());
        System.out.println("Coinciden: " + (arbol2.tamanio() == arbol2.contarNodos()));

        arbol2.insertar(5);
        System.out.println("\nTras insertar 5:");
        System.out.println("tamanio()    = " + arbol2.tamanio());
        System.out.println("contarNodos()= " + arbol2.contarNodos());
        System.out.println("Coinciden: " + (arbol2.tamanio() == arbol2.contarNodos()));

        arbol2.eliminar(5);
        System.out.println("\nTras eliminar 5:");
        System.out.println("tamanio()    = " + arbol2.tamanio());
        System.out.println("contarNodos()= " + arbol2.contarNodos());
        System.out.println("Coinciden: " + (arbol2.tamanio() == arbol2.contarNodos()));

        // =========================================================
        // PROBLEMA 2 — esBalanceado
        // =========================================================
        System.out.println("\n========================================");
        System.out.println("PROBLEMA 2 — esBalanceado");
        System.out.println("========================================");

        // Arbol balanceado (el original)
        System.out.println("Arbol balanceado (50,30,70,20,40,60,80,10):");
        arbol2.imprimirArbol();
        System.out.println("esBalanceado? " + arbol2.esBalanceado());

        // Arbol desbalanceado: insertar 1,2,3,4,5 en orden
        ArbolBinarioBusqueda arbolDesbal = new ArbolBinarioBusqueda();
        for (int v : new int[]{1, 2, 3, 4, 5}) {
            arbolDesbal.insertar(v);
        }
        System.out.println("\nArbol desbalanceado (insercion: 1,2,3,4,5):");
        arbolDesbal.imprimirArbol();
        System.out.println("esBalanceado? " + arbolDesbal.esBalanceado());

        // =========================================================
        // PROBLEMA 3 — esBSTValido
        // =========================================================
        System.out.println("\n========================================");
        System.out.println("PROBLEMA 3 — esBSTValido");
        System.out.println("========================================");
        System.out.println("Arbol construido por inserciones:");
        System.out.println("esBSTValido? " + arbol2.esBSTValido());

        // Arbol "roto" manualmente: violar la propiedad BST
        // Construimos 50->30->70 y luego forzamos nodo.izquierdo.dato = 99
        // (valor mayor que la raiz en el subarbol izquierdo)
        ArbolBinarioBusqueda arbolRoto = new ArbolBinarioBusqueda();
        arbolRoto.insertar(50);
        arbolRoto.insertar(30);
        arbolRoto.insertar(70);
        // Rompemos la propiedad: el hijo izquierdo de la raiz pasa a tener dato 99
        arbolRoto.getRaiz().izquierdo.dato = 99;
        System.out.println("\nArbol con nodo izquierdo forzado a 99 (invalido):");
        arbolRoto.imprimirArbol();
        System.out.println("esBSTValido? " + arbolRoto.esBSTValido());

        // =========================================================
        // PROBLEMA 4 — ancestroComunMasBajo (LCA)
        // =========================================================
        System.out.println("\n========================================");
        System.out.println("PROBLEMA 4 — ancestroComunMasBajo (LCA)");
        System.out.println("========================================");
        System.out.print("Arbol: ");
        arbol2.inOrden();
        System.out.println("lca(10, 40) esperado=30  -> " + arbol2.ancestroComunMasBajo(10, 40));
        System.out.println("lca(10, 80) esperado=50  -> " + arbol2.ancestroComunMasBajo(10, 80));
        System.out.println("lca(60, 80) esperado=70  -> " + arbol2.ancestroComunMasBajo(60, 80));
        System.out.println("lca(20, 20) esperado=20  -> " + arbol2.ancestroComunMasBajo(20, 20));

        // Demostrar excepcion con valor inexistente
        System.out.println("\nIntentando lca(10, 99) — 99 no existe en el arbol:");
        try {
            arbol2.ancestroComunMasBajo(10, 99);
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException: " + e.getMessage());
        }

        // =========================================================
        // PROBLEMA 5 — invertir (espejo)
        // =========================================================
        System.out.println("\n========================================");
        System.out.println("PROBLEMA 5 — invertir (espejo)");
        System.out.println("========================================");
        ArbolBinarioBusqueda arbol3 = new ArbolBinarioBusqueda();
        for (int v : valores) {
            arbol3.insertar(v);
        }
        System.out.println("ANTES de invertir:");
        arbol3.imprimirArbol();
        System.out.print("InOrden antes (ascendente): ");
        arbol3.inOrden();

        arbol3.invertir();

        System.out.println("\nDESPUES de invertir (espejo):");
        arbol3.imprimirArbol();
        System.out.print("InOrden despues (descendente): ");
        arbol3.inOrden();

        // =========================================================
        // EXTRA E1 — kEsimoMenor
        // =========================================================
        System.out.println("\n========================================");
        System.out.println("EXTRA E1 — kEsimoMenor");
        System.out.println("========================================");
        System.out.print("Arbol (inOrden): ");
        arbol2.inOrden();
        for (int k = 1; k <= arbol2.tamanio(); k++) {
            System.out.println("El " + k + "o menor = " + arbol2.kEsimoMenor(k));
        }

        // =========================================================
        // EXTRA E2 — imprimirRangoOrdenado
        // =========================================================
        System.out.println("\n========================================");
        System.out.println("EXTRA E2 — imprimirRangoOrdenado");
        System.out.println("========================================");
        System.out.print("Rango [25, 65]: ");
        arbol2.imprimirRangoOrdenado(25, 65);
        System.out.print("Rango [10, 30]: ");
        arbol2.imprimirRangoOrdenado(10, 30);
        System.out.print("Rango [70, 80]: ");
        arbol2.imprimirRangoOrdenado(70, 80);

        // =========================================================
        // EXTRA E3 — diametro
        // =========================================================
        System.out.println("\n========================================");
        System.out.println("EXTRA E3 — diametro");
        System.out.println("========================================");
        System.out.println("Diametro del arbol base: " + arbol2.diametro());
        // El camino mas largo es: 10 -> 20 -> 30 -> 50 -> 70 -> 60 o 80 = 5 aristas
        System.out.println("(El camino mas largo va de 10 hasta 60 u 80, pasando por la raiz: 5 aristas)");

        // =========================================================
        // EXTRA E4 — Construir BST desde args[]
        // =========================================================
        System.out.println("\n========================================");
        System.out.println("EXTRA E4 — BST desde argumentos (args[])");
        System.out.println("========================================");
        if (args.length > 0) {
            System.out.println("Argumentos recibidos:");
            for (int i = 0; i < args.length; i++) {
                System.out.print(args[i] + " ");
            }
            System.out.println();
            try {
                ArbolBinarioBusqueda arbolArgs = ArbolBinarioBusqueda.desdeArgs(args);
                System.out.println("Arbol construido desde args:");
                arbolArgs.imprimirArbol();
                System.out.print("InOrden: ");
                arbolArgs.inOrden();
                System.out.println("Tamanio: " + arbolArgs.tamanio());
                System.out.println("Altura:  " + arbolArgs.altura());
                System.out.println("esBSTValido? " + arbolArgs.esBSTValido());
            } catch (NumberFormatException e) {
                System.out.println("Error: todos los argumentos deben ser enteros validos.");
            }
        } else {
            System.out.println("(No se pasaron argumentos. Ejemplo de uso:)");
            System.out.println("  java -cp target/classes umg.edu.progra.arboles.Principal 15 8 22 3 11 18 25");
            // Demo con valores hardcodeados para mostrar el metodo
            String[] demoArgs = {"15", "8", "22", "3", "11", "18", "25"};
            ArbolBinarioBusqueda arbolDemo = ArbolBinarioBusqueda.desdeArgs(demoArgs);
            System.out.println("Demo con valores {15,8,22,3,11,18,25}:");
            arbolDemo.imprimirArbol();
            System.out.print("InOrden: ");
            arbolDemo.inOrden();
            System.out.println("esBSTValido? " + arbolDemo.esBSTValido());
        }
    }
}
