package pr_24.z1;

/** Complex number a + bi. */
public final class Complex {
    private final double real;
    private final double imaginary;

    public Complex() { this(0, 0); }
    public Complex(double real, double imaginary) {
        if (!Double.isFinite(real) || !Double.isFinite(imaginary))
            throw new IllegalArgumentException("Части комплексного числа должны быть конечными");
        this.real = real;
        this.imaginary = imaginary;
    }
    public double getReal() { return real; }
    public double getImaginary() { return imaginary; }
    public Complex add(Complex other) { return new Complex(real + other.real, imaginary + other.imaginary); }
    public Complex subtract(Complex other) { return new Complex(real - other.real, imaginary - other.imaginary); }
    public Complex multiply(Complex other) {
        return new Complex(real * other.real - imaginary * other.imaginary,
                real * other.imaginary + imaginary * other.real);
    }
    public Complex divide(Complex other) {
        double denominator = other.real * other.real + other.imaginary * other.imaginary;
        if (denominator == 0.0) throw new ArithmeticException("Деление комплексного числа на ноль");
        return new Complex((real * other.real + imaginary * other.imaginary) / denominator,
                (imaginary * other.real - real * other.imaginary) / denominator);
    }
    @Override public String toString() {
        return real + (imaginary < 0 ? " - " + (-imaginary) : " + " + imaginary) + "i";
    }
}
