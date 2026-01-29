class Car {
    int n;

    Car(int price) {
        this.n = price;
    }
}

class BMW extends Car {
    int m;

    BMW(int price, int model) {
        super(price);   
        this.m = model;
    }

    void f1() {
    }
}

class constructorsuper {
    public static void main(String[] args) {

        BMW b1 = new BMW(5000000, 2024);

        
        System.out.println("Car price: " + b1.n);
        System.out.println("BMW model: " + b1.m);
    }
}
