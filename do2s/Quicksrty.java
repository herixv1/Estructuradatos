package do2s;

import java.util.Random;

public class Quicksrty {

    static int[] arreglo = new int[10];

    public static void main(String[] args) {

        Random azar = new Random();
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = azar.nextInt(100);
        }

        System.out.println("Arreglo original:");
        mostrar();
        System.out.println("Avances:");
        quicksort(0, arreglo.length - 1);
        System.out.println("Arreglo ordenado:");
        mostrar();

    }

    static void quicksort(int inicio, int fin) {

        if (inicio < fin) {

            int posicionpivote = particion(inicio, fin);
            quicksort(inicio, posicionpivote - 1);
            quicksort(posicionpivote + 1, fin);

        }
    }

    static int particion(int inicio, int fin) {

        int pivote = arreglo[fin];
        int menores = inicio - 1;

        for (int j = inicio; j < fin; j++) {
            if (arreglo[j] < pivote) {
                menores++;
                intercambiar(menores, j);
            }
        }

        intercambiar(menores + 1, fin);
        System.out.print("Pivote " + pivote + ": ");
        mostrar();
        return menores + 1;

    }

    static void intercambiar(int a, int b) {

        int temporal = arreglo[a];
        arreglo[a] = arreglo[b];
        arreglo[b] = temporal;

    }

    static void mostrar() {

        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + " ");
        }
        
        System.out.println();
    }
}