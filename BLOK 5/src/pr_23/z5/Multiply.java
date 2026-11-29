package pr_23.z5;

public final class Multiply extends BinaryOperation {
    public Multiply(Expression left, Expression right) { super(left, right); }
    @Override protected int apply(int a, int b) { return Math.multiplyExact(a, b); }
}
