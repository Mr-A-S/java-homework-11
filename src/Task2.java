import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите натуральное число n: ");
        int n = scanner.nextInt();

        printOneToN(n);
    }

    public static void printOneToN(int n) {
        if (n == 1) {
            System.out.print("1 ");
            return;
        }
        printOneToN(n - 1);
        System.out.print(n + " ");
    }
}