package ar.com.flow.kata.reversepolishnotation;

import java.math.BigDecimal;

public interface Operation {
    BigDecimal execute(BigDecimal firstOperand, BigDecimal secondOperand);
}
