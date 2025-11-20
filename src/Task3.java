import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите A: ");
        int a = scanner.nextInt();
        System.out.print("Введите B: ");
        int b = scanner.nextInt();

        printAtoB(a, b);
    }

    public static void printAtoB(int a, int b) {
        System.out.print(a + " ");
        if (a == b) {
            return;
        }
        if (a < b) {
            printAtoB(a + 1, b);
        } else {
            printAtoB(a - 1, b);
        }
    }
}