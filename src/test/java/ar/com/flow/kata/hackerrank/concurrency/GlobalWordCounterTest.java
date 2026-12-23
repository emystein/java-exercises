package ar.com.flow.kata.hackerrank.concurrency;

import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.concurrent.ExecutionException;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class GlobalWordCounterTest {
    @Test
    public void countWords() throws ExecutionException, InterruptedException {
        Map<Integer, String> lines = Map.of(
                1, "Hello World hello",
                2, "Java java JAVA programming",
                3, "One two three two",
                4, "Hello, hello!"
        );

        var result = GlobalWordCounter.countWords(lines);
        assertThat(result.get("hello")).isEqualTo(4);
        assertThat(result.get("java")).isEqualTo(3);
    }
}