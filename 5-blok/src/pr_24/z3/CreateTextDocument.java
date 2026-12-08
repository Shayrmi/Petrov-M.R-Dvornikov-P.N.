package pr_24.z3;


public final class CreateTextDocument implements ICreateDocument {
    public IDocument createNew() { return new TextDocument(); }
    public IDocument createOpen() { return new TextDocument(); }
}
