"""Common algorithms for rectangular two-dimensional integer matrices."""

from typing import List, Sequence, Tuple


def _dimensions(matrix: Sequence[Sequence[int]]) -> Tuple[int, int]:
    """Return matrix dimensions, rejecting ragged input."""
    rows = len(matrix)
    if rows == 0:
        return 0, 0

    columns = len(matrix[0])
    if any(len(row) != columns for row in matrix):
        raise ValueError("matrix must be rectangular")
    return rows, columns


def transpose(matrix: Sequence[Sequence[int]]) -> List[List[int]]:
    """Return the transpose of a matrix."""
    rows, columns = _dimensions(matrix)
    return [[matrix[row][column] for row in range(rows)] for column in range(columns)]


def rotate_clockwise(matrix: Sequence[Sequence[int]]) -> List[List[int]]:
    """Return a new matrix rotated 90 degrees clockwise."""
    rows, columns = _dimensions(matrix)
    return [
        [matrix[row][column] for row in range(rows - 1, -1, -1)]
        for column in range(columns)
    ]


def spiral_order(matrix: Sequence[Sequence[int]]) -> List[int]:
    """Return matrix values in clockwise spiral order."""
    rows, columns = _dimensions(matrix)
    result: List[int] = []
    top, bottom = 0, rows - 1
    left, right = 0, columns - 1

    while top <= bottom and left <= right:
        result.extend(matrix[top][column] for column in range(left, right + 1))
        top += 1

        for row in range(top, bottom + 1):
            result.append(matrix[row][right])
        right -= 1

        if top <= bottom:
            result.extend(matrix[bottom][column] for column in range(right, left - 1, -1))
            bottom -= 1

        if left <= right:
            for row in range(bottom, top - 1, -1):
                result.append(matrix[row][left])
            left += 1

    return result


def search_sorted_matrix(
    matrix: Sequence[Sequence[int]], target: int
) -> bool:
    """Search a matrix whose rows and columns are sorted ascending."""
    rows, columns = _dimensions(matrix)
    row, column = 0, columns - 1

    while row < rows and column >= 0:
        value = matrix[row][column]
        if value == target:
            return True
        if value > target:
            column -= 1
        else:
            row += 1
    return False


def set_zeroes(matrix: List[List[int]]) -> None:
    """Set each row and column containing zero to zero in place."""
    rows, columns = _dimensions(matrix)
    if rows == 0 or columns == 0:
        return

    first_row_has_zero = any(matrix[0][column] == 0 for column in range(columns))
    first_column_has_zero = any(matrix[row][0] == 0 for row in range(rows))

    for row in range(1, rows):
        for column in range(1, columns):
            if matrix[row][column] == 0:
                matrix[row][0] = 0
                matrix[0][column] = 0

    for row in range(1, rows):
        for column in range(1, columns):
            if matrix[row][0] == 0 or matrix[0][column] == 0:
                matrix[row][column] = 0

    if first_row_has_zero:
        for column in range(columns):
            matrix[0][column] = 0
    if first_column_has_zero:
        for row in range(rows):
            matrix[row][0] = 0
