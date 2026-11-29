package pr_24.z1;

public final class Main {
    private Main() { }
    public static void main(String[] args) {
        ComplexAbstractFactory factory = new ConcreteFactory();
        Complex zero = factory.createComplex();
        Complex first = factory.createComplex(3, 2);
        Complex second = factory.createComplex(1, -4);
        System.out.println("Число по умолчанию: " + zero);
        System.out.println("Первое число: " + first);
        System.out.println("Второе число: " + second);
        System.out.println("Сумма: " + first.add(second));
        System.out.println("Произведение: " + first.multiply(second));
    }
}
