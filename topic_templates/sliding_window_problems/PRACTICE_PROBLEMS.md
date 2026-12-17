# Sliding Window Practice Problems

See the [topic guide](README.md) for fixed/variable window patterns,
implementations, complexity, and test commands.

## Easy

1. [643. Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/) - fixed-size window sum.

## Medium

1. [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) - variable window with last-seen positions.
2. [209. Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) - shrink a non-negative-value window after reaching the target.
3. [1004. Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/) - keep at most `k` zeroes in the current window.

## Hard

1. [76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) - satisfy character-frequency requirements, then shrink.
2. [239. Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/) - use a monotonic deque to maintain the current maximum.

## Edge cases and invariants

- Empty input and a window size equal to the input length.
- Repeated characters or values at both window boundaries.
- A constraint that is never satisfied.
- For sum-based shrinking, values must be non-negative so expanding the right edge cannot lower the sum.
