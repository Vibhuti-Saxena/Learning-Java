class BankAccount {
    String name;
    int balance;

    BankAccount() {
        name = "Unknown";
        balance = 0;
    }

    BankAccount(String n) {
        name = n;
        balance = 0;
    }

    BankAccount(String n, int b) {
        name = n;
        balance = b;
    }

    void deposit(int amount) {
        balance += amount;
    }

    void deposit(int amount, int bonus) {
        balance += amount + bonus;
    }

    void showDetails() {
        System.out.println("Account Holder: " + name);
        System.out.println("Balance: " + balance);
    }
}

class Exp8 {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount();
        BankAccount a2 = new BankAccount("Ravi");
        BankAccount a3 = new BankAccount("Anita", 1000);

        a1.deposit(300);
        a2.deposit(400, 50);
        a3.deposit(500);

        a1.showDetails();
        System.out.println();
        a2.showDetails();
        System.out.println();
        a3.showDetails();
    }
}
