import java.util.ArrayList;
import java.util.Date;
import java.text.SimpleDateFormat;

class Transaction {
    private String type;
    private double amount;
    private String date;

    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }

    @Override
    public String toString() {
        return "[" + date + "] " + type + ": $" + String.format("%.2f", amount);
    }
}

class Account {
    private String accountHolder;
    private double balance;
    private ArrayList<Transaction> transactionHistory;

    public Account(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add(new Transaction("Initial Balance", initialBalance));
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add(new Transaction("Deposit", amount));
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add(new Transaction("Withdraw", amount));
            System.out.println("Withdrawal successful.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            System.out.println("Withdrawal amount must be positive.");
        }
    }

    public double getBalance() {
        return balance;
    }

    public void printTransactionHistory() {
        System.out.println("\nTransaction History for " + accountHolder + ":");
        for (Transaction t : transactionHistory) {
            System.out.println(t);
        }
    }
}

public class BankSimulation {
    public static void main(String[] args) {
        Account account1 = new Account("Alice", 1000);

        account1.deposit(500);
        account1.withdraw(200);
        account1.withdraw(1500); // Should print an error
        account1.deposit(-50);   // Should print an error

        System.out.println("\nCurrent Balance: $" + String.format("%.2f", account1.getBalance()));
        account1.printTransactionHistory();
    }
}
