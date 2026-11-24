# Core study plan — 42 questions

This is a focused foundation, not a promise of specific interview questions. Budget roughly six
weeks at 60–90 minutes on six days each week; extend the schedule if the topics are new. Treat the
numbered question order as fixed and the dates as adjustable. LeetCode links point to the closest
canonical problem; the local exercise's contract may add constraints or differ in details.

## Daily routine

- Spend 5–10 minutes restating the contract, writing examples and identifying edge cases.
- Attempt one new problem for 25–35 minutes; allow up to 45 for LRU, minimum window, graph
  scheduling or backtracking. Explain a brute-force approach first.
- If stuck, use a small hint, then close it and implement from memory. Record that attempt as
  assisted.
- Run the supplied tests, add one edge case of your own, and explain time/space complexity aloud.
- Use the remaining time for retries from two and seven days ago. On days with two easy problems,
  shorten the second attempt; never skip review just to meet the calendar.

Before starting, be comfortable with Java arrays, String/codePoints, HashMap, HashSet, ArrayDeque,
PriorityQueue, Comparator, List and `long` for intermediate arithmetic. Use `Integer.compare`
instead of subtracting in comparators. Learn loops first; Streams are optional practice, not a
requirement for DSA.

## Week 1 — Arrays, hashing and strings

HashMap/HashSet, array traversal, prefix/suffix products, long arithmetic. State what your map
stores before coding.

