package com.github.peek4bUh.day02;

import com.github.peek4bUh.aoc2025.BasePuzzle;
import com.github.peek4bUh.utils.ReadFile;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * --- Part Two ---
 *
 * The clerk quickly discovers that there are still invalid IDs in the ranges in
 * your list. Maybe the young Elf was doing other silly patterns as well?
 *
 * Now, an ID is invalid if it is made only of some sequence of digits repeated
 * at least twice. So, 12341234 (1234 two times), 123123123 (123 three times),
 * 1212121212 (12 five times), and 1111111 (1 seven times) are all invalid IDs.
 *
 * From the same example as before:
 *
 * 11-22 still has two invalid IDs, 11 and 22. 95-115 now has two invalid IDs,
 * 99 and 111. 998-1012 now has two invalid IDs, 999 and 1010.
 * 1188511880-1188511890 still has one invalid ID, 1188511885. 222220-222224
 * still has one invalid ID, 222222. 1698522-1698528 still contains no invalid
 * IDs. 446443-446449 still has one invalid ID, 446446. 38593856-38593862 still
 * has one invalid ID, 38593859. 565653-565659 now has one invalid ID, 565656.
 * 824824821-824824827 now has one invalid ID, 824824824. 2121212118-2121212124
 * now has one invalid ID, 2121212121.
 *
 * Adding up all the invalid IDs in this example produces 4174379265.
 *
 * What do you get if you add up all of the invalid IDs using these new rules?
 *
 * @author peek4bUh
 */
public class Puzzle2 implements BasePuzzle {

    @Override
    public void play() {
        String data = ReadFile.getResourceFileAsString("input-day02.txt");
        List<String> ranges = Arrays.asList(data.split(","));
        long solution = 0;

        for (int i = 0; i < ranges.size(); i++) {
            solution += getInvalidID(ranges.get(i));
        }

        System.out.println("Solution 2b: " + solution);
    }

    private long getInvalidID(String range) {
        long firstId = Long.parseLong(range.split("-")[0]);
        long lastId = Long.parseLong(range.split("-")[1]);
        Pattern p = Pattern.compile("^(\\d+)\\1+$");
        long total = 0;

        for (long i = firstId; i <= lastId; i++) {
            Matcher m = p.matcher(String.valueOf(i));

            if (m.find()) {
                total += i;
            }

        }

        return total;
    }
}
