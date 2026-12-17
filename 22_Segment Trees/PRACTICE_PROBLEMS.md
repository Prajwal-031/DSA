# Segment Trees Practice Problems

Read the [topic guide](README.md) for the data structure explanation,
implementations, complexity, and test commands.

## Medium

1. [307. Range Sum Query - Mutable](https://leetcode.com/problems/range-sum-query-mutable/) - point updates and inclusive range sums.

## Hard

1. [315. Count of Smaller Numbers After Self](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) - coordinate compression plus a segment tree or Fenwick tree.
2. [699. Falling Squares](https://leetcode.com/problems/falling-squares/) - range maximum queries and updates.
3. [715. Range Module](https://leetcode.com/problems/range-module/) - dynamic interval coverage.
4. [732. My Calendar III](https://leetcode.com/problems/my-calendar-iii/) - dynamic range counting.

## Patterns and edge cases

- Build bottom-up summaries from leaf values.
- A query interval may be disjoint from, fully cover, or partially overlap a
  node interval.
- Point updates must recompute every ancestor on the root-to-leaf path.
- Check single-element ranges, full-array ranges, negative values, and invalid
  bounds.
- Lazy propagation is needed to efficiently support range updates; it is not
  part of the basic point-update implementation in this topic.
