package ar.com.flow.kata.reversepolishnotation;

import org.junit.jupiter.api.BeforeAll;

public class PolymorphicCalculatorTest extends CalculatorTest {
    @BeforeAll
    static void setUp() {
        calculator = new PolymorphicCalculator();
    }
}
