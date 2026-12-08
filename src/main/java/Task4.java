import java.util.Scanner;

public class Task4 {
    public static double powerSum(double a) {
        double a2 = a * a;
        double a4 = a2 * a2;
        double a6 = a4 * a2;
        return a2 + a4 + a6;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите A: ");
        double a = in.nextDouble();
        System.out.println("A^2 + A^4 + A^6 = " + powerSum(a));
    }
}
