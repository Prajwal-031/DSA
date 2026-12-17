# Segment Trees

A segment tree stores summaries for ranges of an array in a binary tree. Each
node represents an interval; its children represent the left and right halves.
For a sum tree, a parent stores the sum of its children.

Segment trees are useful when an array changes over time and queries ask about
subranges. They avoid rescanning the entire range after every update.

## Example

For `values = [2, 1, 5, 3]`, the root stores the total `11`. Its children store
the sums of `[2, 1]` and `[5, 3]`, which are `3` and `8`.

The inclusive range query `[1, 3]` returns `1 + 5 + 3 = 9`. If index `1` is
updated from `1` to `4`, only the nodes on that index's path to the root need
updating; the same query then returns `4 + 5 + 3 = 12`.

## Operations in this implementation

- **Build**: recursively divide the array into halves and store each interval's
  sum.
- **Range sum**: use a stored node value when its interval is fully covered;
  otherwise query the overlapping children.
- **Point update**: replace one leaf and recompute the sums on its path to the
  root.

Ranges are **zero-based and inclusive**. Queries require `0 <= left <= right <
size`; updates require `0 <= index < size`. Empty arrays can be constructed, but
have no valid query or update indices.

## Complexity

| Operation | Time | Extra space |
|---|---:|---:|
| Build | O(n) | O(n) |
| Range sum | O(log n) | O(log n) recursion |
| Point update | O(log n) | O(log n) recursion |

This topic implements a sum segment tree with point updates. Range updates with
lazy propagation are a related extension, not included in this implementation.

## Implementations and tests

- Python: [segment_tree.py](python/segment_tree.py)
- Python tests: [test_segment_tree.py](python/test_segment_tree.py)
- Java: [SegmentTree.java](java/SegmentTree.java)
- JUnit 5 tests: [SegmentTreeTest.java](java/test/SegmentTreeTest.java)

Run the Java demo from the topic folder:

```powershell
javac .\java\SegmentTree.java
java -cp .\java SegmentTree
```

Run Python tests from the repository root:

```powershell
python -m pytest ".\22_Segment Trees\python\test_segment_tree.py" -q
```

Run Java tests from this topic folder with Maven:

```powershell
mvn test
```

## LeetCode practice

### Medium

- [307. Range Sum Query - Mutable](https://leetcode.com/problems/range-sum-query-mutable/) - implement point updates and range-sum queries.

### Hard

- [315. Count of Smaller Numbers After Self](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) - use a segment tree over compressed values or a Fenwick tree.
- [699. Falling Squares](https://leetcode.com/problems/falling-squares/) - range maximum updates and queries, commonly solved with a lazy or dynamic segment tree.
- [715. Range Module](https://leetcode.com/problems/range-module/) - maintain covered intervals with a segment tree or interval structure.
- [732. My Calendar III](https://leetcode.com/problems/my-calendar-iii/) - maintain interval overlap counts with a dynamic segment tree.

## Study path

1. Trace the build for a four-element array and write the interval stored at
   each node.
2. Trace a range query that exactly covers a node and one that partially
   overlaps several nodes.
3. Apply a point update and identify which ancestors must be recomputed.
4. Compare the segment tree with a Fenwick tree for the operations in problem
   307.
