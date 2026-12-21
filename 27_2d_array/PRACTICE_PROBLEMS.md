# Two-Dimensional Array Practice Problems

## Easy

- [867. Transpose Matrix](https://leetcode.com/problems/transpose-matrix/) - map each row/column index to its transposed position.

## Medium

- [48. Rotate Image](https://leetcode.com/problems/rotate-image/) - rotate a square matrix in place; compare with the implementation's rectangular, copy-returning rotation.
- [54. Spiral Matrix](https://leetcode.com/problems/spiral-matrix/) - traverse while shrinking the top, bottom, left, and right boundaries.
- [73. Set Matrix Zeroes](https://leetcode.com/problems/set-matrix-zeroes/) - use the first row and column as markers for an O(1)-extra-space solution.
- [240. Search a 2D Matrix II](https://leetcode.com/problems/search-a-2d-matrix-ii/) - use the row and column ordering to eliminate one dimension per step.

## Patterns and edge cases

- Test empty matrices, single rows and columns, and rectangular shapes.
- Keep each boundary update in spiral traversal conditional on the remaining
  row or column range.
- For in-place zero marking, remember whether the first row and first column
  originally contained zeroes before using them as markers.
