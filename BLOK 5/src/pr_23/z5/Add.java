package pr_23.z5;

public final class Add extends BinaryOperation {
    public Add(Expression left, Expression right) { super(left, right); }
    @Override protected int apply(int a, int b) { return Math.addExact(a, b); }
}
