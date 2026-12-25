package ar.com.flow.kata.leetcode;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class DecryptStringFromAlphabetToIntegerMappingTest {

    @ParameterizedTest
    @CsvSource({
            "1, a",
            "26#, z",
            "10#11#12, jkab",
            "1326#, acz",
            "111#1, aka",
            "12345678910#11#12#13#14#15#16#17#18#19#20#21#22#23#24#25#26#, abcdefghijklmnopqrstuvwxyz"
    })
    void decodesLettersInOrder(String encoded, String expected) {
        var decoder = new DecryptStringFromAlphabetToIntegerMapping();

        assertThat(decoder.freqAlphabets(encoded)).isEqualTo(expected);
    }
}
