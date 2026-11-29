package pr_23.z6;

final class BinaryOperation implements TripleExpression {
    private final TripleExpression left;
    private final TripleExpression right;
    private final char operation;
    BinaryOperation(TripleExpression left, char operation, TripleExpression right) {
        this.left = left; this.operation = operation; this.right = right;
    }
    @Override public int evaluate(int x, int y, int z) throws EvaluationException {
        int a = left.evaluate(x, y, z);
        int b = right.evaluate(x, y, z);
        try {
            switch (operation) {
                case '+': return Math.addExact(a, b);
                case '-': return Math.subtractExact(a, b);
                case '*': return Math.multiplyExact(a, b);
                case '/':
                    if (b == 0) throw new EvaluationException("division by zero");
                    if (a == Integer.MIN_VALUE && b == -1) throw new EvaluationException("overflow");
                    return a / b;
                default: throw new IllegalStateException("Неизвестная операция: " + operation);
            }
        } catch (ArithmeticException ex) {
            throw new EvaluationException("overflow", ex);
        }
    }
}
