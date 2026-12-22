"""Separate-chaining hash map and common hash-table interview patterns."""

from collections import Counter, defaultdict
from heapq import heappop, heappush
from typing import Dict, Generic, Iterable, Iterator, List, Optional, Tuple, TypeVar

K = TypeVar("K")
V = TypeVar("V")


class _Entry(Generic[K, V]):
    def __init__(self, key: K, value: V) -> None:
        self.key = key
        self.value = value


class HashTable(Generic[K, V]):
    """A small separate-chaining map that grows above a 0.75 load factor."""

    _INITIAL_CAPACITY = 8
    _MAX_LOAD_FACTOR = 0.75

    def __init__(self) -> None:
        self._buckets: List[List[_Entry[K, V]]] = [
            [] for _ in range(self._INITIAL_CAPACITY)
        ]
        self._size = 0

    def __len__(self) -> int:
        return self._size

    def __contains__(self, key: object) -> bool:
        bucket = self._buckets[hash(key) % len(self._buckets)]
        return any(entry.key == key for entry in bucket)

    def __getitem__(self, key: K) -> V:
        bucket = self._buckets[hash(key) % len(self._buckets)]
        for entry in bucket:
            if entry.key == key:
                return entry.value
        raise KeyError(key)

    def __setitem__(self, key: K, value: V) -> None:
        bucket = self._buckets[hash(key) % len(self._buckets)]
        for entry in bucket:
            if entry.key == key:
                entry.value = value
                return

        bucket.append(_Entry(key, value))
        self._size += 1
        if self._size / len(self._buckets) > self._MAX_LOAD_FACTOR:
            self._resize()

    def __delitem__(self, key: K) -> None:
        bucket = self._buckets[hash(key) % len(self._buckets)]
        for index, entry in enumerate(bucket):
            if entry.key == key:
                del bucket[index]
                self._size -= 1
                return
        raise KeyError(key)

    def get(self, key: K, default: Optional[V] = None) -> Optional[V]:
        try:
            return self[key]
        except KeyError:
            return default

    def items(self) -> Iterator[Tuple[K, V]]:
        for bucket in self._buckets:
            for entry in bucket:
                yield entry.key, entry.value

    def _resize(self) -> None:
        old_buckets = self._buckets
        self._buckets = [[] for _ in range(len(old_buckets) * 2)]
        for bucket in old_buckets:
            for entry in bucket:
                index = hash(entry.key) % len(self._buckets)
                self._buckets[index].append(entry)


def two_sum(nums: Iterable[int], target: int) -> List[int]:
    """Return indices of two values summing to target, or [] if none exist."""
    seen: Dict[int, int] = {}
    for index, value in enumerate(nums):
        complement = target - value
        if complement in seen:
            return [seen[complement], index]
        seen[value] = index
    return []


def is_anagram(first: str, second: str) -> bool:
    """Return whether two strings contain the same characters with same counts."""
    return Counter(first) == Counter(second)


def group_anagrams(words: Iterable[str]) -> List[List[str]]:
    """Group words by their sorted-character canonical key."""
    groups: Dict[str, List[str]] = defaultdict(list)
    for word in words:
        groups["".join(sorted(word))].append(word)
    return list(groups.values())


def top_k_frequent(nums: Iterable[int], k: int) -> List[int]:
    """Return the k most frequent distinct values using a size-k min-heap."""
    counts = Counter(nums)
    if k < 0 or k > len(counts):
        raise ValueError("k must be between 0 and the number of distinct values")
    heap: List[Tuple[int, int]] = []
    for value, frequency in counts.items():
        heappush(heap, (frequency, value))
        if len(heap) > k:
            heappop(heap)
    return [value for _, value in heap]


def longest_consecutive(nums: Iterable[int]) -> int:
    """Return the longest consecutive run in expected O(n) time."""
    values = set(nums)
    longest = 0
    for value in values:
        if value - 1 not in values:
            end = value
            while end + 1 in values:
                end += 1
            longest = max(longest, end - value + 1)
    return longest
