package matrices;
import java.util.Random;

public class Punto12 {
    public static void main(String[] args) {
        int n = 4;
        int[][] matriz = generarMatriz(n, -50, 50);
        imprimirMatriz(matriz);
        System.out.println("Suma diagonal opuesta: " + calcularSumaOpuesta(matriz));
    }

    private static int[][] generarMatriz(int n, int min, int max) {
        int[][] m = new int[n][n];
        Random r = new Random();
        for (int i = 0; i < n; i++) 
            for (int j = 0; j < n; j++) m[i][j] = r.nextInt(max - min + 1) + min;
        return m;
    }

    private static int calcularSumaOpuesta(int[][] m) {
        int suma = 0;
        int n = m.length;
        for (int i = 0; i < n; i++) suma += m[i][n - 1 - i];
        return suma;
    }

    private static void imprimirMatriz(int[][] m) {
        for (int[] fila : m) {
            for (int v : fila) System.out.print(v + "\t");
            System.out.println();
        }
    }
}