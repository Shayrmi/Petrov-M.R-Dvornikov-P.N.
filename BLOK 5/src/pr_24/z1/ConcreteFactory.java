package pr_24.z1;

public final class ConcreteFactory implements ComplexAbstractFactory {
    public Complex createComplex() { return new Complex(); }
    public Complex createComplex(int real, int imaginary) {
        return new Complex(real, imaginary);
    }
}
