import java.util.Scanner;

class Exp5 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] one = new int[4];
        int sumOne = 0;

        System.out.println("Enter elements for one dimensional array:");
        for (int i = 0; i < one.length; i++) {
            one[i] = s.nextInt();
            sumOne += one[i];
        }

        System.out.println("Sum of 1D array elements is " + sumOne);

        int[][] two = new int[2][3];
        int sumTwo = 0;

        System.out.println("\nEnter elements for two dimensional array:");
        for (int i = 0; i < two.length; i++) {
            for (int j = 0; j < two[i].length; j++) {
                two[i][j] = s.nextInt();
                sumTwo = sumTwo + two[i][j];
            }
        }

        System.out.println("Sum of 2D array elements is " + sumTwo);
    }
}
