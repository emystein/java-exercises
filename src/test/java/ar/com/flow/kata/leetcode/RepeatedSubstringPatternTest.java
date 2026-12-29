package ar.com.flow.kata.leetcode;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RepeatedSubstringPatternTest {
    @ParameterizedTest
    @CsvSource({
            "a, true",
            "abab, true",
            "abcabcabcabc, true",
            "aba, false",
            "hello world, false",
    })
    void repeatedSubstringPattern(String s, boolean expected) {
        var pattern = new RepeatedSubstringPattern();
        assertEquals(expected, pattern.repeatedSubstringPattern(s));
    }
}