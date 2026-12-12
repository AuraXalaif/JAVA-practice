import java.util.List;
import java.util.Map;

public abstract class TransactionReportGenerator {

    public static void printBalanceReport(double totalBalance) {
        System.out.printf("Загальний баланс: %.2f грн%n", totalBalance);
    }

    public static void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.println("Кількість транзакцій за " + monthYear + ": " + count);
    }

    public static void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("\n--- 10 найбільших витрат ---");
        for (Transaction expense : topExpenses) {
            System.out.printf("%s: %.2f грн (%s)%n", expense.getDescription(), expense.getAmount(), expense.getDate());
        }
    }

    public static void printCategoryExpensesHistogram(Map<String, Double> categoryExpenses) {
        System.out.println("\n--- Звіт по категоріях витрат (1 '*' = 1000 грн) ---");
        for (Map.Entry<String, Double> entry : categoryExpenses.entrySet()) {
            int stars = (int) (entry.getValue() / 1000);
            String visual = "*".repeat(Math.max(1, stars)); // Щоб вивести хоча б 1 зірочку, якщо менше 1000
            System.out.printf("%-20s | %-10s (%.2f грн)%n", entry.getKey(), visual, entry.getValue());
        }
    }
}