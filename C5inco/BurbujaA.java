package C5inco;

import java.util.ArrayList;

import java.util.Arrays;

public class BurbujaA {

    public static void ordenarBurbuja(int[] arreglo) {
        int n = arreglo.length;

        // Ciclo externo: controla las pasadas
        for (int i = 0; i < n - 1; i++) {
            boolean huboIntercambio = false;

            // Ciclo interno: compara vecinos sin tocar los últimos "i" ya ordenados
            for (int j = 0; j < n - 1 - i; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    // Intercambio usando la variable temporal (el tercer vaso)
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;

                    huboIntercambio = true;
                }
            }

            // Optimización: si en toda la pasada no se movió nada, ya está ordenado
            if (!huboIntercambio) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] numeros = {5, 3, 8, 4, 2};

        System.out.println("Original: " + Arrays.toString(numeros));
        ordenarBurbuja(numeros);
        System.out.println("Ordenado: " + Arrays.toString(numeros));
    }
}