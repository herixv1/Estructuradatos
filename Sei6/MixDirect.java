package Sei6;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class MixDirect {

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

    public static int contar(String nombre) throws IOException {

        Scanner lector = new Scanner(new File(nombre));
        int total = 0;
        while (lector.hasNextInt()) {
            lector.nextInt();
            total++;
        }
        lector.close();
        return total;

    }

    public static void distribuir(String origen, String aux1, String aux2, int longitud) throws IOException {

        Scanner lector = new Scanner(new File(origen));
        PrintWriter escritor1 = new PrintWriter(aux1);
        PrintWriter escritor2 = new PrintWriter(aux2);
        boolean turno = true;

        while (lector.hasNextInt()) {
            for (int i = 0; i < longitud && lector.hasNextInt(); i++) {
                if (turno) {
                    escritor1.println(lector.nextInt());
                } else {
                    escritor2.println(lector.nextInt());
                }
            }
            turno = !turno;
        }

        lector.close();
        escritor1.close();
        escritor2.close();

    }

    public static void mezclar(String aux1, String aux2, String destino, int longitud) throws IOException {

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
            int cont1 = 0;
            int cont2 = 0;

            while (true) {
                boolean activo1 = hay1 && cont1 < longitud;
                boolean activo2 = hay2 && cont2 < longitud;

                if (!activo1 && !activo2) {
                    break;
                }

                if (activo1 && (!activo2 || x <= y)) {
                    escritor.println(x);
                    cont1++;
                    hay1 = lector1.hasNextInt();
                    if (hay1) {
                        x = lector1.nextInt();
                    }
                } else {
                    escritor.println(y);
                    cont2++;
                    hay2 = lector2.hasNextInt();
                    if (hay2) {
                        y = lector2.nextInt();
                    }
                }
            }
        }

        lector1.close();
        lector2.close();
        escritor.close();
    }

    public static void main(String[] args) throws IOException {

        int[] datos = {45, 67, 12, 89, 3, 56, 21, 34, 7};

        crear("datos.txt", datos);

        System.out.println("Archivo original:");
        mostrar("datos.txt");
        System.out.println();

        int total = contar("datos.txt");
        int pasada = 1;

        for (int longitud = 1; longitud < total; longitud *= 2) {
            distribuir("datos.txt", "aux1.txt", "aux2.txt", longitud);
            System.out.println("Pasada " + pasada + " (bloques de " + longitud + ")");
            mostrar("aux1.txt");
            mostrar("aux2.txt");

            mezclar("aux1.txt", "aux2.txt", "datos.txt", longitud);
            mostrar("datos.txt");
            System.out.println();
            pasada++;
        }

        System.out.println("Archivo ordenado:");
        mostrar("datos.txt");

    }
}