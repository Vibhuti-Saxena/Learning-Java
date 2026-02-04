
import java.util.Scanner;

class Exp12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many strings? ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] arr = new String[n];

        System.out.println("Enter strings:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLine();
        }

        boolean equal = true;

        for (int i = 1; i < n; i++) {
            if (!arr[0].equals(arr[i])) {
                equal = false;
                break;
            }
        }

        if (equal) {
            System.out.println("All strings are same");
        } else {
            System.out.println("Strings are not same");
        }
    }
}