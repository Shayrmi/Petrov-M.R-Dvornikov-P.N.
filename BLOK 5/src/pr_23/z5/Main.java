package pr_23.z5;

public final class Main {
    private Main() { }
    public static void main(String[] args) {
        int x = args.length == 0 ? 5 : Integer.parseInt(args[0]);
        Expression variable = new Variable("x");
        Expression expression = new Add(
                new Subtract(new Multiply(variable, variable), new Multiply(new Const(2), variable)),
                new Const(1));
        try {
            System.out.println("x = " + x);
            System.out.println("x^2 - 2x + 1 = " + expression.evaluate(x));
        } catch (ArithmeticException ex) {
            System.out.println("Ошибка вычисления: " + ex.getMessage());
        }
    }
}
