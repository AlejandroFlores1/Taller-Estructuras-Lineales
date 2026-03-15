package matrices;
import java.util.Random;

public class Punto15 {
    public static void main(String[] args) {
        Random r = new Random();
        int m = r.nextInt(4) + 2; 
        int n = r.nextInt(4) + 2;

        int[][] matriz = generarMatriz(m, n);
        
        System.out.println("Matriz Original (" + m + "x" + n + "):");
        imprimir(matriz);

        procesarIntercambio(matriz);
        
        System.out.println("\nMatriz tras intercambiar fila 1 y 2:");
        imprimir(matriz);
    }

    private static int[][] generarMatriz(int f, int c) {
        int[][] mat = new int[f][c];
        Random r = new Random();
        for (int i = 0; i < f; i++)
            for (int j = 0; j < c; j++) mat[i][j] = r.nextInt(10);
        return mat;
    }

    private static void procesarIntercambio(int[][] m) {
        if (m.length >= 2) {
            int[] temp = m[0];
            m[0] = m[1];
            m[1] = temp;
        }
    }

    private static void imprimir(int[][] m) {
        for (int[] fila : m) {
            for (int v : fila) System.out.print(v + "\t");
            System.out.println();
        }
    }
}