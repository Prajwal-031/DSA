import unittest

from hash_table import (
    HashTable,
    group_anagrams,
    is_anagram,
    longest_consecutive,
    top_k_frequent,
    two_sum,
)


class CollisionKey:
    def __init__(self, value):
        self.value = value

    def __hash__(self):
        return 1

    def __eq__(self, other):
        return isinstance(other, CollisionKey) and self.value == other.value


class HashTableTests(unittest.TestCase):
    def test_insert_lookup_update_and_delete_with_collisions(self):
        table = HashTable()
        first = CollisionKey("first")
        second = CollisionKey("second")

        table[first] = 10
        table[second] = 20
        self.assertEqual(table[first], 10)
        self.assertEqual(table[second], 20)
        self.assertEqual(len(table), 2)

        table[first] = 11
        self.assertEqual(table[first], 11)
        self.assertEqual(len(table), 2)

        del table[first]
        self.assertNotIn(first, table)
        self.assertEqual(table[second], 20)
        self.assertEqual(len(table), 1)

    def test_resize_preserves_entries_and_none_key(self):
        table = HashTable()
        table[None] = "none"
        for value in range(100):
            table[value] = value * value

        self.assertEqual(len(table), 101)
        self.assertEqual(table[None], "none")
        for value in range(100):
            self.assertEqual(table[value], value * value)

    def test_missing_key_and_default(self):
        table = HashTable()
        self.assertEqual(table.get("missing"), None)
        self.assertEqual(table.get("missing", 5), 5)
        with self.assertRaises(KeyError):
            _ = table["missing"]
        with self.assertRaises(KeyError):
            del table["missing"]

    def test_items_contains_and_empty_value(self):
        table = HashTable()
        table["empty"] = ""
        table["zero"] = 0
        self.assertIn("empty", table)
        self.assertEqual(dict(table.items()), {"empty": "", "zero": 0})


class PatternTests(unittest.TestCase):
    def test_two_sum_uses_distinct_indices(self):
        self.assertEqual(two_sum([3, 3], 6), [0, 1])
        self.assertEqual(two_sum([1, 2], 8), [])

    def test_anagram_and_grouping(self):
        self.assertTrue(is_anagram("listen", "silent"))
        self.assertFalse(is_anagram("rat", "car"))
        groups = group_anagrams(["eat", "tea", "tan", "ate", "nat", "bat"])
        self.assertEqual(
            {frozenset(group) for group in groups},
            {frozenset({"eat", "tea", "ate"}), frozenset({"tan", "nat"}), frozenset({"bat"})},
        )

    def test_top_k_frequent_and_invalid_k(self):
        self.assertEqual(set(top_k_frequent([1, 1, 1, 2, 2, 3], 2)), {1, 2})
        self.assertEqual(top_k_frequent([1, 1], 0), [])
        with self.assertRaises(ValueError):
            top_k_frequent([1], 2)

    def test_longest_consecutive_handles_empty_duplicates_and_negatives(self):
        self.assertEqual(longest_consecutive([]), 0)
        self.assertEqual(longest_consecutive([100, 4, 200, 1, 3, 2, 2]), 4)
        self.assertEqual(longest_consecutive([-2, -1, 0, 5]), 3)


if __name__ == "__main__":
    unittest.main()
