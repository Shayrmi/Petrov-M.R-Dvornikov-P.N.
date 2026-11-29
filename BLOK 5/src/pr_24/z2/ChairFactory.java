package pr_24.z2;

public final class ChairFactory implements AbstractChairFactory {
    @Override public VictorianChair createVictorianChair() { return new VictorianChair(120); }
    @Override public MagicChair createMagicChair() { return new MagicChair(); }
    @Override public FunctionalChair createFunctionalChair() { return new FunctionalChair(); }
}
