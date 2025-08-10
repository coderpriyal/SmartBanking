import com.example.models.*;
import com.example.util.*;
import com.example.transactions.*;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Final constants
        System.out.println("Welcome to " + Utils.BANK_NAME + " | IFSC: " + Utils.IFSC_CODE);

        // Account instances
        Account acc1 = new SavingsAccount("SB123", "Alice", 10000);
        Account acc2 = new CurrentAccount("CA456", "Bob", 20000);

        acc1.printAccountDetails();
        acc2.printAccountDetails();

        // Downcasting to access subclass methods
        if (acc1 instanceof SavingsAccount) {
            ((SavingsAccount) acc1).applyCashback("Festival", 5);
        }

        // Interest Calculation via Lambda
        InterestCalculator si = (p, r, y) -> (p * r * y) / 100;
        InterestCalculator ci = (p, r, y) -> p * Math.pow((1 + r / 100), y) - p;

        System.out.println("Simple Interest: " + si.calculate(10000, 5, 2));
        System.out.println("Compound Interest: " + ci.calculate(10000, 5, 2));

        // Enum switch-case
        AccountType type = AccountType.SAVINGS;
        switch (type) {
            case SAVINGS:
                System.out.println("Benefits: High interest savings.");
                break;
            case CURRENT:
                System.out.println("Benefits: High transaction limit.");
                break;
            case LOAN:
                System.out.println("Benefits: Lower loan interest.");
                break;
        }

        for (AccountType t : AccountType.values()) {
            System.out.println(t + " - Interest: " + t.getInterestRate() + "%");
        }

        // Varargs logging
        Utils.printMessages("Login success", "Account accessed", "Transaction started");

        // Transactions List
        List<TransactionProcessor> transactions = new ArrayList<>();
        transactions.add(new UPITransaction());
        transactions.add(new CardTransaction());
        transactions.add(new UPITransaction());

        // Processing transactions
        for (TransactionProcessor t : transactions) {
            t.process(500);
            t.refund(100);
        }

        // Stream API tasks
        System.out.println("Refunded transaction classes:");
        transactions.stream()
                .filter(t -> t.refund(50))
                .map(t -> t.getClass().getSimpleName())
                .forEach(System.out::println);

        long upiCount = transactions.stream()
                .filter(t -> t instanceof UPITransaction)
                .count();
        System.out.println("UPITransaction count: " + upiCount);

        System.out.println("Sorted transaction class names:");
        transactions.stream()
                .map(t -> t.getClass().getSimpleName())
                .sorted()
                .forEach(System.out::println);
    }
}
