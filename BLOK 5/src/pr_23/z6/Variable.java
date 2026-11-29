package pr_23.z6;

final class Variable implements TripleExpression {
    private final char name;
    Variable(char name) { this.name = name; }
    @Override public int evaluate(int x, int y, int z) {
        switch (name) {
            case 'x': return x;
            case 'y': return y;
            case 'z': return z;
            default: throw new IllegalStateException("Неизвестная переменная: " + name);
        }
    }
}
