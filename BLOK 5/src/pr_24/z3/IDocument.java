package pr_24.z3;

import java.io.File;
import java.io.IOException;

/** Common abstraction for text, image, music and other document types. */
public interface IDocument {
    String getContent();
    void setContent(String content);
    boolean isModified();
    File getFile();
    void load(File file) throws IOException;
    void save(File file) throws IOException;
}
