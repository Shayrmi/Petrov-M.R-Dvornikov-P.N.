package pr_22.z3;

import pr_22.z1.RpnCalculator;

/** Dependency-free tests so the project can be compiled with a plain JDK. */
public final class RpnCalculatorTest {
    private int passed;
    public static void main(String[] args) { new RpnCalculatorTest().run(); }
    private void run() {
        RpnCalculator calculator = new RpnCalculator();
        check("2 3 +", 5, calculator);
        check("2 3 * 4 5 * +", 26, calculator);
        check("2 3 4 * +", 14, calculator);
        check("8 2 /", 4, calculator);
        check("5.5 0.5 +", 6, calculator);
        expectFailure(() -> calculator.evaluate("1 2 + *"));
        expectFailure(() -> calculator.evaluate("1 0 /"));
        expectFailure(() -> calculator.evaluate("1 two +"));
        expectFailure(() -> calculator.evaluate("1 2"));
        System.out.println("RPN tests passed: " + passed);
    }
    private void check(String input, double expected, RpnCalculator calculator) {
        double actual = calculator.evaluate(input);
        if (Math.abs(actual - expected) > 1e-9) throw new AssertionError(input + ": expected " + expected + ", got " + actual);
        passed++;
    }
    private void expectFailure(Runnable action) {
        try { action.run(); throw new AssertionError("Expected an error"); }
        catch (IllegalArgumentException | ArithmeticException expected) { passed++; }
    }
}
