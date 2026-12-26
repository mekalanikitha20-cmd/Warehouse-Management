import java.nio.file.*;
import java.util.*;

public class MovementService {

    static Map<String, Integer> stock = new HashMap<>();

    static String move(String sku, String direction,
                       int quantity, String warehouse) {

        if (sku == null || sku.trim().isEmpty()
                || warehouse == null
                || warehouse.trim().isEmpty()
                || quantity <= 0) {
            return "REJECTED: Invalid input";
        }

        String key = sku + "|" + warehouse;
        int balance = stock.getOrDefault(key, 0);

        if ("in".equals(direction)) {
            balance += quantity;

        } else if ("out".equals(direction)) {

            if (quantity > balance) {
                return "REJECTED: Insufficient stock";
            }

            balance -= quantity;

        } else {
            return "REJECTED: Invalid direction";
        }

        stock.put(key, balance);

        return "ACCEPTED: Balance = " + balance;
    }

    public static void main(String[] args)
            throws Exception {

        List<String> lines = Files.readAllLines(
                Paths.get("practice-data.csv"));

        System.out.println("Stock Movement Results");

        for (int i = 1; i < lines.size(); i++) {

            String[] data = lines.get(i).split(",", -1);

            if (data.length != 5 || data[0].trim().isEmpty()) {
                System.out.println("REJECTED: Invalid row");
                continue;
            }

            try {
                int quantity = Integer.parseInt(data[3].trim());

                String result = move(
                    data[1].trim(),
                    data[2].trim(),
                    quantity,
                    data[4].trim()
                );

                System.out.println(data[0] + " " + result);

            } catch (NumberFormatException e) {
                System.out.println(data[0]
                        + " REJECTED: Invalid quantity");
            }
        }

        System.out.println("\nValidation Tests");

        stock.clear();

        System.out.println("T01: "
                + move("TEST", "in", 10, "WH-A"));

        System.out.println("T02: "
                + move("", "in", 5, "WH-A"));

        System.out.println("T03: "
                + move("TEST", "out", 15, "WH-A"));
    }
}