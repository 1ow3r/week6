import java.util.*;

public class Task3_1 {
    public static void main(String[] args) {
        List<Integer> listWithDuplicates = Arrays.asList(1, 2, 2, 3, 4, 4, 5, 1);
        Set<Integer> uniqueElements = new HashSet<>(listWithDuplicates);
        System.out.println("Исходный: " + listWithDuplicates);
        System.out.println("Без дубликатов: " + uniqueElements);
    }
}