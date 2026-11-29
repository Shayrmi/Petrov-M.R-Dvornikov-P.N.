package pr_22.z1;

import java.util.Scanner;

public final class Main {
    private Main() { }

    public static void main(String[] args) {
        RpnCalculator calculator = new RpnCalculator();
        String expression;
        if (args.length > 0) {
            expression = String.join(" ", args);
        } else {
            System.out.println("RPN-калькулятор. Введите выражение, например: 2 3 + 4 5 * +");
            System.out.print("> ");
            expression = new Scanner(System.in).nextLine();
        }
        try {
            System.out.println("Результат: " + calculator.evaluate(expression));
        } catch (RuntimeException ex) {
            System.out.println("Ошибка: " + ex.getMessage());
        }
    }
}
