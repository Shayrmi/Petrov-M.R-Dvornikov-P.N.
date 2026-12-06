package pr_24.z2;

public final class MagicChair implements Chair {
    public void doMagic() { System.out.println("Вжух! Магический стул исполняет желание."); }
    public String getName() { return "Магический стул"; }
    public String toString() { return getName(); }
}
