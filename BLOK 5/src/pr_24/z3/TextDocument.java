package pr_24.z3;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public final class TextDocument implements IDocument {
    private String content = "";
    private File file;
    private boolean modified;

    @Override public String getContent() { return content; }
    @Override public void setContent(String content) {
        this.content = content == null ? "" : content;
        modified = true;
    }
    @Override public boolean isModified() { return modified; }
    @Override public File getFile() { return file; }

    @Override public void load(File file) throws IOException {
        if (file == null) throw new IllegalArgumentException("Файл не задан");
        content = Files.readString(file.toPath(), StandardCharsets.UTF_8);
        this.file = file;
        modified = false;
    }

    @Override public void save(File file) throws IOException {
        if (file == null) throw new IllegalArgumentException("Файл не задан");
        Files.writeString(file.toPath(), content, StandardCharsets.UTF_8);
        this.file = file;
        modified = false;
    }
}
