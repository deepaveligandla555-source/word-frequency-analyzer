# Multithreaded Word-Frequency Analyzer

Counts words in all `.txt` files in `books/`, using one thread and then an ExecutorService (one task per file).
Case and punctuation are ignored. All counts are saved to `results.csv`.

## Run
    javac -encoding UTF-8 -d out src/words/*.java
    java -cp out words.Main

Tests: in Eclipse, right-click `WordCounterTest.java` > Run As > JUnit Test (JUnit 5).

## Timing (ms)
| Run | Single thread | Multithreaded |
|---|---|---|
| 1 | | |
| 2 | | |
| 3 | | |

## Why the speed-up is not exactly 5 times
- The books differ in size, so the total time depends on the largest one.
- Merging the results happens on one thread.
- Threads share CPU cores, memory and the disk.
- Creating threads has a cost, and the first run is slower while Java warms up.
