import java.util.Scanner;

public class ArrayDuplicate {
    public static void main(String[] args) {
        // wap to find duplicate value in an array
        int n;
        Scanner s = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        n = s.nextInt();

        int arr[] = new int[n];
        int sum = 0;

        System.out.println("Enter elements for the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = s.nextInt();
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    sum++;
                    break; 
                }
            }
        }
        if(sum>0){
        System.out.println("Yes, there are duplicate element");}
    }
}
