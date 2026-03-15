package arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Punto08 {
    public static void main(String[] args) {
        ArrayList<Integer> listaNumeros = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < 100; i++) {
            listaNumeros.add(random.nextInt(20) + 1);
        }

        int moda = 0;
        int frecuenciaMaxima = 0;

        System.out.println("Numero\tFrecuencia");
        System.out.println("-------------------");

        for (int i = 1; i <= 20; i++) {
            int frecuencia = Collections.frequency(listaNumeros, i);
            System.out.println(i + "\t" + frecuencia);

            if (frecuencia > frecuenciaMaxima) {
                frecuenciaMaxima = frecuencia;
                moda = i;
            }
        }

        System.out.println("-------------------");
        System.out.println("El numero que mas se repite es: " + moda);
        System.out.println("Con una frecuencia de: " + frecuenciaMaxima);
    }
}