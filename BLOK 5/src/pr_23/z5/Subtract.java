package pr_23.z5;

public final class Subtract extends BinaryOperation {
    public Subtract(Expression left, Expression right) { super(left, right); }
    @Override protected int apply(int a, int b) { return Math.subtractExact(a, b); }
}
