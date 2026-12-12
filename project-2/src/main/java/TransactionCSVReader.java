import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public abstract class TransactionCSVReader {
    
    public static List<Transaction> readTransactions(String filePath) {
        List<Transaction> transactions = new ArrayList<>();
        try {
            URL url = java.net.URI.create(filePath).toURL();
            try (BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    String[] values = line.split(",");
                    if (values.length >= 3) {
                        String date = values[0].trim();
                        double amount = Double.parseDouble(values[1].trim());
                        String description = values[2].trim();
                        transactions.add(new Transaction(date, amount, description));
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Помилка при читанні файлу: " + e.getMessage());
        }
        return transactions;
    }
}