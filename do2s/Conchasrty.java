package do2s;
import java.util.Arrays;

public class Conchasrty {

    static int[] arreglo = {67, 23, 89, 12, 45, 78, 34, 91, 56, 5};
    static int n = arreglo.length;

    public static void sort() {

        for (int brecha = n / 2; brecha > 0; brecha /= 2) {
            for (int i = brecha; i < n; i++) {
                int temporal = arreglo[i];
                int j = i;
                while (j >= brecha && arreglo[j - brecha] > temporal) {
                    arreglo[j] = arreglo[j - brecha];
                    j -= brecha;
                }
                arreglo[j] = temporal;
            }
            System.out.println("brecha " + brecha + ": " + Arrays.toString(arreglo));
        }
    }
    public static void main(String[] args) {

        Conchasrty.sort();
        
        System.out.println("arreglo inicial: " + Arrays.toString(arreglo));
        System.out.println("resultado final: " + Arrays.toString(arreglo));
    }
}