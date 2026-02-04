class Employee {
    String name;
    int salary;

    Employee(String n, int s) {
        name = n;
        salary = s;
    }

    void showRole() {
        System.out.println("Employee works for the company");
    }

    void showSalary() {
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {

    Manager(String n, int s) {
        super(n, s);
    }

    void showRole() {
        System.out.println("Manager manages the team");
    }
}

class Developer extends Employee {

    Developer(String n, int s) {
        super(n, s);
    }

    void showRole() {
        System.out.println("Developer writes code");
    }
}

class Exp9 {
    public static void main(String[] args) {
        Employee e1 = new Manager("Rahul", 50000);
        Employee e2 = new Developer("Sneha", 40000);

        e1.showRole();
        e1.showSalary();

        System.out.println();

        e2.showRole();
        e2.showSalary();
    }
}
