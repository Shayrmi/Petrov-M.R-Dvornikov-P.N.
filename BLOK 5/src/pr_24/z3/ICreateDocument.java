package pr_24.z3;

/** Factory interface used by the editor framework. */
public interface ICreateDocument {
    IDocument createNew();
    IDocument createOpen();
}
