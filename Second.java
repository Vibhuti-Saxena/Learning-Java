import java.util.Scanner;

class Second {

    public static void main(String[] args) {

        Scanner obj = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = obj.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = obj.nextInt();
        }

        System.out.println("You entered:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }

        obj.close();
    }
}
