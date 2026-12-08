public class Task1_3 {
    public static void main(String[] args) {
        // Пример 1
        int[] height1 = {1,8,6,2,5,4,8,3,7};
        
        // Добавляем вывод входных данных для соответствия скриншоту
        System.out.print("Ввод: ");
        for (int i = 0; i < height1.length; i++) {
            System.out.print(height1[i]);
            if (i < height1.length - 1) System.out.print(",");
        }
        System.out.println(); // Перенос строки
        
        // Вывод результата
        System.out.println("Вывод: " + maxArea(height1));
    }

    public static int maxArea(int[] height) {
        int maxArea = 0;
        int left = 0;
        int right = height.length - 1;

        while (left < right) {
            // Площадь = min(высота_левой, высота_правой) * ширина
            int currentArea = Math.min(height[left], height[right]) * (right - left);
            maxArea = Math.max(maxArea, currentArea);

            // Двигаем указатель, который указывает на меньшую высоту
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }
}