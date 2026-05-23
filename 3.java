import java.util.*;

public class FibonacciDigitFrequency {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите i (10 ≤ i ≤ 100000): ");
        int i = scanner.nextInt();

        if (i < 10 || i > 100000) {
            System.out.println("i должно быть в диапазоне 10..100000");
            return;
        }

        // Вычисление i-го числа Фибоначчи (длинная арифметика)
        String fibNumber = fibonacci(i);

        // Подсчёт частоты цифр
        int[] freq = new int[10];
        for (char ch : fibNumber.toCharArray()) {
            freq[ch - '0']++;
        }

        // Поиск максимальной частоты и самой большой цифры среди них
        int maxCount = -1;
        int bestDigit = -1;

        for (int digit = 0; digit <= 9; digit++) {
            if (freq[digit] > maxCount) {
                maxCount = freq[digit];
                bestDigit = digit;
            } else if (freq[digit] == maxCount && digit > bestDigit) {
                bestDigit = digit;
            }
        }

        // Вывод результата
        System.out.printf("[(%d, %d)]\n", maxCount, bestDigit);
    }

    // Быстрое вычисление i-го числа Фибоначчи в виде строки (BigInteger)
    private static String fibonacci(int n) {
        if (n == 0) return "0";
        if (n == 1) return "1";

        java.math.BigInteger a = java.math.BigInteger.ONE;
        java.math.BigInteger b = java.math.BigInteger.ONE;

        for (int i = 3; i <= n; i++) {
            java.math.BigInteger next = a.add(b);
            a = b;
            b = next;
        }
        return b.toString();
    }
}