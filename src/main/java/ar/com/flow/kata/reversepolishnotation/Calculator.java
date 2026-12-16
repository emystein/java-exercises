package ar.com.flow.kata.reversepolishnotation;

import java.math.BigDecimal;
import java.util.Stack;

public class Calculator {
    private final Stack<BigDecimal> operands = new Stack<>();

    public BigDecimal evaluate(String stringExpression) {
        if (stringExpression.isBlank()) {
            throw new IllegalArgumentException("Wrong expression");
        }
        String[] splitExpression = stringExpression.split("\\s+");
        for (String element : splitExpression) {
            ArithmeticOperation operation = OperationParser.parseOperation(element);
            BigDecimal result = operation.executeOn(this);
            operands.push(result);
        }
        return operands.pop();
    }

    public boolean hasNotEnoughOperands() {
        return operands.size() < 2;
    }

    public BigDecimal popOperand() {
        return operands.pop();
    }
}
