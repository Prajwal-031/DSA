"""Binary search over an ascending integer sequence."""

from collections.abc import Sequence


def binary_search(values: Sequence[int], target: int) -> int:
    """Return an index containing target, or -1 if it is absent.

    The sequence must be sorted in ascending order. If target occurs more
    than once, the returned index may be any matching index.
    """
    low = 0
    high = len(values) - 1

    while low <= high:
        middle = low + (high - low) // 2
        value = values[middle]

        if value == target:
            return middle
        if value < target:
            low = middle + 1
        else:
            high = middle - 1

    return -1
