# Revision notes

The pattern behind each problem, and the mistake to watch for.

## Two pointers
- **11. Container With Most Water:** move the shorter wall. The width shrinks on every move, so keeping the shorter wall can never give a bigger area.
- **15. 3Sum:** sort, fix one number, then close in from both ends. Skip repeats of the first number *and* of the left pointer, or triplets repeat.
- **26. Remove Duplicates from Sorted Array:** one pointer reads, one marks where to write. This relies on the array being sorted.

## Binary search
- **278. First Bad Version:** when `mid` is bad, keep it (`right = mid`), because it may be the first one. Use `left + (right - left) / 2` to avoid overflow.
- **69. Sqrt(x):** search for the largest `mid` that fits. Compare `mid <= x / mid`, because `mid * mid` can overflow.

## Linked lists
- **21. Merge Two Sorted Lists:** a dummy head removes the special case for the first node. Attach the leftover list at the end.
- **2. Add Two Numbers:** loop while either list *or the carry* is left. Forgetting the carry loses the last digit of 5 + 5.

## Strings
- **14. Longest Common Prefix:** shrink the prefix until each word starts with it. The empty string always matches, so the loop ends.
- **28. First Occurrence in a String:** stop at `i + m <= n`. KMP would bring O(n × m) down to O(n + m).
- **1796. Second Largest Digit in a String:** track the top two in one pass. Ignore a digit equal to the largest, or repeats count as second.

## Math
- **9. Palindrome Number:** reverse only half the digits, which avoids overflow. Numbers ending in 0 need their own check.
- **13. Roman to Integer:** read right to left and subtract a value that is smaller than the one after it.
- **66. Plus One:** stop at the first digit below 9. Only an all-9s number needs a longer array.

## Graphs
- **1791. Find Center of Star Graph:** any two edges share the center, so two edges are enough.

## Dynamic programming
- **70. Climbing Stairs:** the last move is 1 or 2 steps, so `ways(i) = ways(i - 1) + ways(i - 2)`. Only the last two values are needed.
