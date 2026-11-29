package pr_24.z3;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.io.File;
import java.io.IOException;

/** Editor framework depends only on IDocument and ICreateDocument abstractions. */
public final class EditorApplication extends JFrame {
    private final ICreateDocument factory;
    private final JTextArea textArea = new JTextArea();
    private IDocument document;
    private boolean updatingView;

    public EditorApplication(ICreateDocument factory) {
        super("Текстовый редактор");
        if (factory == null) throw new IllegalArgumentException("Фабрика не задана");
        this.factory = factory;
        this.document = factory.createNew();
        setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout());
        textArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        add(new JScrollPane(textArea), BorderLayout.CENTER);
        setJMenuBar(createMenuBar());
        textArea.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { changed(); }
            public void removeUpdate(DocumentEvent e) { changed(); }
            public void changedUpdate(DocumentEvent e) { changed(); }
            private void changed() {
                if (!updatingView) document.setContent(textArea.getText());
                updateTitle();
            }
        });
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override public void windowClosing(java.awt.event.WindowEvent e) { exitEditor(); }
        });
        setSize(760, 520);
        setLocationRelativeTo(null);
        updateTitle();
    }

    private JMenuBar createMenuBar() {
        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        file.add(item("New", e -> newDocument()));
        file.add(item("Open", e -> openDocument()));
        file.add(item("Save", e -> saveDocument()));
        file.addSeparator();
        file.add(item("Exit", e -> exitEditor()));
        bar.add(file);
        return bar;
    }

    private JMenuItem item(String title, java.awt.event.ActionListener listener) {
        JMenuItem item = new JMenuItem(title);
        item.addActionListener(listener);
        return item;
    }

    private void newDocument() {
        if (!confirmDiscard()) return;
        document = factory.createNew();
        setTextFromDocument();
    }

    private void openDocument() {
        if (!confirmDiscard()) return;
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
        try {
            IDocument opened = factory.createOpen();
            opened.load(chooser.getSelectedFile());
            document = opened;
            setTextFromDocument();
        } catch (IOException | RuntimeException ex) {
            showError("Не удалось открыть файл: " + ex.getMessage());
        }
    }

    private void saveDocument() {
        File destination = document.getFile();
        if (destination == null) {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
            destination = chooser.getSelectedFile();
        }
        try {
            document.setContent(textArea.getText());
            document.save(destination);
            updateTitle();
        } catch (IOException | RuntimeException ex) {
            showError("Не удалось сохранить файл: " + ex.getMessage());
        }
    }

    private boolean confirmDiscard() {
        if (!document.isModified()) return true;
        int answer = JOptionPane.showConfirmDialog(this, "Сохранить изменения?", "Документ изменён",
                JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE);
        if (answer == JOptionPane.CANCEL_OPTION || answer == JOptionPane.CLOSED_OPTION) return false;
        if (answer == JOptionPane.YES_OPTION) {
            saveDocument();
            return !document.isModified();
        }
        return true;
    }

    private void exitEditor() { if (confirmDiscard()) dispose(); }

    private void setTextFromDocument() {
        updatingView = true;
        textArea.setText(document.getContent());
        updatingView = false;
        updateTitle();
    }

    private void updateTitle() {
        String name = document.getFile() == null ? "Новый документ" : document.getFile().getName();
        setTitle((document.isModified() ? "*" : "") + name + " — Текстовый редактор");
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Ошибка", JOptionPane.ERROR_MESSAGE);
    }
}
