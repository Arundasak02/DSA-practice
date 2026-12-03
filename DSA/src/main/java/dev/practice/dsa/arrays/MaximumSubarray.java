package dev.practice.dsa.arrays;

/*
 * P04 — Maximum contiguous subarray sum | 25 minutes
 * Evidence: Reported · Berlin SE2/SSE1.
 *
 * Return the largest sum of a non-empty contiguous subarray. Array length 1..100,000; arbitrary int
 * elements. Return long to avoid overflow.
 *
 * Inputs/elements are non-null unless stated. Do not mutate inputs unless allowed. Edge rules and
 * tests are practice specifications.
 *
 * Example: [4,-1,2,1] → 6
 * Target: O(n) time and O(1) extra space.
 * Discuss after solving: Return the indices too, with a deterministic tie rule.
 *
     Run: ./mvnw -Dtest=MaximumSubarrayTest test
 * Source S1: https://leetcode.com/discuss/post/1413476/delivery-hero-se2sse1-berlin-august-2021-awaiting-result/
 */
public class MaximumSubarray {

  public long maxSum(int[] values) {
    if(values==null||values.length==0)
    {
      return -1L;
    }
    long sum =0;
    long maxSum = Integer.MIN_VALUE;
    for (int value : values) {
      sum = sum + value;
      maxSum = Math.max(sum, maxSum);

      if (sum < 0) {
        sum = 0;
      }

    }
    return maxSum;
  }
}
