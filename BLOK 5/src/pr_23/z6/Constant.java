package pr_23.z6;

final class Constant implements TripleExpression {
    private final int value;
    Constant(int value) { this.value = value; }
    @Override public int evaluate(int x, int y, int z) { return value; }
}
