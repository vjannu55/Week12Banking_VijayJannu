package week12;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Account class
 * - identifies accounts by accNo (duplicates prevented by HashSet using equals/hashCode)
 * - keeps balance, owner (optional), and a list of transactions
 */
public class Account {
    private String accNo;
    private String ownerName;
    private double balance;
    private final List<Transaction> transactions = new ArrayList<>();

    public Account(String accNo, String ownerName, double initialBalance) {
        this.accNo = accNo;
        this.ownerName = ownerName;
        this.balance = initialBalance;
    }

    // Deposit (credit)
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive. Skipping.");
            return;
        }
        balance += amount;
        transactions.add(new Transaction(Transaction.Type.CREDIT, amount));
    }

    // Withdraw (debit)
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdraw amount must be positive. Skipping.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance for withdrawal of " + amount + " on account " + accNo + ". Skipping.");
            return;
        }
        balance -= amount;
        transactions.add(new Transaction(Transaction.Type.DEBIT, amount));
    }

    public String getAccNo() { return accNo; }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }
    public int getTransactionCount() { return transactions.size(); }
    public List<Transaction> getTransactions() { return new ArrayList<>(transactions); }

    @Override
    public String toString() {
        return String.format("Account[accNo=%s, owner=%s, balance=%.2f, txCount=%d]",
                accNo, ownerName, balance, getTransactionCount());
    }

    // Equality is based on account number only (so HashSet will prevent duplicates by accNo)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Account)) return false;
        Account account = (Account) o;
        return Objects.equals(accNo, account.accNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accNo);
    }
}

