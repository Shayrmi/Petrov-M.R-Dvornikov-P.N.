package pr_23.z6;

final class Negate implements TripleExpression {
    private final TripleExpression operand;
    Negate(TripleExpression operand) { this.operand = operand; }
    @Override public int evaluate(int x, int y, int z) throws EvaluationException {
        try { return Math.negateExact(operand.evaluate(x, y, z)); }
        catch (ArithmeticException ex) { throw new EvaluationException("overflow", ex); }
    }
}
