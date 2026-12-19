# Binary Search

Binary search finds a target in a **sorted** collection by repeatedly
discarding the half that cannot contain it. It is a good choice for repeated
lookups or large sorted data; sorting an unsorted collection first may cost
more than a single linear search.

## How it works

For `values = [-8, -2, 0, 5, 11, 19]` and `target = 5`:

1. Start with the inclusive search interval `[0, 5]`.
2. Check its middle index, `2`; the value `0` is less than `5`, so continue
   in the right half.
3. Check index `4`; the value `11` is greater than `5`, so continue left.
4. Check index `3`; the value is `5`, so return `3`.

The implementation maintains an inclusive interval `[low, high]`. After each
comparison, it removes the midpoint and the half that cannot contain the
target. The loop ends when the target is found or the interval is empty.

```text
low = 0
high = length(values) - 1
while low <= high:
    middle = low + floor((high - low) / 2)
    if values[middle] == target:
        return middle
    if values[middle] < target:
        low = middle + 1
    else:
        high = middle - 1
return -1
```

## Requirements and behavior

- Input must be sorted in **ascending** order. The implementation does not
  validate or sort the input.
- Returns a zero-based index of a matching value, or `-1` if absent.
- If duplicates exist, it may return any matching index; finding the first
  occurrence requires a lower-bound variant.
- The input is not modified.

## Complexity

| Case | Time | Explanation |
|---|---:|---|
| Best | O(1) | The first midpoint is the target. |
| Average | O(log n) | Each comparison halves the remaining interval. |
| Worst | O(log n) | The target is absent or at the last remaining position. |

The iterative implementation uses **O(1) extra space**. Binary search relies
on random access; on a linked list, reaching each midpoint takes additional
time.

## Implementations and tests

- Python: [binary_search.py](python/binary_search.py)
- Python tests: [test_binary_search.py](python/test_binary_search.py)
- Java: [BinarySearch.java](java/BinarySearch.java)
- JUnit 5 tests: [BinarySearchTest.java](java/test/BinarySearchTest.java)

Run Python tests from the repository root:

```powershell
python -m pytest ".\25_Binary Search\python\test_binary_search.py" -q
```

Run Java tests from this topic folder:

```powershell
mvn test
```

## Practice problems

See [PRACTICE_PROBLEMS.md](PRACTICE_PROBLEMS.md) for problems grouped by
difficulty, including exact search, boundary search, rotated arrays, and
searching over an answer space.

## Study path

1. Trace the interval updates for a target smaller than, inside, and larger
   than the sample array.
2. Test empty and single-element inputs, duplicates, negative values, and
   targets outside the array's range.
3. Modify the loop to find the first index whose value is greater than or
   equal to a target (lower bound), then use it to implement insertion
   position.
4. Compare exact-value search with binary search over a monotonic answer
   space, as in Koko Eating Bananas.
