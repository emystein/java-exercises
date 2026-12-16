package ar.com.flow.kata.reversepolishnotation;

import java.math.BigDecimal;

public class Subtraction extends TwoOperandsOperation {
    @Override
    public BigDecimal execute(BigDecimal firstOperand, BigDecimal secondOperand) {
        return firstOperand.subtract(secondOperand);
    }
}
