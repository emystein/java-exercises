package ar.com.flow.kata.hackerrank.concurrency;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.function.Function;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class GlobalWordCounter {
    private static final Pattern WORD_PATTERN = Pattern.compile("[\\p{L}\\p{N}]+");

    public static Map<String, Long> countWords(Map<Integer, String> lines) throws ExecutionException, InterruptedException {
        var result = new HashMap<String, Long>();

        int threads = Runtime.getRuntime().availableProcessors();

        try (ExecutorService executor = Executors.newFixedThreadPool(threads)) {
            var futures = new ArrayList<Future<Map<String, Long>>>();

            for (var words : lines.values()) {
                futures.add(executor.submit(() -> countUniqueWords(words)));
            }

            for (var wordCountFuture : futures) {
                var wordsResult = wordCountFuture.get();
                for (var entry : wordsResult.entrySet()) {
                    result.merge(entry.getKey(), entry.getValue(), Long::sum);
                }
            }
        }
        return result;
    }

    private static Map<String, Long> countUniqueWords(String words) {
        return WORD_PATTERN.matcher(words).results()
                .map(MatchResult::group)
                .map(word -> word.toLowerCase(Locale.ROOT))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));
    }
}
