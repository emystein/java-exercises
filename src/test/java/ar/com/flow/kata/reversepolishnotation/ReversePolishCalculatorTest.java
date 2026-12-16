package ar.com.flow.kata.reversepolishnotation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ReversePolishCalculatorTest {
    @ParameterizedTest
    @CsvSource({
            "3 4 +, 7",
            "3 4 -, -1",
            "3 4 *, 12",
            "6 2 /, 3",
            "1 2 3 * -, -5",
            "0, 0",
            "3  4   +, 7"
    })
    public void correctExpression(String expression, Double expected) {
        Calculator calculator = new Calculator();
        Double result = calculator.evaluate(expression);
        assertEquals(expected, result);
    }

    @Test
    public void divideBy0() {
        Calculator calculator = new Calculator();
        assertThrows(DivideByZeroException.class, () -> calculator.evaluate("2 0 /"));
    }

    @ParameterizedTest
    @ValueSource(strings =
            {
                    "",
                    "  ",
                    "a b +",
            }
    )
    public void illegalArguments(String expression) {
        Calculator calculator = new Calculator();
        assertThrows(IllegalArgumentException.class, () -> calculator.evaluate(expression));
    }

    @Test
    public void expressionShouldNotHaveMoreOperatorsThanExpected() {
        Calculator calculator = new Calculator();
        assertThrows(MalformedExpression.class, () -> calculator.evaluate("3 4 + +"));
    }
}
