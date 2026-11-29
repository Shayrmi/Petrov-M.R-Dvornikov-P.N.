package pr_24.z2;

public final class Client {
    private Chair chair;
    public void sit(Chair chair) {
        if (chair == null) throw new IllegalArgumentException("Стул не задан");
        this.chair = chair;
        System.out.println("Клиент сел на: " + chair.getName());
    }
    public Chair getChair() { return chair; }
}
