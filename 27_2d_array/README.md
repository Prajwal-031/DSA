# Two-Dimensional Arrays

A two-dimensional array (matrix) stores values in rows and columns. Matrix
algorithms commonly use nested loops, boundary pointers, or the sorted row and
column structure to avoid extra work.

## Implemented algorithms

| Algorithm | Time | Extra space |
|---|---:|---:|
| Transpose | O(rows * columns) | O(rows * columns) |
| Rotate 90 degrees clockwise | O(rows * columns) | O(rows * columns) |
| Spiral traversal | O(rows * columns) | O(rows * columns) for the result |
| Search a row/column-sorted matrix | O(rows + columns) | O(1) |
| Set matrix zeroes | O(rows * columns) | O(1) |

Transpose and rotation return new matrices and support rectangular input.
`set_zeroes` / `setZeroes` modifies its matrix in place. Matrix operations
require rectangular input; ragged matrices are rejected. Searching assumes each
row and column is sorted in non-decreasing order.

## Implementations and tests

- Python: [two_d_array.py](python/two_d_array.py)
- Python tests: [test_two_d_array.py](python/test_two_d_array.py)
- Java: [TwoDArray.java](java/TwoDArray.java)
- JUnit 5 tests: [TwoDArrayTest.java](java/test/TwoDArrayTest.java)

Run Python tests from the repository root:

```powershell
python -m pytest .\27_2d_array\python\test_two_d_array.py -q
```

Run Java tests from this topic folder:

```powershell
mvn test
```
