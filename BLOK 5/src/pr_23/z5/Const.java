package pr_23.z5;

public final class Const implements Expression {
    private final int value;
    public Const(int value) { this.value = value; }
    @Override public int evaluate(int x) { return value; }
}
