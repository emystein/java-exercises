package ar.com.flow.kata.reversepolishnotation;

import java.math.BigDecimal;

public class Identity implements ArithmeticOperation {
    private final BigDecimal value;

    public Identity(String value) {
        this.value = new BigDecimal(value);
    }

    @Override
    public BigDecimal executeOn(PolymorphicCalculator calculator) {
        return value;
    }
}
