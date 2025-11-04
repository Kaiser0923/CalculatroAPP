package controller;

import model.CalculatorModel;
import view.CalculatorView;

public class CalculatorController {

    private final CalculatorView view;
    private final CalculatorModel model;

    private String currentInput = "";
    private String operator = "";
    private double operand1 = 0;

    public CalculatorController(CalculatorView view, CalculatorModel model) {
        this.view = view;
        this.model = model;

        // Boutons numériques
        for (int i = 0; i <= 9; i++) {
            int finalI = i;
            view.digitButtons[i].addActionListener(e -> {
                currentInput += finalI;
                view.display.setText(currentInput);
            });
        }

        // Boutons opérateurs
        view.addButton.addActionListener(e -> handleOperator("+"));
        view.subButton.addActionListener(e -> handleOperator("-"));
        view.mulButton.addActionListener(e -> handleOperator("*"));
        view.divButton.addActionListener(e -> handleOperator("/"));

        // Bouton égal
        view.eqButton.addActionListener(e -> handleEquals());

        // Bouton C (tout effacer)
        view.clrButton.addActionListener(e -> {
            currentInput = "";
            operator = "";
            operand1 = 0;
            view.display.setText("");
            view.historyArea.setText("");
        });

        // Bouton CE (efface caractère par caractère)
        view.ceButton.addActionListener(e -> {
            if (!currentInput.isEmpty()) {
                currentInput = currentInput.substring(0, currentInput.length() - 1);
                view.display.setText(currentInput);
            }
        });

    }

    private void handleOperator(String op) {
        if (!currentInput.isEmpty()) {
            operand1 = Double.parseDouble(currentInput);
            operator = op;
            currentInput = "";
            view.display.setText("");
        }
    }

    private void handleEquals() {
        try {
            double operand2 = Double.parseDouble(currentInput);
            double result = model.calculate(operand1, operand2, operator);

            String equation = operand1 + " " + operator + " " + operand2 + " = " + result;
            view.display.setText(String.valueOf(result));
            view.historyArea.append(equation + "\n");

            currentInput = "";
            operator = "";
        } catch (Exception e) {
            view.display.setText("Erreur");
        }
    }
}
