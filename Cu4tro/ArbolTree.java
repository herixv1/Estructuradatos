package Cu4tro;

import java.util.Scanner;

public class ArbolTree {

    public class Nodo {
        int dato;
        Nodo izquierdo;
        Nodo derecho;

        public Nodo(int dato) {
            this.dato = dato;
            this.izquierdo = null;
            this.derecho = null;
        }
    }

    private Nodo raiz;
    private Scanner scanner;

    public ArbolTree() {
        this.raiz = null;
        this.scanner = new Scanner(System.in);
    }

    public void insertar(int dato) {
        raiz = insertarRecursivo(raiz, dato);
    }

    private Nodo insertarRecursivo(Nodo actual, int dato) {
        if (actual == null) {
            System.out.println("-> Nodo [" + dato + "] insertado correctamente.");
            return new Nodo(dato);
        }

        if (dato < actual.dato) {
            actual.izquierdo = insertarRecursivo(actual.izquierdo, dato);
        } else if (dato > actual.dato) {
            actual.derecho = insertarRecursivo(actual.derecho, dato);
        } else {
            System.out.println("-> Aviso: El valor [" + dato + "] ya existe en el árbol.");
        }
        return actual;
    }

    public void extraer(int dato) {
        if (raiz == null) {
            System.out.println("-> El árbol está vacío. No hay nodos para extraer.");
            return;
        }
        raiz = extraerRecursivo(raiz, dato);
    }

    private Nodo extraerRecursivo(Nodo actual, int dato) {
        if (actual == null) {
            System.out.println("-> El valor [" + dato + "] no se encontró en el árbol.");
            return null;
        }

        if (dato < actual.dato) {
            actual.izquierdo = extraerRecursivo(actual.izquierdo, dato);
        } else if (dato > actual.dato) {
            actual.derecho = extraerRecursivo(actual.derecho, dato);
        } else {
            System.out.println("-> Extrayendo nodo [" + dato + "]...");

            // Caso 1: Nodo hoja (sin hijos)
            if (actual.izquierdo == null && actual.derecho == null) {
                return null;
            }
            // Caso 2: Un solo hijo
            if (actual.derecho == null) {
                return actual.izquierdo;
            }
            if (actual.izquierdo == null) {
                return actual.derecho;
            }
            // Caso 3: Dos hijos (reemplazar con el menor del subárbol derecho)
            int valorMenor = encontrarValorMenor(actual.derecho);
            actual.dato = valorMenor;
            actual.derecho = extraerRecursivo(actual.derecho, valorMenor);
        }
        return actual;
    }

    private int encontrarValorMenor(Nodo nodo) {
        if (nodo.izquierdo == null) {
            return nodo.dato;
        } else {
            return encontrarValorMenor(nodo.izquierdo);
        }
    }

    public void imprimir() {
        if (raiz == null) {
            System.out.println("-> El árbol está vacío actualmente.");
            return;
        }
        System.out.print("   In-Orden   (Menor a mayor): ");
        imprimirInOrden(raiz);
        System.out.println();

        System.out.print("   Pre-Orden  (Raíz primero) : ");
        imprimirPreOrden(raiz);
        System.out.println();

        System.out.print("   Post-Orden (Raíz al final): ");
        imprimirPostOrden(raiz);
        System.out.println();
    }

    private void imprimirInOrden(Nodo actual) {
        if (actual != null) {
            imprimirInOrden(actual.izquierdo);
            System.out.print(actual.dato + " ");
            imprimirInOrden(actual.derecho);
        }
    }

    private void imprimirPreOrden(Nodo actual) {
        if (actual != null) {
            System.out.print(actual.dato + " ");
            imprimirPreOrden(actual.izquierdo);
            imprimirPreOrden(actual.derecho);
        }
    }

    private void imprimirPostOrden(Nodo actual) {
        if (actual != null) {
            imprimirPostOrden(actual.izquierdo);
            imprimirPostOrden(actual.derecho);
            System.out.print(actual.dato + " ");
        }
    }

    public void menu() {
        System.out.println("\n--- Menú del Árbol Binario ---");
        System.out.println("1. Insertar nodo");
        System.out.println("2. Extraer nodo");
        System.out.println("3. Imprimir árbol");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
        
        int opcion = scanner.nextInt();

        switch (opcion) {
            case 1:
                System.out.print("Ingrese el valor a insertar: ");
                int valorInsertar = scanner.nextInt();
                insertar(valorInsertar);
                break;
            case 2:
                System.out.print("Ingrese el valor a extraer: ");
                int valorExtraer = scanner.nextInt();
                extraer(valorExtraer);
                break;
            case 3:
                imprimir();
                break;
            case 4:
                System.out.println("Saliendo del programa...");
                scanner.close();
                System.exit(0);
                break;
            default:
                System.out.println("Opción inválida. Intente nuevamente.");
        }
    }

    public static void main(String[] args) {
        ArbolTree arbol = new ArbolTree();
        while (true) {
            arbol.menu();
        }
    }
}