"""Common two-pointer algorithms for arrays and strings."""

from __future__ import annotations

from collections.abc import MutableSequence, Sequence
from typing import Optional, Tuple, TypeVar

T = TypeVar("T")


def two_sum_sorted(
    values: Sequence[int], target: int
) -> Optional[Tuple[int, int]]:
    """Return a zero-based pair of indices in ascending input, or None."""
    left = 0
    right = len(values) - 1

    while left < right:
        current_sum = values[left] + values[right]
        if current_sum == target:
            return left, right
        if current_sum < target:
            left += 1
        else:
            right -= 1
    return None


def reverse_in_place(values: MutableSequence[T]) -> None:
    """Reverse a mutable sequence using swaps from its two ends."""
    left = 0
    right = len(values) - 1
    while left < right:
        values[left], values[right] = values[right], values[left]
        left += 1
        right -= 1


def is_palindrome(text: str) -> bool:
    """Check whether alphanumeric characters read the same in either direction."""
    left = 0
    right = len(text) - 1

    while left < right:
        while left < right and not text[left].isalnum():
            left += 1
        while left < right and not text[right].isalnum():
            right -= 1
        if text[left].lower() != text[right].lower():
            return False
        left += 1
        right -= 1
    return True


def max_container_area(heights: Sequence[int]) -> int:
    """Return the largest container area for non-negative line heights."""
    left = 0
    right = len(heights) - 1
    best_area = 0

    while left < right:
        width = right - left
        best_area = max(best_area, width * min(heights[left], heights[right]))
        if heights[left] < heights[right]:
            left += 1
        else:
            right -= 1
    return best_area


def remove_duplicates_sorted(values: MutableSequence[int]) -> int:
    """Compact sorted values in place and return the unique-prefix length."""
    if not values:
        return 0

    write = 1
    for read in range(1, len(values)):
        if values[read] != values[write - 1]:
            values[write] = values[read]
            write += 1
    return write
