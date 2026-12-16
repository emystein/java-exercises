package ar.com.flow.kata.reversepolishnotation;

public class OperationParser {
    public static ArithmeticOperation parseOperation(String symbol) {
        return switch (symbol) {
            case "+" -> new Sum();
            case "-" -> new Subtraction();
            case "*" -> new Multiplication();
            case "/" -> new Division();
            default -> new Identity(symbol);
        };
    }
}