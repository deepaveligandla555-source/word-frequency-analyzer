package words;

import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.*;
import java.util.*;
import org.junit.jupiter.api.Test;

class WordCounterTest {
    @Test
    void ignoresCaseAndPunctuation() {
        assertEquals(Map.of("the", 3, "cat", 2, "dont", 1),
                WordCounter.countText("The cat, the CAT! Don't... the"));
    }

    @Test
    void bothVersionsGiveSameCounts() throws Exception {
        Path a = Files.createTempFile("a", ".txt");
        Path b = Files.createTempFile("b", ".txt");
        Files.writeString(a, "red blue red");
        Files.writeString(b, "Blue green");
        List<Path> files = List.of(a, b);
        Map<String, Integer> expected = Map.of("red", 2, "blue", 2, "green", 1);
        assertEquals(expected, WordCounter.single(files));
        assertEquals(expected, WordCounter.multi(files));
    }
}
