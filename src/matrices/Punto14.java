package matrices;

import java.util.Random;

public class Punto14 {
    public static void main(String[] args) {
        int m = 3, n = 2;
        int[][] matriz = generarMatriz(m, n);
        int[][] transpuesta = calcularTranspuesta(matriz);

        System.out.println("Matriz Inicial:");
        imprimirMatriz(matriz);

        System.out.println("\nMatriz Transpuesta:");
        imprimirMatriz(transpuesta);
    }

    private static int[][] generarMatriz(int f, int c) {
        int[][] m = new int[f][c];
        Random r = new Random();
        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) m[i][j] = r.nextInt(10);
        }
        return m;
    }

    private static int[][] calcularTranspuesta(int[][] m) {
        int filas = m.length;
        int cols = m[0].length;
        int[][] t = new int[cols][filas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < cols; j++) t[j][i] = m[i][j];
        }
        return t;
    }

    private static void imprimirMatriz(int[][] m) {
        for (int[] fila : m) {
            for (int v : fila) System.out.print(v + "\t");
            System.out.println();
        }
    }
}