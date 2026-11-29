package pr_22.z2;

import pr_22.z1.RpnCalculator;

/** Model in MVC: validates and evaluates the RPN expression. */
public final class CalculatorModel {
    private final RpnCalculator calculator = new RpnCalculator();
    public String calculate(String expression) {
        return Double.toString(calculator.evaluate(expression));
    }
}
