import java.util.ArrayList;

interface Payable {
    void processPayment(double amount);
    String getPaymentStatus();
}

abstract class PaymentMethod implements Payable {

    protected String accountHolder;
    protected double balance;
    protected static int totalTransactions = 0;

    public PaymentMethod(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public abstract void validateAccount();

    @Override
    public String getPaymentStatus() {
        return "Account Holder: " + accountHolder + ", Balance: $" + balance;
    }
}

class CreditCard extends PaymentMethod {

    private double creditLimit;

    public CreditCard(String accountHolder, double balance, double creditLimit) {
        super(accountHolder, balance);
        this.creditLimit = creditLimit;
    }

    @Override
    public void validateAccount() {
        if (balance < -creditLimit) {
            System.out.println("Account over credit limit.");
        }
    }

    @Override
    public void processPayment(double amount) {
        if (amount > balance + creditLimit) {
            System.out.println("Transaction Declined.");
        } else {
            balance -= amount;
            totalTransactions++;
            System.out.println("Credit Card payment of $" + amount + " processed.");
        }
    }
}

class MealPlan extends PaymentMethod {

    public MealPlan(String accountHolder, double balance) {
        super(accountHolder, balance);
    }

    @Override
    public void validateAccount() {
        if (balance < 0) {
            System.out.println("Meal plan balance cannot be negative.");
        }
    }

    @Override
    public void processPayment(double amount) {
        if (balance < amount) {
            System.out.println("Meal Plan payment declined. Insufficient balance.");
        } else {
            balance -= amount;
            totalTransactions++;
            System.out.println("Meal Plan payment of $" + amount + " processed.");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        ArrayList<Payable> paymentQueue = new ArrayList<>();

        paymentQueue.add(new CreditCard("Alex Johnson", 100.0, 200.0));
        paymentQueue.add(new MealPlan("Jamie Smith", 75.0));

        for (Payable payment : paymentQueue) {
            payment.processPayment(50.0);
        }

        System.out.println("Total Transactions: " + PaymentMethod.totalTransactions);
    }
}