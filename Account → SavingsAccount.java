class Account {

    double balance;

    void setBalance(double b) {
        balance = b;
    }
}

class SavingsAccount extends Account {

    double interest;

    void calculateInterest() {

        interest = balance * 0.05;

        System.out.println("Balance = " + balance);
        System.out.println("Interest = " + interest);
    }

    public static void main(String[] args) {

        SavingsAccount s1 = new SavingsAccount();

        s1.setBalance(10000);

        s1.calculateInterest();
    }
}