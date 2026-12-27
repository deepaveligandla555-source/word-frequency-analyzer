package words;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;

public class WordCounter {
    static Map<String, Integer> countText(String text) {
        Map<String, Integer> counts = new HashMap<>();
        String clean = text.toLowerCase(Locale.ROOT).replaceAll("['’]", "");
        for (String word : clean.split("[^\\p{L}\\p{Nd}]+")) {
            if (!word.isEmpty()) counts.merge(word, 1, Integer::sum);
        }
        return counts;
    }

    static Map<String, Integer> countFile(Path file) throws IOException {
        return countText(new String(Files.readAllBytes(file), StandardCharsets.UTF_8));
    }

    static Map<String, Integer> single(List<Path> files) throws IOException {
        Map<String, Integer> total = new HashMap<>();
        for (Path f : files) countFile(f).forEach((w, c) -> total.merge(w, c, Integer::sum));
        return total;
    }

    static Map<String, Integer> multi(List<Path> files) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(Math.max(1, files.size()));
        try {
            List<Future<Map<String, Integer>>> futures = new ArrayList<>();
            for (Path f : files) futures.add(pool.submit(() -> countFile(f)));
            Map<String, Integer> total = new HashMap<>();
            for (Future<Map<String, Integer>> future : futures) {
                future.get().forEach((w, c) -> total.merge(w, c, Integer::sum));
            }
            return total;
        } finally {
            pool.shutdown();
        }
    }

    static List<Map.Entry<String, Integer>> sorted(Map<String, Integer> counts) {
        List<Map.Entry<String, Integer>> list = new ArrayList<>(counts.entrySet());
        list.sort(Map.Entry.<String, Integer>comparingByValue().reversed()
                .thenComparing(Map.Entry.comparingByKey()));
        return list;
    }
}
