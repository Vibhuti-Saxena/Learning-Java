public class Exp3 {
    public static void main(String[] args) {
        int x = 8;
        int y = 3;
        float z = 4.5f;
        char a = 'B';
        boolean bool = false;

        // doing operations
        int add = x + y;
        int sub = x - y;
        int mul = x * y;
        float div = x / z;

        System.out.println("Integer values are x = " + x + " and y = " + y);
        System.out.println("Float value is " + z);
        System.out.println("Character stored is " + a);
        System.out.println("Boolean value is " + bool);

        System.out.println("\nAfter applying operators:");
        System.out.println("Addition result is " + add);
        System.out.println("Subtraction result is " + sub);
        System.out.println("Multiplication result is " + mul);
        System.out.println("Division value is " + div);
    }
}
