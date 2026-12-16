package ar.com.flow.kata.reversepolishnotation;

import java.math.BigDecimal;
import java.util.EmptyStackException;
import java.util.Stack;

public class Calculator {
    public BigDecimal evaluate(String stringExpression) {
        if (stringExpression.isBlank()) {
            throw new IllegalArgumentException("Wrong expression");
        }
        String[] splitExpression = stringExpression.split(" ");
        Stack<BigDecimal> stack = new Stack<>();
        BigDecimal firstOperand;
        BigDecimal secondOperand;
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
                stack.push(new BigDecimal(element));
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
