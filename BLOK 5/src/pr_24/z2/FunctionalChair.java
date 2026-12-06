package pr_24.z2;

public final class FunctionalChair implements Chair {
    public int sum(int a, int b) { return Math.addExact(a, b); }
    public String getName() { return "Многофункциональный стул"; }
    public String toString() { return getName(); }
}
