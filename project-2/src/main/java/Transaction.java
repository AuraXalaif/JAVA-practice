import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Transaction {
    private String date; // Формат "dd-MM-yyyy"
    private double amount;
    private String description;
}