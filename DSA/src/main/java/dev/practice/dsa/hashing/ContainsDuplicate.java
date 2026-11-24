package dev.practice.dsa.hashing;

import java.util.Arrays;
import java.util.HashSet;

/*
 * D01 — Detect duplicates
 * Return whether any integer occurs twice. Empty input returns false. Target O(n) expected time.
 * Inputs are non-null; do not mutate them unless explicitly allowed.
 * General DSA foundation; not a claim about any company interview.
 * Run: ./mvnw -Dtest=ContainsDuplicateTest test
 */
public class ContainsDuplicate {


  public boolean contains(int[] values)
    {
      HashSet<Integer> set = new HashSet<>();
      return Arrays.stream(values).boxed().anyMatch(i -> !set.add(i));
    }
  }
