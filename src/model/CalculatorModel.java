package model;

public class CalculatorModel {
    public double calculate(double a, double b, String operator) throws ArithmeticException {
        return switch (operator) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> {
                if (b == 0) throw new ArithmeticException("Division par zéro");
                yield a / b;
            }
            default -> throw new IllegalArgumentException("Opérateur inconnu : " + operator);
        };
    }
}
