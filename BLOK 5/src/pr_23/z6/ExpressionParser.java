package pr_23.z6;

/** Recursive-descent parser. Parsing is linear in the length of the input. */
public final class ExpressionParser {
    private String input;
    private int position;

    public TripleExpression parse(String expression) {
        if (expression == null || expression.isBlank()) throw new ParseException("Пустое выражение");
        input = expression;
        position = 0;
        TripleExpression result = parseAddSubtract();
        skipWhitespace();
        if (position != input.length()) error("Лишний символ '" + input.charAt(position) + "'");
        return result;
    }

    // Сложение и вычитание имеют наименьший приоритет.
    private TripleExpression parseAddSubtract() {
        TripleExpression result = parseMultiplyDivide();
        while (true) {
            skipWhitespace();
            if (take('+')) result = new BinaryOperation(result, '+', parseMultiplyDivide());
            else if (take('-')) result = new BinaryOperation(result, '-', parseMultiplyDivide());
            else return result;
        }
    }

    // Умножение и деление имеют приоритет выше сложения и вычитания.
    private TripleExpression parseMultiplyDivide() {
        TripleExpression result = parseUnary();
        while (true) {
            skipWhitespace();
            if (take('*')) result = new BinaryOperation(result, '*', parseUnary());
            else if (take('/')) result = new BinaryOperation(result, '/', parseUnary());
            else return result;
        }
    }

    private TripleExpression parseUnary() {
        skipWhitespace();
        if (take('-')) {
            skipWhitespace();
            // Поддерживаем минимальное значение int: -2147483648.
            if (position < input.length() && Character.isDigit(input.charAt(position))) {
                return parseNumber(true);
            }
            return new Negate(parseUnary());
        }
        return parsePrimary();
    }

    private TripleExpression parsePrimary() {
        skipWhitespace();
        if (take('(')) {
            TripleExpression nested = parseAddSubtract();
            skipWhitespace();
            if (!take(')')) error("Ожидалась закрывающая скобка )");
            return nested;
        }
        if (position >= input.length()) error("Ожидалось число, переменная или скобка");
        char current = input.charAt(position);
        if (Character.isDigit(current)) return parseNumber(false);
        if (current == 'x' || current == 'y' || current == 'z') {
            position++;
            return new Variable(current);
        }
        error("Недопустимый символ '" + current + "'");
        return null;
    }

    private TripleExpression parseNumber(boolean negativeAllowed) {
        int start = position;
        while (position < input.length() && Character.isDigit(input.charAt(position))) position++;
        String digits = input.substring(start, position);
        try {
            long value = Long.parseLong(digits);
            if (negativeAllowed && value == 2147483648L) return new Constant(Integer.MIN_VALUE);
            if (value > Integer.MAX_VALUE) error("Целая константа выходит за диапазон int");
            int parsed = (int) value;
            return new Constant(negativeAllowed ? -parsed : parsed);
        } catch (NumberFormatException ex) {
            error("Слишком большая целая константа");
            return null;
        }
    }

    private boolean take(char expected) {
        if (position < input.length() && input.charAt(position) == expected) { position++; return true; }
        return false;
    }
    private void skipWhitespace() {
        while (position < input.length() && Character.isWhitespace(input.charAt(position))) position++;
    }
    private void error(String message) { throw new ParseException(message + " в позиции " + position); }
}
