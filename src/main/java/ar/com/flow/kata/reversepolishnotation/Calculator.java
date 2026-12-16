package ar.com.flow.kata.reversepolishnotation;

import java.util.EmptyStackException;
import java.util.Stack;

public class Calculator {
    public Double evaluate(String stringExpression) {
        if (stringExpression.isBlank()) {
            throw new IllegalArgumentException("Wrong expression");
        }
        String[] splitExpression = stringExpression.split(" ");
        Stack<Double> stack = new Stack<>();
        Double firstOperand;
        Double secondOperand;
        for (String element : splitExpression) {
            if (element.isBlank()) {
                continue;
            }
            if (isAnOperator(element)) {
                try {
                    secondOperand = stack.pop();
                    firstOperand = stack.pop();
                } catch (EmptyStackException e) {
                    throw new MalformedExpression();
                }
                Operation operation = parseOperation(element);
                stack.push(operation.execute(firstOperand, secondOperand));
            } else {
                stack.push(Double.valueOf(element));
            }
        }
        return stack.pop();
    }

    private Operation parseOperation(String element) {
        switch (element) {
            case "+" -> {
                return new Sum();
            }
            case "-" -> {
                return new Subtraction();
            }
            case "*" -> {
                return new Multiplication();
            }
            case "/" -> {
                return new Division();
            }
        }
        return new Identity();
    }

    private boolean isAnOperator(String element) {
        return element.equals("+") || element.equals("-") || element.equals("*") || element.equals("/");
    }
}
