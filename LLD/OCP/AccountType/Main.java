package AccountType;

public class Main {
    public static void main(String[] args) {
        Account savings = new SavingsAccount(10000.0);
        Account fd = new FixedDepositAccount(50000.0);

        System.out.println("Savings Account Interest: " + savings.calculateInterest());
        System.out.println("Fixed Deposit Account Interest: " + fd.calculateInterest());
    }
}

