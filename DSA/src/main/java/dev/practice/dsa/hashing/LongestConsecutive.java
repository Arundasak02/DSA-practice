package dev.practice.dsa.hashing;

import java.util.HashSet;

/*
 * D03 — Longest consecutive sequence
 * Return length of longest consecutive integer sequence regardless of input order. Duplicates do not extend it. Empty returns 0. Handle integer boundaries; O(n) expected time.
 * Inputs are non-null; do not mutate them unless explicitly allowed.
 * General DSA foundation; not a claim about any company interview.
 * Run: ./mvnw -Dtest=LongestConsecutiveTest test
 */
public class LongestConsecutive {


  public int length(int[] values) {
    HashSet<Integer> numbers = new HashSet<>();
    for (int value : values) {
      numbers.add(value);
    }

    int maxLength = 0;
    for (int value : values) {
      if (!numbers.contains(value)) {
        continue;
      }
      if (value != Integer.MIN_VALUE && numbers.contains(value - 1)) {
        continue;
      }

      int current = value;
      int currentLength = 1;
      numbers.remove(current);
      while (current != Integer.MAX_VALUE && numbers.contains(current + 1)) {
        current++;
        currentLength++;
        numbers.remove(current);
      }
      maxLength = Math.max(maxLength, currentLength);
    }

    return maxLength;
  }
}
