import java.util.*;

public class Task3_2 {
    public static void main(String[] args) {
        // Тестовый ввод (Пример 1)
        int n = 3;
        List<List<String>> students = new ArrayList<>();
        students.add(Arrays.asList("Russian", "English", "Japanese"));
        students.add(Arrays.asList("Russian", "English"));
        students.add(Arrays.asList("English"));

        processLanguages(students);
    }

    public static void processLanguages(List<List<String>> students) {
        if (students.isEmpty()) return;

        // Языки, которые знают все (пересечение)
        Set<String> allKnow = new HashSet<>(students.get(0));
        // Языки, которые знает хотя бы один (объединение)
        Set<String> anyKnows = new HashSet<>();

        for (List<String> studentLangs : students) {
            allKnow.retainAll(studentLangs); // Пересечение
            anyKnows.addAll(studentLangs);   // Объединение
        }

        // Вывод для "все"
        System.out.println(allKnow.size());
        new TreeSet<>(allKnow).forEach(System.out::println);

        // Вывод для "хотя бы один"
        System.out.println(anyKnows.size());
        new TreeSet<>(anyKnows).forEach(System.out::println);
    }
}