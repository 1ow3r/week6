public class Task1_2 {
    public static void main(String[] args) {
        int[] prices1 = {7, 1, 5, 3, 6, 4};
        int[] prices2 = {7, 6, 4, 3, 1};
        System.out.println("Ввод: [7,1,5,3,6,4] -> Вывод: " + maxProfit(prices1));
        System.out.println("Ввод: [7,6,4,3,1] -> Вывод: " + maxProfit(prices2));
    }

    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        
        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price; // Находим минимальную цену для покупки
            } else if (price - minPrice > maxProfit) {
                maxProfit = price - minPrice; // Вычисляем максимальную прибыль
            }
        }
        return maxProfit;
    }
}