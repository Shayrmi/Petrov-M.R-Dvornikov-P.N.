package pr_24.z2;

public final class VictorianChair implements Chair {
    private final int age;
    public VictorianChair(int age) {
        if (age < 0) throw new IllegalArgumentException("Возраст стула не может быть отрицательным");
        this.age = age;
    }
    public int getAge() { return age; }
    public String getName() { return "Викторианский стул"; }
    public String toString() { return getName() + " (возраст: " + age + " лет)"; }
}
