package pr_24.z3;

/** Concrete factory for the text-editor demonstration. */
public final class CreateTextDocument implements ICreateDocument {
    @Override public IDocument createNew() { return new TextDocument(); }
    @Override public IDocument createOpen() { return new TextDocument(); }
}
