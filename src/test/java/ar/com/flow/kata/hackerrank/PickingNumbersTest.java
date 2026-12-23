package ar.com.flow.kata.hackerrank;

import org.junit.jupiter.api.Test;

import java.util.List;

import static ar.com.flow.kata.hackerrank.PickingNumbers.longestSubarray;
import static org.junit.jupiter.api.Assertions.*;

class PickingNumbersTest {
    @Test
    void test() {
        assertEquals(3, longestSubarray(List.of(4,6,5,3,3,1)));
    }
}