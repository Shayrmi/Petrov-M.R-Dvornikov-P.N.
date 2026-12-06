package pr_24.z2;

public final class ChairFactory implements AbstractChairFactory {
    public VictorianChair createVictorianChair() { return new VictorianChair(120); }
    public MagicChair createMagicChair() { return new MagicChair(); }
    public FunctionalChair createFunctionalChair() { return new FunctionalChair(); }
}
