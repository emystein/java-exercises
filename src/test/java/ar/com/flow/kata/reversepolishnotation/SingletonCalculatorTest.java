package ar.com.flow.kata.reversepolishnotation;

import org.junit.jupiter.api.BeforeAll;

public class SingletonCalculatorTest extends CalculatorTest {
    @BeforeAll
    static void setUp() {
        calculator = new SingletonCalculator();
    }
}
