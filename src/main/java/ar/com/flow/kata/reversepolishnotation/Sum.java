package ar.com.flow.kata.reversepolishnotation;

import java.math.BigDecimal;

public class Sum extends TwoOperandsOperation {
    @Override
    public BigDecimal execute(BigDecimal firstOperand, BigDecimal secondOperand) {
        return firstOperand.add(secondOperand);
    }
}
