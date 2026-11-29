package pr_22.z2;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** Controller in MVC: translates button presses into model/view operations. */
public final class CalculatorController implements ActionListener {
    private final CalculatorModel model;
    private final CalculatorView view;
    private StringBuilder expression = new StringBuilder();
    private boolean resultShown;

    public CalculatorController(CalculatorModel model, CalculatorView view) {
        this.model = model;
        this.view = view;
        view.addButtonListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        String key = event.getActionCommand();
        try {
            if (key.matches("[0-9]")) {
                if (resultShown) clear();
                expression.append(key);
                updateDisplay();
            } else if (key.equals(".")) {
                if (resultShown) clear();
                if (currentNumber().contains(".")) return;
                if (expression.length() == 0 || endsWithOperatorOrSpace()) expression.append('0');
                expression.append('.');
                updateDisplay();
            } else if (isOperator(key)) {
                if (resultShown) {
                    expression = new StringBuilder(view.getDisplayText());
                    resultShown = false;
                }
                finishNumber();
                expression.append(key).append(' ');
                updateDisplay();
            } else if (key.equals("Space")) {
                finishNumber();
                updateDisplay();
            } else if (key.equals("C")) {
                clear();
            } else if (key.equals("Back")) {
                if (expression.length() > 0) expression.deleteCharAt(expression.length() - 1);
                updateDisplay();
            } else if (key.equals("=")) {
                finishNumber();
                String answer = model.calculate(expression.toString().trim());
                view.setDisplayText(answer);
                expression = new StringBuilder(answer);
                resultShown = true;
            } else if (key.equals("Close")) {
                view.close();
            }
        } catch (RuntimeException ex) {
            view.showError(ex.getMessage());
        }
    }

    private boolean isOperator(String key) { return key.equals("+") || key.equals("-") || key.equals("*") || key.equals("/"); }
    private boolean endsWithOperatorOrSpace() {
        if (expression.length() == 0) return true;
        char c = expression.charAt(expression.length() - 1);
        return Character.isWhitespace(c) || "+-*/".indexOf(c) >= 0;
    }
    private String currentNumber() {
        int index = expression.length() - 1;
        while (index >= 0 && !Character.isWhitespace(expression.charAt(index))
                && "+-*/".indexOf(expression.charAt(index)) < 0) index--;
        return expression.substring(index + 1);
    }
    private void finishNumber() {
        while (expression.length() > 0 && expression.charAt(expression.length() - 1) == ' ') expression.setLength(expression.length() - 1);
        if (expression.length() > 0 && !Character.isWhitespace(expression.charAt(expression.length() - 1))) expression.append(' ');
    }
    private void clear() { expression.setLength(0); resultShown = false; updateDisplay(); }
    private void updateDisplay() { view.setDisplayText(expression.toString()); }
}
