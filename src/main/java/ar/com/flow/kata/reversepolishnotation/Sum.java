package ar.com.flow.kata.reversepolishnotation;

import java.math.BigDecimal;

public class Sum implements Operation {
    @Override
    public BigDecimal execute(BigDecimal firstOperand, BigDecimal secondOperand) {
        return firstOperand.add(secondOperand);
    }
}
