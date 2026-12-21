import pytest

from two_d_array import (
    rotate_clockwise,
    search_sorted_matrix,
    set_zeroes,
    spiral_order,
    transpose,
)


def test_transpose_supports_rectangular_and_empty_matrices():
    assert transpose([[1, 2, 3], [4, 5, 6]]) == [[1, 4], [2, 5], [3, 6]]
    assert transpose([]) == []


def test_rotate_clockwise_supports_rectangular_matrix():
    assert rotate_clockwise([[1, 2, 3], [4, 5, 6]]) == [
        [4, 1],
        [5, 2],
        [6, 3],
    ]


def test_spiral_order_handles_rectangular_and_single_row_matrices():
    assert spiral_order([[1, 2, 3], [4, 5, 6], [7, 8, 9]]) == [
        1, 2, 3, 6, 9, 8, 7, 4, 5
    ]
    assert spiral_order([[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12]]) == [
        1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7
    ]
    assert spiral_order([[1, 2, 3, 4]]) == [1, 2, 3, 4]
    assert spiral_order([[1], [2], [3]]) == [1, 2, 3]
    assert spiral_order([]) == []


def test_search_sorted_matrix_finds_and_rejects_targets():
    matrix = [[1, 4, 7], [2, 5, 8], [3, 6, 9]]

    assert search_sorted_matrix(matrix, 6)
    assert not search_sorted_matrix(matrix, 10)
    assert not search_sorted_matrix([], 1)


def test_set_zeroes_marks_rows_and_columns_in_place():
    matrix = [[1, 1, 1], [1, 0, 1], [1, 1, 1]]

    assert set_zeroes(matrix) is None
    assert matrix == [[1, 0, 1], [0, 0, 0], [1, 0, 1]]


def test_set_zeroes_handles_zero_in_first_row_and_column():
    matrix = [[0, 1, 2], [3, 4, 5], [6, 0, 8]]

    set_zeroes(matrix)

    assert matrix == [[0, 0, 0], [0, 0, 5], [0, 0, 0]]


def test_matrix_algorithms_reject_ragged_input():
    with pytest.raises(ValueError, match="rectangular"):
        transpose([[1, 2], [3]])

    with pytest.raises(ValueError, match="rectangular"):
        set_zeroes([[1], [2, 3]])
