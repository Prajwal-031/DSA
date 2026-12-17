"""Linear search over an integer sequence."""

from collections.abc import Sequence


def linear_search(values: Sequence[int], target: int) -> int:
    """Return the first index containing target, or -1 if it is absent."""
    for index, value in enumerate(values):
        if value == target:
            return index
    return -1
