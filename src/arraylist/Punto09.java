package arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Punto09 {
    public static void main(String[] args) {
        ArrayList<Integer> listaNumeros = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < 20; i++) {
            listaNumeros.add(random.nextInt(100) + 1);
        }

        System.out.println("Lista original: " + listaNumeros);

        Collections.sort(listaNumeros);
        System.out.println("Orden ascendente: " + listaNumeros);

        listaNumeros.sort(Collections.reverseOrder());
        System.out.println("Orden descendente: " + listaNumeros);
    }
}