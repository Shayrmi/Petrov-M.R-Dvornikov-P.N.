package pr_24.z2;

public final class MagicChair implements Chair {
    public void doMagic() { System.out.println("Вжух! Магический стул исполняет желание."); }
    @Override public String getName() { return "Магический стул"; }
    @Override public String toString() { return getName(); }
}
