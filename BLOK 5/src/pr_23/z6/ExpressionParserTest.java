package pr_23.z6;

public final class ExpressionParserTest {
    private int passed;
    public static void main(String[] args) throws Exception { new ExpressionParserTest().run(); }
    private void run() throws Exception {
        ExpressionParser parser = new ExpressionParser();
        equal(10, parser.parse("x * (y - 2) * z + 1").evaluate(3, 5, 1));
        equal(14, parser.parse("2 + 3 * 4").evaluate(0, 0, 0));
        equal(-8, parser.parse("-(2 + 2) * 2").evaluate(0, 0, 0));
        equal(Integer.MIN_VALUE, parser.parse("-2147483648").evaluate(0, 0, 0));
        failure(() -> parser.parse("1 2"));
        failure(() -> parser.parse("(1 + 2"));
        evaluationFailure(() -> parser.parse("1 / (x - 1)").evaluate(1, 0, 0), "division by zero");
        evaluationFailure(() -> parser.parse("50000 * 50000").evaluate(0, 0, 0), "overflow");
        System.out.println("Expression parser tests passed: " + passed);
    }
    private void equal(int expected, int actual) {
        if (expected != actual) throw new AssertionError("Expected " + expected + ", got " + actual);
        passed++;
    }
    private void failure(Runnable action) {
        try { action.run(); throw new AssertionError("Expected parse error"); }
        catch (ParseException expected) { passed++; }
    }
    private void evaluationFailure(Throwing action, String message) throws Exception {
        try { action.run(); throw new AssertionError("Expected evaluation error"); }
        catch (EvaluationException expected) {
            if (!expected.getMessage().equals(message)) throw new AssertionError(expected.getMessage());
            passed++;
        }
    }
    @FunctionalInterface private interface Throwing { void run() throws Exception; }
}
