# Two Pointer Method

The two-pointer method uses two indices or references to process a collection
without repeatedly searching it. The pointers may start at opposite ends, move
at different speeds, or define the sides of a sliding window.

## Core patterns

### Opposite ends

Use `left = 0` and `right = n - 1`, then move one or both toward the center.
For a sorted array, compare the endpoint sum with the target:

- If the sum is too small, move `left` right to increase it.
- If the sum is too large, move `right` left to decrease it.
- If the sum matches, return the pair.

The sorted order makes each pointer move safe: values discarded at that side
cannot form a solution with any remaining endpoint.

### Same direction (read/write)

Use one pointer to scan and another to mark where the next kept value belongs.
This supports in-place filtering, such as removing duplicates from a sorted
array. The prefix before the write pointer contains the processed result.

### Shrinking window

Start with a window spanning both ends. For Container With Most Water, the
shorter side limits the area. Moving the taller side cannot improve the height
limit and reduces width, so move the shorter side inward.

Sliding-window problems also use two pointers, but maintain a variable window
and often update counts as its boundaries move.

## Implementations

The Python and Java examples implement sorted two-sum, in-place reversal,
alphanumeric palindrome checking, maximum container area, and in-place removal
of duplicates from sorted input.

- Python: [two_pointer_method.py](python/two_pointer_method.py)
- PyTest: [test_two_pointer_method.py](python/test_two_pointer_method.py)
- Java: [TwoPointerMethod.java](java/TwoPointerMethod.java)
- JUnit 5: [TwoPointerMethodTest.java](java/test/TwoPointerMethodTest.java)

`two_sum_sorted` requires ascending input and returns a zero-based index pair,
or `None`/an empty Java array when no pair exists. `remove_duplicates_sorted`
requires sorted input and returns the length of the unique prefix; values after
that prefix are unspecified. These methods modify only the input documented as
in-place.

## Complexity

| Operation | Time | Extra space |
|---|---:|---:|
| Sorted two-sum | O(n) | O(1) |
| Reverse in place | O(n) | O(1) |
| Valid palindrome | O(n) | O(1) |
| Container with most water | O(n) | O(1) |
| Remove duplicates from sorted array | O(n) | O(1) |

The `3Sum` pattern sorts first, then scans with two pointers: O(n^2) time, plus
the storage needed for returned triplets.

## Tests and demos

Run Python tests from the repository root:

```powershell
python -m pytest .\23_two_pointer_method\python\test_two_pointer_method.py -q
```

Run the Java demo from the topic folder:

```powershell
javac .\java\TwoPointerMethod.java
java -cp .\java TwoPointerMethod
```

Run JUnit 5 tests from this topic folder:

```powershell
mvn test
```

## LeetCode practice

### Easy

- [26. Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) - read/write pointers over sorted input.
- [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) - compare filtered characters from both ends.
- [167. Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) - move pointers based on the endpoint sum.
- [344. Reverse String](https://leetcode.com/problems/reverse-string/) - swap values from opposite ends.

### Medium

- [11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/) - shrink the interval by moving its shorter side.
- [15. 3Sum](https://leetcode.com/problems/3sum/) - sort, fix one value, then scan with two pointers.
- [42. Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) - track left/right maximums while moving inward.

## Problem-solving checklist

1. State what each pointer represents and where it starts.
2. Write down the invariant that remains true after each move.
3. Prove why a pointer can be advanced without skipping a valid answer.
4. Check empty, one-element, duplicate, and no-solution inputs.
