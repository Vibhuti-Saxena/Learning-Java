abstract class Machine {
    abstract void start();

    void info() {
        System.out.println("Machine is ready to use");
    }
}

interface Service {
    void serviceType();
}

class Printer extends Machine implements Service {

    void start() {
        System.out.println("Printer is starting");
    }

    public void serviceType() {
        System.out.println("Printer needs regular servicing");
    }
}

class Exp10 {
    public static void main(String[] args) {
        Machine m = new Printer();
        m.start();
        m.info();

        Service s = new Printer();
        s.serviceType();
    }
}
