class BankAccount {

    int balance = 10000;

    void deposit(int amount) {
        balance += amount;
    }

    void withdraw(int amount) {
        balance -= amount;
    }

    void display() {
        System.out.println("Balance = " + balance);
    }

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount();

        b1.deposit(5000);
        b1.withdraw(2000);

        b1.display();
    }
}