package pr_24.z1;

/** Factory contract shown in the UML diagram. */
public interface ComplexAbstractFactory {
    Complex createComplex();
    Complex createComplex(int real, int imaginary);
}
