package ar.com.flow.kata.reversepolishnotation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ReversePolishCalculatorTest {
    @ParameterizedTest
    @CsvSource({
            "3 4 +, 7",
            "3 4 -, -1",
            "3 4 *, 12",
            "6 2 /, 3",
            "0.1 0.2 +, 0.3",
            "9007199254740993 9007199254740992 -, 1",
            "1 3 /, 0.3333333333333333333333333333333333",
            "1 2 3 * -, -5",
            "0, 0",
            "3  4   +, 7"
    })
    public void correctExpression(String expression, BigDecimal expected) {
        Calculator calculator = new Calculator();
        BigDecimal result = calculator.evaluate(expression);
        assertThat(result).isEqualByComparingTo(expected);
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "0.00"})
    public void divideBy0(String zero) {
        Calculator calculator = new Calculator();
        assertThrows(DivideByZeroException.class, () -> calculator.evaluate("2 " + zero + " /"));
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
