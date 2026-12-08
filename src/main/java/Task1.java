import java.util.Scanner;

public class Task1 {
    public static double exp(double x, int n) {
        double sum = 1;
        double item = 1;
        for (int i = 1; i <= n; i += 1) {
            item = item * x / i;
            sum = sum + item;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите X: ");
        double x = in.nextDouble();
        System.out.print("Введите N > 0: ");
        int n = in.nextInt();

        if (n <= 0) {
            System.out.println("Ошибка: N должно быть больше 0");
            return;
        }
        System.out.println("exp(X) ~ " + exp(x, n));
    }
}
