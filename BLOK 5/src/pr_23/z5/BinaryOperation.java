package pr_23.z5;

public abstract class BinaryOperation implements Expression {
    protected final Expression left;
    protected final Expression right;
    protected BinaryOperation(Expression left, Expression right) {
        if (left == null || right == null) throw new IllegalArgumentException("Операнды не должны быть null");
        this.left = left;
        this.right = right;
    }
    @Override public final int evaluate(int x) { return apply(left.evaluate(x), right.evaluate(x)); }
    protected abstract int apply(int a, int b);
}
