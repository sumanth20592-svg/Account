import java.util.*;

class Account {
    String name;
    double balance;
    List<String> history = new ArrayList<>();

    Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
        history.add("Account opened with balance: " + balance);
    }

    void deposit(double amount) {
        balance += amount;
        history.add("Deposited: " + amount + " | Balance: " + balance);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            history.add("Withdrew: " + amount + " | Balance: " + balance);
        } else {
            history.add("Failed withdrawal of " + amount + " (Insufficient balance)");
        }
    }

    void showHistory() {
        System.out.println("\nTransaction History of " + name + ":");
        for (String h : history) {
            System.out.println(h);
        }
    }
}

public class BankSimulation {
    public static void main(String[] args) {
        Account acc1 = new Account("Sumanth", 5000);

        acc1.deposit(2000);
        acc1.withdraw(3000);
        acc1.withdraw(6000);
        acc1.showHistory();
    }
}
