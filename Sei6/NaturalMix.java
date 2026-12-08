package Sei6;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class NaturalMix {

    public static void crear(String nombre, int[] datos) throws IOException {

        PrintWriter escritor = new PrintWriter(nombre);
        for (int dato : datos) {
            escritor.println(dato);
        }
        escritor.close();

    }

    public static void mostrar(String nombre) throws IOException {

        Scanner lector = new Scanner(new File(nombre));
        System.out.print(nombre + ": ");
        while (lector.hasNextInt()) {
            System.out.print(lector.nextInt() + " ");
        }
        System.out.println();
        lector.close();

    }

    public static int distribuir(String origen, String aux1, String aux2) throws IOException {

        Scanner lector = new Scanner(new File(origen));
        PrintWriter escritor1 = new PrintWriter(aux1);
        PrintWriter escritor2 = new PrintWriter(aux2);
        int corridas = 0;

        if (lector.hasNextInt()) {
            PrintWriter salida = escritor1;
            int anterior = lector.nextInt();
            salida.println(anterior);
            corridas = 1;

            while (lector.hasNextInt()) {
                int actual = lector.nextInt();
                if (actual < anterior) {
                    corridas++;
                    if (salida == escritor1) {
                        salida = escritor2;
                    } else {
                        salida = escritor1;
                    }
                }
                salida.println(actual);
                anterior = actual;
            }
        }

        lector.close();
        escritor1.close();
        escritor2.close();
        return corridas;

    }

    public static void mezclar(String aux1, String aux2, String destino) throws IOException {

        Scanner lector1 = new Scanner(new File(aux1));
        Scanner lector2 = new Scanner(new File(aux2));
        PrintWriter escritor = new PrintWriter(destino);

        boolean hay1 = lector1.hasNextInt();
        boolean hay2 = lector2.hasNextInt();
        int x = 0;
        int y = 0;

        if (hay1) {
            x = lector1.nextInt();
        }
        if (hay2) {
            y = lector2.nextInt();
        }

        while (hay1 || hay2) {
            boolean fin1 = !hay1;
            boolean fin2 = !hay2;

            while (!fin1 || !fin2) {
                if (!fin1 && (fin2 || x <= y)) {
                    escritor.println(x);
                    hay1 = lector1.hasNextInt();
                    if (hay1) {
                        int siguiente = lector1.nextInt();
                        if (siguiente < x) {
                            fin1 = true;
                        }
                        x = siguiente;
                    } else {
                        fin1 = true;
                    }
                } else {
                    escritor.println(y);
                    hay2 = lector2.hasNextInt();
                    if (hay2) {
                        int siguiente = lector2.nextInt();
                        if (siguiente < y) {
                            fin2 = true;
                        }
                        y = siguiente;
                    } else {
                        fin2 = true;
                    }
                }
            }
        }

        lector1.close();
        lector2.close();
        escritor.close();

    }

    public static void main(String[] args) throws IOException {

        int[] datos = {15, 67, 3, 44, 29, 8, 91, 52, 36, 71, 12, 60, 25};

        crear("datos.txt", datos);

        System.out.println("Archivo original:");
        mostrar("datos.txt");
        System.out.println();

        int pasada = 1;
        int corridas = distribuir("datos.txt", "aux1.txt", "aux2.txt");

        while (corridas > 1) {
            System.out.println("Pasada " + pasada + " (" + corridas + " corridas)");
            mostrar("aux1.txt");
            mostrar("aux2.txt");

            mezclar("aux1.txt", "aux2.txt", "datos.txt");
            mostrar("datos.txt");
            System.out.println();

            pasada++;
            corridas = distribuir("datos.txt", "aux1.txt", "aux2.txt");
        }

        System.out.println("Archivo ordenado:");
        mostrar("datos.txt");
        
    }
}
