package ar.com.flow.kata.hackerrank.concurrency;

import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.regex.Pattern;

public class LineWordCounter {
    private static final Pattern WORD_SEPARATOR = Pattern.compile("[^\\p{L}\\p{N}]+");

    public static Map<Integer, Long> countWords(Map<Integer, String> lines)
            throws InterruptedException, ExecutionException {
        int poolSize = Runtime.getRuntime().availableProcessors();

        Map<Integer, Future<Long>> futureResults = new TreeMap<>();
        Map<Integer, Long> results = new TreeMap<>();

        try (ExecutorService executor = Executors.newFixedThreadPool(poolSize)) {
            for (var entry : lines.entrySet()) {
                Future<Long> future = executor.submit(() -> countUniqueWords(entry.getValue()));
                futureResults.put(entry.getKey(), future);
            }

            for (var entry : futureResults.entrySet()) {
                results.put(entry.getKey(), entry.getValue().get());
            }
        }

        return results;
    }

    private static long countUniqueWords(String line) {
        return WORD_SEPARATOR
                .splitAsStream(line.toLowerCase(Locale.ROOT))
                .filter(word -> !word.isEmpty())
                .distinct()
                .count();
    }
}