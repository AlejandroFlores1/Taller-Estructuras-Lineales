package matrices;
import java.util.Random;

public class Punto13 {
    public static void main(String[] args) {
        int n = 3;
        int[][] matriz = new int[n][n];
        Random random = new Random();

        System.out.println("Matriz:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = random.nextInt(11);
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        int ult = n - 1;
        System.out.println("\n--- Elementos de las Esquinas ---");
        System.out.println("Superior Izquierda: " + matriz[0][0]);
        System.out.println("Superior Derecha:   " + matriz[0][ult]);
        System.out.println("Inferior Izquierda: " + matriz[ult][0]);
        System.out.println("Inferior Derecha:   " + matriz[ult][ult]);

        boolean simetrica = true;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matriz[i][j] != matriz[j][i]) simetrica = false;
            }
        }

        if (simetrica) System.out.println("\nLa matriz es simetrica.");
        else System.out.println("\nLa matriz no es simetrica.");
    }
}