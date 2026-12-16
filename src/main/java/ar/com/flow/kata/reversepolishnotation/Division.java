package ar.com.flow.kata.reversepolishnotation;

import java.math.BigDecimal;
import java.math.MathContext;

public class Division implements Operation {
    @Override
    public BigDecimal execute(BigDecimal firstOperand, BigDecimal secondOperand) {
        if (secondOperand.signum() == 0) {
            throw new DivideByZeroException();
        }
        return firstOperand.divide(secondOperand, MathContext.DECIMAL128);
    }
}
