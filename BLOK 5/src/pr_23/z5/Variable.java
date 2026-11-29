package pr_23.z5;

public final class Variable implements Expression {
    private final String name;
    public Variable(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Имя переменной не задано");
        this.name = name;
    }
    public String getName() { return name; }
    @Override public int evaluate(int x) { return x; }
}
