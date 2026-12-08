import java.util.*;

public class Task2_2 {
    public static void main(String[] args) {
        String[] input = {
            "Ivanov paper 10", "Petrov pens 5", "Ivanov marker 3",
            "Ivanov paper 7", "Petrov envelope 20", "Ivanov envelope 5"
        };
        processSales(input);
    }

    public static void processSales(String[] records) {
        // Map<Покупатель, Map<Товар, Количество>>
        Map<String, Map<String, Integer>> sales = new TreeMap<>();

        for (String record : records) {
            String[] parts = record.split(" ");
            String buyer = parts[0];
            String item = parts[1];
            int quantity = Integer.parseInt(parts[2]);

            sales.putIfAbsent(buyer, new TreeMap<>());
            Map<String, Integer> items = sales.get(buyer);
            items.put(item, items.getOrDefault(item, 0) + quantity);
        }

        for (Map.Entry<String, Map<String, Integer>> buyerEntry : sales.entrySet()) {
            System.out.println(buyerEntry.getKey() + ":");
            for (Map.Entry<String, Integer> itemEntry : buyerEntry.getValue().entrySet()) {
                System.out.println(itemEntry.getKey() + " " + itemEntry.getValue());
            }
        }
    }
}