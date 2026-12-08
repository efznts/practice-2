import java.util.Scanner;

public class Task5 {
    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = in.nextLine();
            if (choice.equals("1")) {
                calculate();
            } else if (choice.equals("2")) {
                printAbout();
            } else if (choice.equals("3")) {
                printAuthor();
            } else if (choice.equals("4")) {
                running = false;
            } else {
                System.out.println("Нет такого пункта, попробуйте ещё раз");
            }
        }
        System.out.println("Программа завершена");
    }

    static void printMenu() {
        System.out.println();
        System.out.println("1 - Выполнить расчёт");
        System.out.println("2 - Информация о программе");
        System.out.println("3 - Информация о разработчике");
        System.out.println("4 - Выход");
        System.out.print("Выберите пункт: ");
    }

    static void printAbout() {
        System.out.println("Программа считает кинетическую энергию тела: E = m * v * v / 2");
    }

    static void printAuthor() {
        System.out.println("Беспамятных Е. РИ-250932");
    }

    static void calculate() {
        double m = readNumber("Введите массу m (кг, > 0)", 0, false);
        if (m < 0) {
            return;
        }
        double v = readNumber("Введите скорость v (м/с, >= 0)", 0, true);
        if (v < 0) {
            return;
        }
        System.out.println("E = " + kineticEnergy(m, v) + " Дж");
    }

    static double readNumber(String prompt, double min, boolean minAllowed) {
        while (true) {
            System.out.print(prompt + "(q - для выхода в меню): ");
            String text = in.nextLine().trim().replace(',', '.');
            if (text.equals("q")) {
                return -1;
            }
            try {
                double value = Double.parseDouble(text);
                if (value > min || (minAllowed && value == min)) {
                    return value;
                }
                System.out.println("Недопустимое значение, попробуйте ещё раз");
            } catch (NumberFormatException e) {
                System.out.println("Это не число, попробуйте ещё раз");
            }
        }
    }

    static double kineticEnergy(double m, double v) {
        return m * v * v / 2;
    }
}
