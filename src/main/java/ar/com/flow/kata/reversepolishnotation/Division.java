package ar.com.flow.kata.reversepolishnotation;

import java.math.BigDecimal;
import java.math.MathContext;

public class Division extends TwoOperandsOperation {
    @Override
    public BigDecimal execute(BigDecimal firstOperand, BigDecimal secondOperand) {
        return firstOperand.divide(secondOperand, MathContext.DECIMAL128);
    }
}
