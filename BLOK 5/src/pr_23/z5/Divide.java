package pr_23.z5;

public final class Divide extends BinaryOperation {
    public Divide(Expression left, Expression right) { super(left, right); }
    @Override protected int apply(int a, int b) {
        if (b == 0) throw new ArithmeticException("Деление на ноль");
        if (a == Integer.MIN_VALUE && b == -1) throw new ArithmeticException("Переполнение целого числа");
        return a / b;
    }
}
