package matrices;

import java.util.Random;

public class Punto11 {
    public static void main(String[] args) {
        Random random = new Random();
        int filas = 3;
        int columnas = 3;
        int[][] matriz = new int[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j] = random.nextInt(50) + 1;
            }
        }

        int numeroABuscar = random.nextInt(50) + 1;
        boolean encontrado = false;

        System.out.println("Matriz generada:");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\nBuscando el numero: " + numeroABuscar);

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (matriz[i][j] == numeroABuscar) {
                    System.out.println("Numero encontrado en la posicion: Fila " + i + ", Columna " + j);
                    encontrado = true;
                    break; 
                }
            }
            if (encontrado) break; 
        }

        if (!encontrado) {
            System.out.println("El numero " + numeroABuscar + " no se encuentra en la matriz.");
        }
    }
}