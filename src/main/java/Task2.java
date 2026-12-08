public class Task2 {
    public static double sinDeg(int degrees) {
        return Math.sin(Math.toRadians(degrees));
    }

    public static void main(String[] args) {
        for (int x = 0; x <= 90; x += 5) {
            System.out.println("sin(" + x + ") = " + sinDeg(x));
        }
    }
}
