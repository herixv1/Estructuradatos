package Sei6;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Intercalacion {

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

    public static void intercalar(String nombre1, String nombre2, String destino) throws IOException {
        Scanner lector1 = new Scanner(new File(nombre1));
        Scanner lector2 = new Scanner(new File(nombre2));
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

        while (hay1 && hay2) {
            if (x <= y) {
                escritor.println(x);
                hay1 = lector1.hasNextInt();
                if (hay1) {
                    x = lector1.nextInt();
                }
            } else {
                escritor.println(y);
                hay2 = lector2.hasNextInt();
                if (hay2) {
                    y = lector2.nextInt();
                }
            }
        }

        while (hay1) {
            escritor.println(x);
            hay1 = lector1.hasNextInt();
            if (hay1) {
                x = lector1.nextInt();
            }
        }

        while (hay2) {
            escritor.println(y);
            hay2 = lector2.hasNextInt();
            if (hay2) {
                y = lector2.nextInt();
            }
        }

        lector1.close();
        lector2.close();
        escritor.close();
    }

    public static void main(String[] args) throws IOException {
        int[] primero = {3, 12, 25, 67, 90};
        int[] segundo = {5, 18, 40, 55, 72, 99};

        crear("archivo1.txt", primero);
        crear("archivo2.txt", segundo);

        System.out.println("Archivos ordenados:");
        mostrar("archivo1.txt");
        mostrar("archivo2.txt");

        intercalar("archivo1.txt", "archivo2.txt", "resultado.txt");

        System.out.println();
        System.out.println("Despues de intercalar:");
        mostrar("resultado.txt");
    }
}