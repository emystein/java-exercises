package ar.com.flow.kata.reversepolishnotation;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Stack;

public class SingletonCalculator implements Calculator {
    @Override
    public BigDecimal evaluate(String expression) {
        if (expression.isBlank()) {
            throw new MalformedExpression();
        }

        Stack<BigDecimal> stack = new Stack<>();

        for (String token : expression.split("\\s+")) {
            switch (token) {
                case "+", "-", "*", "/" -> {
                    if (stack.size() < 2) {
                        throw new MalformedExpression();
                    }

                    BigDecimal right = stack.pop();
                    BigDecimal left = stack.pop();

                    BigDecimal result = switch (token) {
                        case "+" -> left.add(right);
                        case "-" -> left.subtract(right);
                        case "*" -> left.multiply(right);
                        case "/" -> left.divide(right, MathContext.DECIMAL128);
                        default -> throw new IllegalStateException();
                    };

                    stack.push(result);
                }
                default -> stack.push(new BigDecimal(token));
            }
        }

        if (stack.size() != 1) {
            throw new MalformedExpression();
        }

        return stack.pop();
    }
}
