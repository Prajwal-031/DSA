import pytest

from sliding_window_problems import (
    longest_unique_substring,
    max_sum_subarray_of_size_k,
    min_subarray_length,
)


def test_max_sum_fixed_window():
    assert max_sum_subarray_of_size_k([2, 1, 5, 1, 3, 2], 3) == 9


def test_max_sum_fixed_window_handles_negative_values_and_full_window():
    assert max_sum_subarray_of_size_k([-5, -2, -8], 1) == -2
    assert max_sum_subarray_of_size_k([1, 2, 3], 3) == 6


@pytest.mark.parametrize("k", [0, -1, 4])
def test_max_sum_fixed_window_rejects_invalid_size(k):
    with pytest.raises(ValueError):
        max_sum_subarray_of_size_k([1, 2, 3], k)


def test_longest_unique_substring():
    assert longest_unique_substring("abcabcbb") == 3
    assert longest_unique_substring("bbbbb") == 1
    assert longest_unique_substring("pwwkew") == 3


def test_longest_unique_substring_handles_empty_and_all_unique():
    assert longest_unique_substring("") == 0
    assert longest_unique_substring("abcd") == 4


def test_min_subarray_length():
    assert min_subarray_length(7, [2, 3, 1, 2, 4, 3]) == 2
    assert min_subarray_length(4, [1, 4, 4]) == 1
    assert min_subarray_length(11, [1, 1, 1, 1]) == 0


def test_min_subarray_length_handles_zero_values():
    assert min_subarray_length(3, [0, 2, 0, 1]) == 3


def test_min_subarray_length_rejects_invalid_inputs():
    with pytest.raises(ValueError):
        min_subarray_length(0, [1, 2])
    with pytest.raises(ValueError):
        min_subarray_length(2, [1, -1, 2])
