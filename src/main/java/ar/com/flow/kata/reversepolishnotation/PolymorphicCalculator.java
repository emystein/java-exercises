package ar.com.flow.kata.reversepolishnotation;

import java.math.BigDecimal;
import java.util.Stack;

public class PolymorphicCalculator implements Calculator {
    private final Stack<BigDecimal> operands = new Stack<>();
    private final OperationParser operationParser = new OperationParser();

    @Override
    public BigDecimal evaluate(String expression) {
        if (expression.isBlank()) {
            throw new MalformedExpression();
        }
        operands.clear();
        String[] expressionElements = expression.split("\\s+");
        for (String element : expressionElements) {
            ArithmeticOperation operation = operationParser.parseOperation(element);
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
