package arraylist;
import java.util.ArrayList;
import java.util.Random;

public class Punto06 {
    public static void main(String[] args) {
        ArrayList<Integer> lista = new ArrayList<>();
        Random r = new Random();
        int num, suma = 0;
        do {
            num = r.nextInt(21) - 10;
            lista.add(num);
            suma += num;
        } while (num != 10);
        System.out.println(lista);
        System.out.println(suma);
        System.out.println((double) suma / lista.size());
    }
}