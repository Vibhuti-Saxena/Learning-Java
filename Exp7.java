class Car {
    String model;
    int mileage;

    Car(String m, int mi) {
        model = m;
        mileage = mi;
    }

    void checkMileage() {
        System.out.println("Car model: " + model);
        System.out.println("Mileage: " + mileage + " km/l");

        if (mileage >= 20) {
            System.out.println("Mileage is good.");
        } else {
            System.out.println("Mileage can be better.");
        }
    }
}

class Exp7 {
    public static void main(String[] args) {
        Car c1 = new Car("City", 22);
        Car c2 = new Car("Swift", 16);

        c1.checkMileage();
        System.out.println();
        c2.checkMileage();
    }
}
