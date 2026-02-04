import java.util.Scanner;

public class Exp2 {
     public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int[] a = new int[3];

        System.out.println("Enter 3 numbers:");
        for (int i = 0; i < 3; i++) {
            a[i] = s.nextInt();
        }

        System.out.println("Array elements:");
        for (int i = 0; i < 3; i++) {
            System.out.println(a[i]);
        }
    }
}
