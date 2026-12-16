package ar.com.flow.kata.reversepolishnotation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public abstract class CalculatorTest {
    protected static Calculator calculator;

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
            "   3   4   +, 7",
    })
    public void correctExpression(String expression, BigDecimal expected) {
        BigDecimal result = calculator.evaluate(expression);
        assertThat(result).isEqualByComparingTo(expected);
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "0.00"})
    public void divideBy0(String zero) {
        assertThrows(ArithmeticException.class, () -> calculator.evaluate("2 " + zero + " /"));
    }

    @ParameterizedTest
    @ValueSource(strings =
            {
                    "",
                    "  ",
                    "3 4 + +",
            }
    )
    public void malformedExpression(String expression) {
        assertThrows(MalformedExpression.class, () -> calculator.evaluate(expression));
    }

    @ParameterizedTest
    @ValueSource(strings =
            {
                    "2 NaN +",
                    "NaN 2 +",
            }
    )
    public void numberFormatException(String expression) {
        assertThrows(NumberFormatException.class, () -> calculator.evaluate(expression));
    }
}
