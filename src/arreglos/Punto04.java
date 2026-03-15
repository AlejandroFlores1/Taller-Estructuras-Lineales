package arreglos;
import java.util.Random;

public class Punto04 {
    public static void main(String[] args) {
        int[] numeros = new int[25];
        Random r = new Random();
        
        for (int i = 0; i < 25; i++) {
            numeros[i] = r.nextInt(101) - 50;
        }

        int menor = numeros[0];
        int mayor = numeros[0];

        for (int n : numeros) {
            if (n < menor) menor = n;
            if (n > mayor) mayor = n;
        }

        System.out.println("Numero menor: " + menor);
        System.out.println("Numero mayor: " + mayor);
    }
}