import java.util.Scanner;

public class ArraySumsecond {
    public static void main(String [] args) {
        int sum;
        int sum_array = 0;
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the sum: ");
        sum = s.nextInt();
        int arr[] = new int [5];
        System.out.println("Enter elements for the array: ");
        for(int i=0; i<5; i++){
            //arr[i] = s.nextInt();
             sum_array += Integer.parseInt(args[i]);

        }
        if (sum == sum_array){
            System.out.println("Yes the sum is correct");

        }
        else{ 
            System.out.println("No the sum is incoorect");
        }
    }
}
