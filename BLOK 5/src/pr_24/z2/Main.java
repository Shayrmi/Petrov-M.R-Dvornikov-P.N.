package pr_24.z2;

public final class Main {
    private Main() { }
    public static void main(String[] args) {
        AbstractChairFactory factory = new ChairFactory();
        VictorianChair victorian = factory.createVictorianChair();
        MagicChair magic = factory.createMagicChair();
        FunctionalChair functional = factory.createFunctionalChair();
        Client client = new Client();
        client.sit(victorian);
        System.out.println("Возраст: " + victorian.getAge());
        client.sit(magic); magic.doMagic();
        client.sit(functional);
        System.out.println("Сумма 12 + 30 = " + functional.sum(12, 30));
    }
}
