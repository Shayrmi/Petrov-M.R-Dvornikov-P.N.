package pr_24.z3;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public final class TextDocument implements IDocument {
    private String content = "";
    private File file;
    private boolean modified;

    public String getContent() { return content; }
    public void setContent(String content) {
        this.content = content == null ? "" : content;
        modified = true;
    }
    public boolean isModified() { return modified; }
    public File getFile() { return file; }

    public void load(File file) throws IOException {
        if (file == null) throw new IllegalArgumentException("Файл не задан");
        content = Files.readString(file.toPath(), StandardCharsets.UTF_8);
        this.file = file;
        modified = false;
    }

    public void save(File file) throws IOException {
        if (file == null) throw new IllegalArgumentException("Файл не задан");
        Files.writeString(file.toPath(), content, StandardCharsets.UTF_8);
        this.file = file;
        modified = false;
    }
}
