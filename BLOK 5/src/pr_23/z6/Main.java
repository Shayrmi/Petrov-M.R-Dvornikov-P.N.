package pr_23.z6;

public final class Main {
    private Main() { }
    public static void main(String[] args) {
        String expression = args.length == 0
                ? "1000000*x*x*x*x*x/(x-1)"
                : String.join(" ", args);
        try {
            TripleExpression parsed = new ExpressionParser().parse(expression);
            System.out.println("Выражение: " + expression);
            System.out.printf("%-8s%s%n", "x", "f");
            for (int x = 0; x <= 10; x++) {
                try {
                    System.out.printf("%-8d%d%n", x, parsed.evaluate(x, 0, 0));
                } catch (EvaluationException ex) {
                    System.out.printf("%-8d%s%n", x, ex.getMessage());
                }
            }
        } catch (ParseException ex) {
            System.out.println("Ошибка разбора выражения: " + ex.getMessage());
        }
    }
}
