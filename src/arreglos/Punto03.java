package arreglos;
import java.util.Random;

public class Punto03 {
    public static void main(String[] args) {
        Random random = new Random();
        int tamano = random.nextInt(6) + 5; 
        int[] numeros = new int[tamano];
        long[] factoriales = new long[tamano];

        for (int i = 0; i < tamano; i++) {
            numeros[i] = random.nextInt(10) + 1;
            factoriales[i] = calcularFactorial(numeros[i]);
            System.out.println("Numero: " + numeros[i] + " -> Factorial: " + factoriales[i]);
        }
    }

    public static long calcularFactorial(int n) {
        long resultado = 1;
        for (int i = 1; i <= n; i++) resultado *= i;
        return resultado;
    }
}