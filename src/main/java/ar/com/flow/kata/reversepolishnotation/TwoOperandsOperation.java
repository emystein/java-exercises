package ar.com.flow.kata.reversepolishnotation;

import java.math.BigDecimal;

abstract class TwoOperandsOperation implements ArithmeticOperation {
    public BigDecimal executeOn(PolymorphicCalculator calculator) {
        if (calculator.hasNotEnoughOperands()) {
            throw new MalformedExpression();
        }
        var secondOperand = calculator.popOperand();
        var firstOperand = calculator.popOperand();
        return this.execute(firstOperand, secondOperand);
    }

    public abstract BigDecimal execute(BigDecimal firstOperand, BigDecimal secondOperand);
}
