package words;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        List<Path> files;
        try (Stream<Path> s = Files.list(Paths.get("books"))) {
            files = s.filter(p -> p.toString().endsWith(".txt")).collect(Collectors.toList());
        }
        if (files.isEmpty()) {
            System.out.println("Put .txt files in the books folder");
            return;
        }
        Map<String, Integer> one = null, many = null;
        for (int run = 1; run <= 3; run++) {
            long start = System.nanoTime();
            one = WordCounter.single(files);
            long middle = System.nanoTime();
            many = WordCounter.multi(files);
            long end = System.nanoTime();
            System.out.printf("Run %d: single %.1f ms, multi %.1f ms%n",
                    run, (middle - start) / 1e6, (end - middle) / 1e6);
        }
        System.out.println("Same counts: " + one.equals(many));

        List<Map.Entry<String, Integer>> result = WordCounter.sorted(many);
        System.out.println("\nTop 20 words:");
        result.stream().limit(20).forEach(e -> System.out.println(e.getKey() + " : " + e.getValue()));

        List<String> lines = new ArrayList<>();
        lines.add("word,count");
        result.forEach(e -> lines.add(e.getKey() + "," + e.getValue()));
        Files.write(Paths.get("results.csv"), lines);
    }
}
