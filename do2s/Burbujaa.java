package do2s;

public class Burbujaa {

    int[] Lista = new int[10];

    public void ord() {

        for (int i = 0; i < Lista.length - 1; i++) {
            for (int j = 0; j < Lista.length - 1 - i; j++) {
                if (Lista[j] > Lista[j + 1]) {
                    int temp = Lista[j];
                    Lista[j] = Lista[j + 1];
                    Lista[j + 1] = temp;
                }
            }

            System.out.print("\nPasada " + (i + 1) + ": ");
            for (int k = 0; k < Lista.length; k++) {
                System.out.print(Lista[k] + " ");
            }
            System.out.println();
            
        }
    }

    public static void main(String[] args) {
        Burbujaa b = new Burbujaa();

        for (int i = 0; i < b.Lista.length; i++) {
            b.Lista[i] = (int) (Math.random() * 100);
        }

        System.out.print("Original: ");
        for (int i = 0; i < b.Lista.length; i++) {
            System.out.print(b.Lista[i] + " ");
        }
        System.out.println();

        b.ord();
    }
}
