import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите n: ");
        int n = scanner.nextInt();

        // Запускаем рекурсию: n - сколько осталось вывести, 1 - текущее число k
        recursion(n, 1, 0);
    }

    /**
     * @param n - сколько чисел осталось вывести
     * @param k - текущее число, которое мы печатаем (1, 2, 3...)
     * @param count - сколько раз мы уже напечатали число k
     */
    public static void recursion(int n, int k, int count) {
        if (n == 0) {
            return; // Базовый случай: вывели нужное количество чисел
        }

        System.out.print(k + " ");

        // Если текущее число k выведено меньше k раз, продолжаем его выводить
        if (count < k - 1) {
            recursion(n - 1, k, count + 1);
        } else {
            // Иначе переходим к следующему числу (k + 1)
            recursion(n - 1, k + 1, 0);
        }
    }
}