package pr_24.z3;

import javax.swing.SwingUtilities;

public final class Main {
    private Main() { }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EditorApplication(new CreateTextDocument()).setVisible(true));
    }
}
