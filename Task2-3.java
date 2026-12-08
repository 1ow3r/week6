import java.util.HashMap;
import java.util.Map;

public class Task2_3 {
    static Map<Integer, Long> memo = new HashMap<>();

    public static void main(String[] args) {
        int n = 40;
        
        long start = System.nanoTime();
        fibClassic(n);
        long end = System.nanoTime();
        System.out.println("Классическая рекурсия (" + n + "): " + (end - start) / 1_000_000 + " мс");

        start = System.nanoTime();
        fibMemo(n);
        end = System.nanoTime();
        System.out.printf("С мемоизацией (%d): %.3f мс\n", n, (end - start) / 1_000_000.0);
    }

    public static long fibClassic(int n) {
        if (n <= 1) return n;
        return fibClassic(n - 1) + fibClassic(n - 2);
    }

    public static long fibMemo(int n) {
        if (n <= 1) return n;
        if (memo.containsKey(n)) return memo.get(n);
        long result = fibMemo(n - 1) + fibMemo(n - 2);
        memo.put(n, result);
        return result;
    }
}