package Constructor2;

class BankAccount5 {
    String name;
    double balance;

    BankAccount5(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amount) {
        this.balance += amount;
    }

    void withdraw(double amount) {
        this.balance -= amount;
    }

    void display() {
        System.out.println(name + " Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount5 b = new BankAccount5("Seenu", 1000);
        b.deposit(500);
        b.withdraw(200);
        b.display();
    }
}
