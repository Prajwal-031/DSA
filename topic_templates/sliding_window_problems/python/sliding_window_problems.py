"""Fixed- and variable-size sliding-window algorithms."""

from collections.abc import Sequence


def max_sum_subarray_of_size_k(values: Sequence[int], k: int) -> int:
    """Return the largest sum among contiguous windows of exactly k values."""
    if not 1 <= k <= len(values):
        raise ValueError("k must be between 1 and the number of values")

    window_sum = 0
    for index in range(k):
        window_sum += values[index]
    best_sum = window_sum

    for right in range(k, len(values)):
        window_sum += values[right] - values[right - k]
        best_sum = max(best_sum, window_sum)
    return best_sum


def longest_unique_substring(text: str) -> int:
    """Return the length of the longest substring with no repeated characters."""
    last_seen: dict[str, int] = {}
    left = 0
    longest = 0

    for right, character in enumerate(text):
        previous = last_seen.get(character)
        if previous is not None and previous >= left:
            left = previous + 1
        last_seen[character] = right
        longest = max(longest, right - left + 1)
    return longest


def min_subarray_length(target: int, values: Sequence[int]) -> int:
    """Return the shortest non-empty range with sum >= target, or 0 if absent."""
    if target <= 0:
        raise ValueError("target must be positive")
    if any(value < 0 for value in values):
        raise ValueError("values must be non-negative")

    left = 0
    window_sum = 0
    shortest = len(values) + 1

    for right, value in enumerate(values):
        window_sum += value
        while window_sum >= target:
            shortest = min(shortest, right - left + 1)
            window_sum -= values[left]
            left += 1

    return 0 if shortest > len(values) else shortest
