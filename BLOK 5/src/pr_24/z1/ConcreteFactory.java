package pr_24.z1;

public final class ConcreteFactory implements ComplexAbstractFactory {
    @Override public Complex createComplex() { return new Complex(); }
    @Override public Complex createComplex(int real, int imaginary) {
        return new Complex(real, imaginary);
    }
}
