package ar.com.flow.kata.reversepolishnotation;

import java.math.BigDecimal;

public class Multiplication extends TwoOperandsOperation {
    @Override
    public BigDecimal execute(BigDecimal firstOperand, BigDecimal secondOperand) {
        return firstOperand.multiply(secondOperand);
    }
}
