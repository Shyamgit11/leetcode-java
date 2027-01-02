# LeetCode solutions in Java

Accepted solutions, one folder per problem, grouped by difficulty.

| # | Problem | Level | Approach | Time | Space | Code |
|---|---|---|---|---|---|---|
| 2 | [Add Two Numbers](https://leetcode.com/problems/add-two-numbers/) | Medium | Digit-by-digit sum with carry | O(max(n, m)) | O(1) besides output | [Java](medium/0002-add-two-numbers/Solution.java) |
| 9 | [Palindrome Number](https://leetcode.com/problems/palindrome-number/) | Easy | Reverse half the digits | O(log n) | O(1) | [Java](easy/0009-palindrome-number/Solution.java) |
| 11 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium | Two pointers | O(n) | O(1) | [Java](medium/0011-container-with-most-water/Solution.java) |
| 13 | [Roman to Integer](https://leetcode.com/problems/roman-to-integer/) | Easy | Right-to-left scan | O(n) | O(1) | [Java](easy/0013-roman-to-integer/Solution.java) |
| 14 | [Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/) | Easy | Shrink the prefix | O(total characters) | O(length of first word) | [Java](easy/0014-longest-common-prefix/Solution.java) |
| 15 | [3Sum](https://leetcode.com/problems/3sum/) | Medium | Sort + two pointers | O(n²) | O(log n) besides output | [Java](medium/0015-3sum/Solution.java) |
| 21 | [Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) | Easy | Dummy head + merge | O(n + m) | O(1) | [Java](easy/0021-merge-two-sorted-lists/Solution.java) |
| 26 | [Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | Easy | Read/write pointers | O(n) | O(1) | [Java](easy/0026-remove-duplicates-from-sorted-array/Solution.java) |
| 28 | [Find the Index of the First Occurrence in a String](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/) | Easy | Check every start | O(n × m) | O(1) | [Java](easy/0028-find-the-index-of-the-first-occurrence-in-a-string/Solution.java) |
| 66 | [Plus One](https://leetcode.com/problems/plus-one/) | Easy | Carry from the right | O(n) | O(1), or O(n) if all 9s | [Java](easy/0066-plus-one/Solution.java) |
| 69 | [Sqrt(x)](https://leetcode.com/problems/sqrtx/) | Easy | Binary search | O(log x) | O(1) | [Java](easy/0069-sqrtx/Solution.java) |
| 70 | [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | DP with two variables | O(n) | O(1) | [Java](easy/0070-climbing-stairs/Solution.java) |
| 278 | [First Bad Version](https://leetcode.com/problems/first-bad-version/) | Easy | Binary search | O(log n) | O(1) | [Java](easy/0278-first-bad-version/Solution.java) |
| 1791 | [Find Center of Star Graph](https://leetcode.com/problems/find-center-of-star-graph/) | Easy | Shared node of two edges | O(1) | O(1) | [Java](easy/1791-find-center-of-star-graph/Solution.java) |
| 1796 | [Second Largest Digit in a String](https://leetcode.com/problems/second-largest-digit-in-a-string/) | Easy | Track the top two digits | O(n) | O(1) | [Java](easy/1796-second-largest-digit-in-a-string/Solution.java) |

See [NOTES.md](NOTES.md) for the pattern behind each problem.

## Running the tests

You need a JDK and Bash.

```bash
./run-tests.sh            # every problem
./run-tests.sh 0015 0021  # only these
```

`support/` holds local versions of the classes LeetCode provides (`ListNode`, `VersionControl`) and a small assertion helper.
