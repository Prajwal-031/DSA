"""Segment tree supporting point updates and inclusive range-sum queries."""

from collections.abc import Sequence


class SegmentTree:
    """A sum segment tree over a fixed-size sequence of integers."""

    def __init__(self, values: Sequence[int]) -> None:
        self._size = len(values)
        self._tree = [0] * (4 * self._size)
        if self._size:
            self._build(1, 0, self._size - 1, values)

    def range_sum(self, left: int, right: int) -> int:
        """Return the sum in the inclusive range [left, right]."""
        if not 0 <= left <= right < self._size:
            raise IndexError("range must satisfy 0 <= left <= right < size")
        return self._range_sum(1, 0, self._size - 1, left, right)

    def update(self, index: int, value: int) -> None:
        """Set the value at index and update its ancestor sums."""
        if not 0 <= index < self._size:
            raise IndexError("index must be within the segment tree")
        self._update(1, 0, self._size - 1, index, value)

    def _build(self, node: int, start: int, end: int, values: Sequence[int]) -> None:
        if start == end:
            self._tree[node] = values[start]
            return

        middle = (start + end) // 2
        self._build(node * 2, start, middle, values)
        self._build(node * 2 + 1, middle + 1, end, values)
        self._tree[node] = self._tree[node * 2] + self._tree[node * 2 + 1]

    def _range_sum(
        self,
        node: int,
        start: int,
        end: int,
        query_left: int,
        query_right: int,
    ) -> int:
        if query_left <= start and end <= query_right:
            return self._tree[node]

        middle = (start + end) // 2
        total = 0
        if query_left <= middle:
            total += self._range_sum(
                node * 2, start, middle, query_left, query_right
            )
        if query_right > middle:
            total += self._range_sum(
                node * 2 + 1, middle + 1, end, query_left, query_right
            )
        return total

    def _update(
        self, node: int, start: int, end: int, index: int, value: int
    ) -> None:
        if start == end:
            self._tree[node] = value
            return

        middle = (start + end) // 2
        if index <= middle:
            self._update(node * 2, start, middle, index, value)
        else:
            self._update(node * 2 + 1, middle + 1, end, index, value)
        self._tree[node] = self._tree[node * 2] + self._tree[node * 2 + 1]
