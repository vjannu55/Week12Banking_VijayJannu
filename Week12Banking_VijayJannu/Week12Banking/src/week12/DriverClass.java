package week12;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;

/**
 * DriverClass with main() - follows your notes:
 * - Reads dynamic inputs
 * - Uses HashSet<Account>
 * - Demonstrates duplicate prevention
 * - Performs 5 credits and 3 debits per account
 * - Iterates using Iterator and prints details
 */
public class DriverClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<Account> accounts = new HashSet<>();

        System.out.print("How many accounts will you create? ");
        int n = readInt(sc);

        for (int i = 1; i <= n; i++) {
            System.out.println("\n--- Creating account " + i + " of " + n + " ---");
            System.out.print("Enter account number (string): ");
            String accNo = sc.next().trim();
            sc.nextLine(); // consume newline
            System.out.print("Enter owner name: ");
            String owner = sc.nextLine().trim();
            System.out.print("Enter initial balance (number): ");
            double initialBal = readDouble(sc);

            Account a = new Account(accNo, owner, initialBal);

            boolean added = accounts.add(a);
            if (!added) {
                System.out.println("Duplicate account number detected. HashSet prevented adding duplicate account: " + accNo);
            } else {
                System.out.println("Account added: " + accNo);
            }

            // Optional explicit duplicate attempt to show behavior
            System.out.print("Try adding the same account again to demonstrate duplicate prevention? (y/n): ");
            String ans = sc.next().trim().toLowerCase();
            if ("y".equals(ans)) {
                Account dup = new Account(accNo, owner, initialBal);
                boolean addedDup = accounts.add(dup);
                System.out.println("Attempt to add duplicate returned: " + addedDup + ". HashSet size: " + accounts.size());
            }

            // 5 credits
            System.out.println("Enter 5 credit amounts:");
            for (int c = 1; c <= 5; c++) {
                System.out.print("Credit " + c + " amount: ");
                double amt = readDouble(sc);
                a.deposit(amt);
            }

            // 3 debits
            System.out.println("Enter 3 debit amounts:");
            for (int d = 1; d <= 3; d++) {
                System.out.print("Debit " + d + " amount: ");
                double amt = readDouble(sc);
                a.withdraw(amt);
            }
        }

        // Summary of accounts
        System.out.println("\nTotal unique accounts stored in HashSet: " + accounts.size());

        // Iterate using Iterator
        System.out.println("\nIterating accounts using Iterator:");
        Iterator<Account> it = accounts.iterator();
        int totalTransactions = 0;
        double combinedBalance = 0.0;

        while (it.hasNext()) {
            Account acc = it.next();
            System.out.println(acc.toString());
            System.out.println("Transactions (count = " + acc.getTransactionCount() + "):");
            for (Transaction t : acc.getTransactions()) {
                System.out.println("  " + t);
            }
            totalTransactions += acc.getTransactionCount();
            combinedBalance += acc.getBalance();
            System.out.println();
        }

        System.out.println("Summary: Total transactions across all accounts: " + totalTransactions);
        System.out.printf("Summary: Combined balance across all accounts: %.2f%n", combinedBalance);

        sc.close();
        System.out.println("Program finished.");
    }

    // small safe input helpers
    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid integer: ");
            sc.next();
        }
        return sc.nextInt();
    }

    private static double readDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.print("Please enter a valid number: ");
            sc.next();
        }
        return sc.nextDouble();
    }
}
