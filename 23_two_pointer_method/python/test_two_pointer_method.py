import pytest

from two_pointer_method import (
    is_palindrome,
    max_container_area,
    remove_duplicates_sorted,
    reverse_in_place,
    two_sum_sorted,
)


def test_two_sum_sorted_returns_zero_based_indices():
    assert two_sum_sorted([2, 7, 11, 15], 9) == (0, 1)


def test_two_sum_sorted_handles_duplicates_and_no_solution():
    assert two_sum_sorted([1, 2, 3, 4, 4], 8) == (3, 4)
    assert two_sum_sorted([1, 2, 3], 10) is None
    assert two_sum_sorted([], 0) is None


@pytest.mark.parametrize(
    ("values", "expected"),
    [([], []), ([1], [1]), ([1, 2, 3], [3, 2, 1]), ([1, 2, 3, 4], [4, 3, 2, 1])],
)
def test_reverse_in_place(values, expected):
    reverse_in_place(values)
    assert values == expected


def test_is_palindrome_ignores_punctuation_and_case():
    assert is_palindrome("A man, a plan, a canal: Panama")
    assert not is_palindrome("race a car")
    assert is_palindrome("!!!")


def test_max_container_area():
    assert max_container_area([1, 8, 6, 2, 5, 4, 8, 3, 7]) == 49
    assert max_container_area([1, 1]) == 1
    assert max_container_area([]) == 0


def test_remove_duplicates_sorted_compacts_unique_prefix():
    values = [0, 0, 1, 1, 2]

    length = remove_duplicates_sorted(values)

    assert length == 3
    assert values[:length] == [0, 1, 2]


def test_remove_duplicates_sorted_handles_empty_and_single_value():
    empty = []
    single = [5]

    assert remove_duplicates_sorted(empty) == 0
    assert remove_duplicates_sorted(single) == 1
    assert single == [5]
