import java.util.Scanner;
class Car{
    int model_year;
    int mileage;

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        Car c1 = new Car();
        Car c2 = new Car();
        System.out.println("Enter car 1s model year: ");
        c1.model_year = sc.nextInt();
        System.out.println("Enter car 1s model year: ");
        c1.mileage = sc.nextInt();
        System.out.println("Car1s model year and mileage is: ");
        System.out.println(c1.model_year);
    
        System.out.println(c1.mileage);

        System.out.println("Enter car 2s model year: ");
        c2.model_year = sc.nextInt();
        System.out.println("Enter car 2s mileage: ");
        c2.mileage = sc.nextInt();

        System.out.println("Car 2s model year and mileage is: ");
        System.out.println(c2.model_year);
        System.out.println(c2.mileage);
    }
}