| No. | Question | LeetCode |
|-----|----------|----------|
| 1 | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) ([local exercise](src/main/java/dev/practice/dsa/hashing/ContainsDuplicate.java)) | [#217](https://leetcode.com/problems/contains-duplicate/) |
| 2 | [Two Sum](https://leetcode.com/problems/two-sum/) ([local exercise](src/main/java/dev/practice/dsa/hashing/TwoSum.java)) | [#1](https://leetcode.com/problems/two-sum/) |
| 3 | [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) ([local exercise](src/main/java/dev/practice/dsa/arrays/StockProfit.java)) | [#121](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) |
| 4 | [Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) ([local exercise](src/main/java/dev/practice/dsa/arrays/MaximumSubarray.java)) | [#53](https://leetcode.com/problems/maximum-subarray/) |
| 5 | [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) ([local exercise](src/main/java/dev/practice/dsa/arrays/ProductExceptSelf.java)) | [#238](https://leetcode.com/problems/product-of-array-except-self/) |
| 6 | [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) ([local exercise](src/main/java/dev/practice/dsa/hashing/LongestConsecutive.java)) | [#128](https://leetcode.com/problems/longest-consecutive-sequence/) |
| 7 | [Number of Segments in a String](https://leetcode.com/problems/number-of-segments-in-a-string/) ([local exercise](src/main/java/dev/practice/dsa/strings/WordCount.java)) | [#434](https://leetcode.com/problems/number-of-segments-in-a-string/) |
| 8 | [First Unique Character in a String](https://leetcode.com/problems/first-unique-character-in-a-string/) ([local exercise](src/main/java/dev/practice/dsa/strings/FirstUnique.java)) | [#387](https://leetcode.com/problems/first-unique-character-in-a-string/) |
| 9 | [Group Anagrams](https://leetcode.com/problems/group-anagrams/) ([local exercise](src/main/java/dev/practice/dsa/strings/AnagramGroups.java)) | [#49](https://leetcode.com/problems/group-anagrams/) |

## Week 2 — Two pointers and sliding windows

Sorted pointers, expand/shrink windows and prefix-sum counts. Subarray Sum Equals K allows negatives:
a simple sliding window is not sufficient.

| No. | Question | LeetCode |
|-----|----------|----------|
| 10 | [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) ([local exercise](src/main/java/dev/practice/dsa/strings/Palindrome.java)) | [#125](https://leetcode.com/problems/valid-palindrome/) |
| 11 | [Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) ([local exercise](src/main/java/dev/practice/dsa/two_pointers/TwoSumSorted.java)) | [#167](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) |
| 12 | [3Sum](https://leetcode.com/problems/3sum/) ([local exercise](src/main/java/dev/practice/dsa/two_pointers/ThreeSum.java)) | [#15](https://leetcode.com/problems/3sum/) |
| 13 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) ([local exercise](src/main/java/dev/practice/dsa/two_pointers/ContainerWater.java)) | [#11](https://leetcode.com/problems/container-with-most-water/) |
| 14 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) ([local exercise](src/main/java/dev/practice/dsa/sliding_window/LongestUniqueSubstring.java)) | [#3](https://leetcode.com/problems/longest-substring-without-repeating-characters/) |
| 15 | [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) ([local exercise](src/main/java/dev/practice/dsa/sliding_window/MinimumWindow.java)) | [#76](https://leetcode.com/problems/minimum-window-substring/) |
| 16 | [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) ([local exercise](src/main/java/dev/practice/dsa/hashing/SubarraySum.java)) | [#560](https://leetcode.com/problems/subarray-sum-equals-k/) |

## Week 3 — Search, intervals, stacks and heaps

Binary-search boundaries, comparator ordering, monotonic stacks and PriorityQueue. Start with
sorting solutions, then improve where the contract requires it.

| No. | Question | LeetCode |
|-----|----------|----------|
| 17 | [Search Insert Position](https://leetcode.com/problems/search-insert-position/) ([local exercise](src/main/java/dev/practice/dsa/binary_search/LowerBound.java)) | [#35](https://leetcode.com/problems/search-insert-position/) |
| 18 | [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) ([local exercise](src/main/java/dev/practice/dsa/binary_search/SearchRotated.java)) | [#33](https://leetcode.com/problems/search-in-rotated-sorted-array/) |
| 19 | [Merge Intervals](https://leetcode.com/problems/merge-intervals/) ([local exercise](src/main/java/dev/practice/dsa/intervals/MergeIntervals.java)) | [#56](https://leetcode.com/problems/merge-intervals/) |
| 20 | [Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii/) ([local exercise](src/main/java/dev/practice/dsa/intervals/MeetingRooms.java)) | [#253](https://leetcode.com/problems/meeting-rooms-ii/) |
| 21 | [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) ([local exercise](src/main/java/dev/practice/dsa/stacks/ValidBrackets.java)) | [#20](https://leetcode.com/problems/valid-parentheses/) |
| 22 | [Daily Temperatures](https://leetcode.com/problems/daily-temperatures/) ([local exercise](src/main/java/dev/practice/dsa/stacks/DailyTemperatures.java)) | [#739](https://leetcode.com/problems/daily-temperatures/) |
| 23 | [Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) ([local exercise](src/main/java/dev/practice/dsa/heaps/KthLargest.java)) | [#215](https://leetcode.com/problems/kth-largest-element-in-an-array/) |
| 24 | [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) ([local exercise](src/main/java/dev/practice/dsa/heaps/TopKFrequent.java)) | [#347](https://leetcode.com/problems/top-k-frequent-elements/) |
| 25 | [Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) ([local exercise](src/main/java/dev/practice/dsa/heaps/StreamingMedian.java)) | [#295](https://leetcode.com/problems/find-median-from-data-stream/) |

## Week 4 — Linked lists, trees and graphs

Pointer updates, dummy nodes, BFS/DFS, visited state, indegrees. LRU Cache combines a map and doubly
linked list; draw the links first.

| No. | Question | LeetCode |
|-----|----------|----------|
| 26 | [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) ([local exercise](src/main/java/dev/practice/dsa/linked_lists/ReverseList.java)) | [#206](https://leetcode.com/problems/reverse-linked-list/) |
| 27 | [Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) ([local exercise](src/main/java/dev/practice/dsa/linked_lists/MergeSortedLists.java)) | [#21](https://leetcode.com/problems/merge-two-sorted-lists/) |
| 28 | [Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) ([local exercise](src/main/java/dev/practice/dsa/linked_lists/LinkedListCycle.java)) | [#141](https://leetcode.com/problems/linked-list-cycle/) |
| 29 | [LRU Cache](https://leetcode.com/problems/lru-cache/) ([local exercise](src/main/java/dev/practice/dsa/linked_lists/LruCache.java)) | [#146](https://leetcode.com/problems/lru-cache/) |
| 30 | [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) ([local exercise](src/main/java/dev/practice/dsa/trees/TreeDepth.java)) | [#104](https://leetcode.com/problems/maximum-depth-of-binary-tree/) |
| 31 | [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) ([local exercise](src/main/java/dev/practice/dsa/trees/LevelOrder.java)) | [#102](https://leetcode.com/problems/binary-tree-level-order-traversal/) |
| 32 | [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) ([local exercise](src/main/java/dev/practice/dsa/trees/ValidateBST.java)) | [#98](https://leetcode.com/problems/validate-binary-search-tree/) |
| 33 | [Number of Islands](https://leetcode.com/problems/number-of-islands/) ([local exercise](src/main/java/dev/practice/dsa/graphs/NumberOfIslands.java)) | [#200](https://leetcode.com/problems/number-of-islands/) |
| 34 | [Course Schedule](https://leetcode.com/problems/course-schedule/) ([local exercise](src/main/java/dev/practice/dsa/graphs/CourseSchedule.java)) | [#207](https://leetcode.com/problems/course-schedule/) |

## Week 5 — Backtracking, DP, greedy and bits

Choose/explore/undo; define DP state and base cases before transitions. Explain why a greedy
decision is safe. Distinguish subsequences, combinations and contiguous subarrays.

| No. | Question | LeetCode |
|-----|----------|----------|
| 35 | [Subsets](https://leetcode.com/problems/subsets/) ([local exercise](src/main/java/dev/practice/dsa/backtracking/Subsets.java)) | [#78](https://leetcode.com/problems/subsets/) |
| 36 | [Combination Sum](https://leetcode.com/problems/combination-sum/) ([local exercise](src/main/java/dev/practice/dsa/backtracking/CombinationSum.java)) | [#39](https://leetcode.com/problems/combination-sum/) |
| 37 | [Word Search](https://leetcode.com/problems/word-search/) ([local exercise](src/main/java/dev/practice/dsa/backtracking/WordSearch.java)) | [#79](https://leetcode.com/problems/word-search/) |
| 38 | [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) ([local exercise](src/main/java/dev/practice/dsa/dynamic_programming/ClimbingStairs.java)) | [#70](https://leetcode.com/problems/climbing-stairs/) |
| 39 | [House Robber](https://leetcode.com/problems/house-robber/) ([local exercise](src/main/java/dev/practice/dsa/dynamic_programming/HouseRobber.java)) | [#198](https://leetcode.com/problems/house-robber/) |
| 40 | [Coin Change](https://leetcode.com/problems/coin-change/) ([local exercise](src/main/java/dev/practice/dsa/dynamic_programming/CoinChange.java)) | [#322](https://leetcode.com/problems/coin-change/) |
| 41 | [Jump Game](https://leetcode.com/problems/jump-game/) ([local exercise](src/main/java/dev/practice/dsa/greedy/JumpGame.java)) | [#55](https://leetcode.com/problems/jump-game/) |
| 42 | [Counting Bits](https://leetcode.com/problems/counting-bits/) ([local exercise](src/main/java/dev/practice/dsa/bits/CountingBits.java)) | [#338](https://leetcode.com/problems/counting-bits/) |

## Week 6 — Recall and mock interviews

Use no new questions this week. On days 1–3, retry the problems marked assisted or failed in the
tracker. On days 4–5, run a 45-minute mock: one unseen-to-you selection from this list, followed by
an explanation and test discussion. Day 6 is a mixed review of your weakest two patterns.

A problem is ready only when you can solve it without notes, test edge cases, explain complexity and
handle a small variation. Repeat after two days and seven days; a green test run immediately after
reading a hint is not mastery. For most medium problems, aim eventually for a clear solution within
25–35 minutes, rather than memorizing lines of code.

## After the core

For Java interviews, do the ten [Streams exercises](docs/OPTIONAL_TRACKS.md#java-streams). For
senior backend interviews, prioritize CRUD, test design, debugging, rate limiting and idempotency,
then follow the [design-pattern learning path](docs/DESIGN_PATTERNS.md)
with 23 examples and 12 practical exercises. Choose the remaining DSA extensions when you can
explain the core comfortably. Keep these optional tracks separate from your daily DSA target.
