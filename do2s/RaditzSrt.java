package do2s;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public class RaditzSrt {

    public static List<Queue<Integer>> crearCasilleros() {
        List<Queue<Integer>> casilleros = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            casilleros.add(new ArrayDeque<>());
        }
        return casilleros;
    }

    public static int obtenerMayor(int[] arreglo) {
        int mayor = arreglo[0];
        for (int numero : arreglo) {
            if (numero > mayor) {
                mayor = numero;
            }
        }
        return mayor;
    }

    public static void distribuir(int[] arreglo, List<Queue<Integer>> casilleros, int posicion) {
        for (int numero : arreglo) {
            int digito = (numero / posicion) % 10;
            casilleros.get(digito).add(numero);
        }
    }

    public static void imprimirCasilleros(List<Queue<Integer>> casilleros) {
        for (int i = 0; i < 10; i++) {
            System.out.println("casillero " + i + ": " + casilleros.get(i));
        }
    }

    public static void recolectar(int[] arreglo, List<Queue<Integer>> casilleros) {
        int indice = 0;
        for (int i = 0; i < 10; i++) {
            Queue<Integer> casillero = casilleros.get(i);
            while (!casillero.isEmpty()) {
                arreglo[indice] = casillero.poll();
                indice++;
            }
        }
    }

    public static void ordenar(int[] arreglo) {
        List<Queue<Integer>> casilleros = crearCasilleros();
        int mayor = obtenerMayor(arreglo);
        int pasada = 1;

        for (int posicion = 1; mayor / posicion > 0; posicion *= 10) {
            distribuir(arreglo, casilleros, posicion);

            System.out.println();
            System.out.println("pasada " + pasada + " (posicion " + posicion + ")");
            imprimirCasilleros(casilleros);

            recolectar(arreglo, casilleros);

            System.out.println("arreglo: " + Arrays.toString(arreglo));
            pasada++;
        }
    }

    public static void main(String[] args) {
        int[] arreglo = {67, 305, 19, 482, 7, 150, 238, 91};

        System.out.println("arreglo inicial: " + Arrays.toString(arreglo));

        ordenar(arreglo);

        System.out.println();
        System.out.println("resultado final: " + Arrays.toString(arreglo));
    }
}