package arraylist;

import java.util.ArrayList;
import java.util.Random;

public class Punto07 {
    public static void main(String[] args) {
        ArrayList<Integer> listaNumeros = new ArrayList<>();
        Random random = new Random();

        for (int i = 1; i <= 20; i++) {
            listaNumeros.add(i * 2);
        }
        System.out.println("Lista inicial: " + listaNumeros);

        int numeroAInsertar = random.nextInt(41); 
        int posicion = 0;
        
        while (posicion < listaNumeros.size() && listaNumeros.get(posicion) < numeroAInsertar) {
            posicion++;
        }
        
        listaNumeros.add(posicion, numeroAInsertar);
        System.out.println("Se inserto el " + numeroAInsertar + " en la posicion " + posicion);
        System.out.println("Lista con insercion: " + listaNumeros);

        int indiceAEliminar = random.nextInt(listaNumeros.size());
        int valorBorrado = listaNumeros.get(indiceAEliminar);
        
        listaNumeros.remove(Integer.valueOf(valorBorrado));
        
        System.out.println("Se elimino el valor: " + valorBorrado);
        System.out.println("Lista final: " + listaNumeros);
    }
}