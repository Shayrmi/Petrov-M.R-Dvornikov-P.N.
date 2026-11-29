package pr_22.z1;

/** Calculates expressions written in Reverse Polish Notation. */
public final class RpnCalculator {
    public double evaluate(String expression) {
        if (expression == null || expression.isBlank()) {
            throw new IllegalArgumentException("Введите выражение в обратной польской записи");
        }

        ArrayStack<Double> stack = new ArrayStack<>();
        String[] tokens = expression.trim().split("\\s+");
        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i];
            if (isOperator(token)) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException(
                            "Недостаточно операндов перед операцией '" + token + "' (позиция " + (i + 1) + ")");
                }
                double right = stack.pop();
                double left = stack.pop();
                double result;
                switch (token) {
                    case "+": result = left + right; break;
                    case "-": result = left - right; break;
                    case "*": result = left * right; break;
                    case "/":
                        if (right == 0.0) throw new ArithmeticException("Деление на ноль");
                        result = left / right;
                        break;
                    default: throw new IllegalStateException("Неизвестная операция: " + token);
                }
                if (!Double.isFinite(result)) {
                    throw new ArithmeticException("Результат вышел за допустимый диапазон");
                }
                stack.push(result);
            } else {
                try {
                    double value = Double.parseDouble(token);
                    if (!Double.isFinite(value)) throw new NumberFormatException();
                    stack.push(value);
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("Некорректный токен '" + token + "' (позиция " + (i + 1) + ")");
                }
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Некорректное выражение: после вычисления в стеке осталось "
                    + stack.size() + " элемента(ов), ожидался один");
        }
        return stack.pop();
    }

    private boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }
}
