package week12;

import java.time.LocalDateTime;

/**
 * Simple transaction record class
 */
public class Transaction {
    public enum Type { CREDIT, DEBIT }

    private final Type type;
    private final double amount;
    private final LocalDateTime timestamp;

    public Transaction(Type type, double amount) {
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    public Type getType() { return type; }
    public double getAmount() { return amount; }
    public LocalDateTime getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return String.format("[%s] %.2f at %s", type, amount, timestamp.toString());
    }
}

