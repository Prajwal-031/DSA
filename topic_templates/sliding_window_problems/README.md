# Sliding Window Problems

Sliding window is a way to process contiguous ranges by moving a left and right
boundary instead of recomputing every range from scratch. It is especially
useful when the window can be updated by adding the new right value and removing
values from the left.

## Two common patterns

### Fixed-size window

For a window of length `k`, calculate the first window once. For each next
position, add the new rightmost value and subtract the value that left the
window. This gives O(n) time instead of recalculating each sum in O(nk).

### Variable-size window

Expand the right boundary while maintaining the window state. When the current
window violates a constraint, advance the left boundary until it is valid
again. Track the best valid answer as the window changes.

For a sum threshold, this shrink-and-expand strategy requires non-negative
values; negative values can make the sum decrease when the window expands.
String uniqueness instead maintains each character's latest index and advances
the left boundary past a repeated character.

## Implementations

- Python: [sliding_window_problems.py](python/sliding_window_problems.py)
- PyTest: [test_sliding_window_problems.py](python/test_sliding_window_problems.py)
- Java: [SlidingWindowProblems.java](java/SlidingWindowProblems.java)
- JUnit 5: [SlidingWindowProblemsTest.java](java/test/SlidingWindowProblemsTest.java)

The examples implement maximum sum for a fixed-size window, longest substring
without repeated characters, and minimum length of a subarray meeting a
positive-sum threshold. The threshold method accepts non-negative array values.

## Complexity

| Problem | Time | Extra space |
|---|---:|---:|
| Maximum sum, fixed window | O(n) | O(1) |
| Longest unique-character substring | O(n) | O(u) |
| Minimum qualifying subarray length | O(n) | O(1) |

`u` is the number of distinct characters encountered. Each boundary advances at
most `n` times, so the variable-window scans are linear.

## Tests and demo

Run Python tests from the repository root:

```powershell
python -m pytest .\24_sliding_window_problems\python\test_sliding_window_problems.py -q
```

Run the Java demo from the topic folder:

```powershell
javac .\java\SlidingWindowProblems.java
java -cp .\java SlidingWindowProblems
```

Run JUnit 5 tests from this topic folder:

```powershell
mvn test
```

## LeetCode practice

### Easy

- [643. Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/) - fixed-size window; maximizing average is equivalent to maximizing the sum for a fixed length.

### Medium

- [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) - variable window with last-seen character indices.
- [209. Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) - shrink a positive-number window when its sum reaches the target.
- [1004. Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/) - allow at most `k` zeroes in a variable window.

### Hard

- [76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) - track character counts while shrinking a valid window.
- [239. Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/) - maintain a monotonic deque for each fixed-size window.

## Problem-solving checklist

1. Decide whether the window has a fixed or variable length.
2. Define exactly what state the window maintains.
3. State the condition that makes a window valid.
4. Ensure each pointer only moves forward; each element should enter and leave at most once.
5. Test empty input, a window equal to the full input, repeated values, and no valid window.
