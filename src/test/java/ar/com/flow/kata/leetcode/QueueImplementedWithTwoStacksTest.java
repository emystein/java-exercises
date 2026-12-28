package ar.com.flow.kata.leetcode;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QueueImplementedWithTwoStacksTest {
    private IntQueue queue;

    @BeforeEach
    void setUp() {
        queue = new QueueImplementedWithTwoStacks();
    }

    @Test
    void pushAndPop() {
        queue.push(1);
        queue.push(2);
        Integer first = queue.pop();
        assertEquals(1, first);
        Integer second = queue.pop();
        assertEquals(2, second);
        assertTrue(queue.empty());
    }

    @Test
    void peek() {
        queue.push(1);
        Integer firstPeek = queue.peek();
        assertEquals(1, firstPeek);
        Integer secondPeek = queue.peek();
        assertEquals(1, secondPeek);
        assertFalse(queue.empty());
    }

    @Test
    void empty() {
        assertTrue(queue.empty());
    }
}