package pr_22.z2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.LinkedHashMap;
import java.util.Map;

/** Swing view. It only displays controls; actions are handled by the controller. */
public final class CalculatorView {
    private final JFrame frame = new JFrame("RPN-калькулятор");
    private final JTextField display = new JTextField();
    private final Map<String, JButton> buttons = new LinkedHashMap<>();

    public CalculatorView() {
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(8, 8));
        display.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 24));
        display.setEditable(false);
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setMargin(new Insets(8, 8, 8, 8));
        frame.add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(5, 4, 5, 5));
        String[] keys = {"7", "8", "9", "/", "4", "5", "6", "*",
                "1", "2", "3", "-", "0", ".", "C", "+", "Back", "Space", "=", "Close"};
        for (String key : keys) {
            JButton button = new JButton(key);
            button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
            buttons.put(key, button);
            panel.add(button);
        }
        frame.add(panel, BorderLayout.CENTER);
        frame.setSize(420, 470);
        frame.setLocationRelativeTo(null);
    }

    public void addButtonListener(ActionListener listener) {
        for (JButton button : buttons.values()) button.addActionListener(listener);
    }
    public String getDisplayText() { return display.getText(); }
    public void setDisplayText(String text) { display.setText(text); }
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(frame, message, "Сообщение", JOptionPane.INFORMATION_MESSAGE);
    }
    public void showError(String message) {
        JOptionPane.showMessageDialog(frame, message, "Ошибка", JOptionPane.ERROR_MESSAGE);
    }
    public void show() { frame.setVisible(true); }
    public void close() { frame.dispose(); }
}
