import java.util.Scanner;

class Exp6 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String a = s.nextLine();

        System.out.println("String is: " + a);
        System.out.println("Length is: " + a.length());
        System.out.println("Uppercase: " + a.toUpperCase());
        System.out.println("Lowercase: " + a.toLowerCase());

        System.out.println("First character: " + a.charAt(0));
        System.out.println("String after adding text: " + a + " Java");
    }
}
