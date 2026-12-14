package ar.com.flow.kata.hackerrank;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ValleyCountTest {
    @Test
    public void valleyCount() {
        assertEquals(1, ValleyCount.countingValleys(8, "UDDDUDUU"));
    }
}