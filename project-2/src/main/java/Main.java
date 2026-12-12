import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String filePath = "https://informer.com.ua/dut/java/pr2.csv";

        // 1. Отримання даних
        List<Transaction> transactions = TransactionCSVReader.readTransactions(filePath);

        // 2. Баланс
        double totalBalance = TransactionAnalyzer.calculateTotalBalance(transactions);
        TransactionReportGenerator.printBalanceReport(totalBalance);

        // 3. Кількість за місяць
        String monthYear = "01-2024";
        int count = TransactionAnalyzer.countTransactionsByMonth(transactions, monthYear);
        TransactionReportGenerator.printTransactionsCountByMonth(monthYear, count);

        // 4. Топ-10 витрат
        List<Transaction> topExpenses = TransactionAnalyzer.findTopExpenses(transactions);
        TransactionReportGenerator.printTopExpensesReport(topExpenses);

        // 5. Гістограма по категоріях
        TransactionReportGenerator.printCategoryExpensesHistogram(TransactionAnalyzer.calculateExpensesByCategory(transactions));

        // 6. Макс і мін витрати за період
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate start = LocalDate.parse("01-01-2024", formatter);
        LocalDate end = LocalDate.parse("31-12-2024", formatter);

        System.out.println("\n--- Аналіз за період " + start.format(formatter) + " - " + end.format(formatter) + " ---");
        
        TransactionAnalyzer.findMaxExpenseInPeriod(transactions, start, end).ifPresent(t ->
                System.out.printf("Найбільша витрата: %s (%.2f грн)%n", t.getDescription(), t.getAmount())
        );
        
        TransactionAnalyzer.findMinExpenseInPeriod(transactions, start, end).ifPresent(t ->
                System.out.printf("Найменша витрата: %s (%.2f грн)%n", t.getDescription(), t.getAmount())
        );
    }
}