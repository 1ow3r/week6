import java.util.*;

public class Task2_1 {
    public static void main(String[] args) {
        // Тестовый ввод (соответствует 2-му примеру на скриншоте)
        String[] input = {
            "3",
            "apple - malum, pomum, popula",
            "fruit - baca, bacca, popum",
            "punishment - malum, multa"
        };
        processDictionary(input);
    }

    public static void processDictionary(String[] lines) {
        int n = Integer.parseInt(lines[0]);
        Map<String, List<String>> latinToEnglish = new TreeMap<>();

        for (int i = 1; i <= n; i++) {
            String[] parts = lines[i].split(" - ");
            String englishWord = parts[0];
            String[] latinWords = parts[1].split(", ");

            for (String latinWord : latinWords) {
                latinToEnglish.putIfAbsent(latinWord, new ArrayList<>());
                latinToEnglish.get(latinWord).add(englishWord);
            }
        }

        System.out.println(latinToEnglish.size());
        for (Map.Entry<String, List<String>> entry : latinToEnglish.entrySet()) {
            List<String> engWords = entry.getValue();
            Collections.sort(engWords); // Сортируем переводы
            System.out.println(entry.getKey() + " - " + String.join(", ", engWords));
        }
    }
}