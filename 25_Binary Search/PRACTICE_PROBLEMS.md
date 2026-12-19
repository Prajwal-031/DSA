# Binary Search Practice Problems

Problems are grouped by difficulty and ordered to build from exact-value
search to boundary and answer-space patterns.

## Easy

- [704. Binary Search](https://leetcode.com/problems/binary-search/) - implement iterative exact-value search on a sorted array.
- [35. Search Insert Position](https://leetcode.com/problems/search-insert-position/) - find the lower bound, including when the target is absent.
- [278. First Bad Version](https://leetcode.com/problems/first-bad-version/) - find the first true result in a monotonic predicate.
- [367. Valid Perfect Square](https://leetcode.com/problems/valid-perfect-square/) - search for an integer square root without multiplication overflow.

## Medium

- [34. Find First and Last Position of Element in Sorted Array](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) - apply lower and upper bounds to duplicates.
- [33. Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) - identify which half remains sorted.
- [74. Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) - map a sorted matrix to a one-dimensional search interval.
- [875. Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/) - binary-search the minimum feasible rate.
- [410. Split Array Largest Sum](https://leetcode.com/problems/split-array-largest-sum/) - binary-search the smallest feasible maximum subarray sum.

## Hard

- [4. Median of Two Sorted Arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/) - binary-search a partition across two sorted arrays.

## Patterns and edge cases

- Keep the interval convention consistent. The implementation in this topic
  uses inclusive bounds: `low <= high`, then `high = middle - 1` or
  `low = middle + 1`.
- For lower bound, retain a candidate and continue searching to its left;
  for upper bound, continue to its right.
- For answer-space search, first prove feasibility is monotonic, then decide
  whether to find the first feasible or last feasible value.
- Include empty arrays, one-element arrays, duplicates, negative values,
  absent targets, and boundary targets in tests.
