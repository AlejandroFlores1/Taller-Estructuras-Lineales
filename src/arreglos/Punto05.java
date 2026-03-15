package arreglos;
import java.util.Random;
public class Punto05 {
    public static void main(String[] args) {
        int[] a = new int[20], b = new int[20];
        Random r = new Random();
        for (int i = 0; i < 20; i++) {
            a[i] = r.nextInt(900) + 10;
            b[i] = inv(a[i]);
        }
        for (int x : a) System.out.print(x + " ");
        System.out.println("\nInvertidos:");
        for (int x : b) System.out.print(x + " ");
    }
    public static int inv(int n) {
        int res = 0;
        while (n != 0) { res = res * 10 + (n % 10); n /= 10; }
        return res;
    }
}