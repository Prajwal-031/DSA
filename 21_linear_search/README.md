# Linear Search

Linear search (also called sequential search) checks values one at a time until it
finds the target or reaches the end. It works on unsorted collections and needs
no preprocessing.

## How it works

Given `values = [8, 3, 12, 5]` and `target = 12`:

1. Compare `8` with `12`; they differ.
2. Compare `3` with `12`; they differ.
3. Compare `12` with `12`; return its index, `2`.

If no value matches, return `-1`. When the target occurs more than once, this
implementation returns the index of its first occurrence.

```text
for each index from 0 to length(values) - 1:
    if values[index] equals target:
        return index
return -1
```

## Complexity

| Case | Time | Explanation |
|---|---:|---|
| Best | O(1) | The first value is the target. |
| Average | O(n) | A typical search checks a portion of the collection. |
| Worst | O(n) | The target is last or absent, so every value is checked. |

The algorithm uses **O(1) extra space**. It does not modify the input.

For large, already-sorted data, binary search can reduce lookup time to O(log n).
For unsorted data or a one-off lookup, linear search is simple and requires no
sorting.

## Implementations

- Python: [linear_search.py](python/linear_search.py)
- Java: [LinearSearch.java](java/LinearSearch.java)

Both functions accept an integer array/sequence and return the first matching
zero-based index, or `-1` when the target is missing.

## LeetCode practice

These problems use a linear scan as a central step:

### Easy

- [1295. Find Numbers with Even Number of Digits](https://leetcode.com/problems/find-numbers-with-even-number-of-digits/) - scan the values and count those that satisfy the digit rule.
- [1779. Find Nearest Point That Has the Same X or Y Coordinate](https://leetcode.com/problems/find-nearest-point-that-has-the-same-x-or-y-coordinate/) - scan all points and keep the nearest valid point.
- [28. Find the Index of the First Occurrence in a String](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/) - examine candidate starting positions and compare characters.
- [1848. Minimum Distance to the Target Element](https://leetcode.com/problems/minimum-distance-to-the-target-element/) - scan the array and track the smallest distance for a matching value.
- [1380. Lucky Numbers in a Matrix](https://leetcode.com/problems/lucky-numbers-in-a-matrix/) - scan rows and columns to find their extrema.

## Tests

PyTest covers first, middle, and last matches, missing values, duplicates,
negative values, and an empty sequence:

```powershell
python -m pytest .\21_linear_search\python\test_linear_search.py -q
```

JUnit 5 tests are in [LinearSearchTest.java](java/test/LinearSearchTest.java).
This topic includes a Maven project file with the JUnit Jupiter dependency.
Run the Java tests from the topic directory with:

```powershell
mvn test
```

In VS Code, open the repository folder and allow the Java extension to import
the Maven project. If the red import errors remain after dependency download,
run **Java: Clean Java Language Server Workspace** from the Command Palette and
reload the window.
