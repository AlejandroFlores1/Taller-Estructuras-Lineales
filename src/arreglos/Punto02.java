package arreglos;

public class Punto02 {
    public static void main(String[] args) {
        int[] pares = new int[100];
        for (int i = 0; i < 100; i++) {
            pares[i] = (i + 1) * 2;
        }

        System.out.println("En una sola linea:");
        for (int p : pares) System.out.print(p + " ");

        System.out.println("\n\nEn 10 lineas:");
        for (int i = 0; i < 100; i++) {
            System.out.print(pares[i] + "\t");
            if ((i + 1) % 10 == 0) System.out.println(" <- Linea " + ((i/10)+1));
        }
    }
}