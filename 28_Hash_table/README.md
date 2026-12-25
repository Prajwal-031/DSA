# Hash Tables

Hash tables store key-value pairs and use a hash function to choose where each
key belongs. They are useful when an algorithm needs fast membership checks,
frequency counts, grouping, or lookup by a previously seen value.

## Core ideas

1. **Hashing:** A hash function maps a key to an integer. The table maps that
   integer to a bucket. Different keys can map to the same bucket.
2. **Equality:** A hash is only a way to find a candidate bucket. Keys still
   need an equality check before a value is read, updated, or removed.
3. **Collision resolution:** The implementations here use **separate
   chaining**: each bucket stores a list of entries. Other common strategies
   include linear probing and quadratic probing.
4. **Load factor:** `number of entries / number of buckets`. The maps grow when
   the load factor exceeds `0.75`, keeping average bucket lengths bounded.
5. **Key stability:** A key's hash and equality behavior must not change while
   the key is stored in a hash table.

## Hash functions

A hash function converts a key into an integer that is used to select a bucket.
A useful hash function is deterministic and distributes the keys in the
expected workload across buckets. It does not need to produce a unique value:
collisions are expected, and the table resolves them by checking key equality.

The table typically reduces the hash to a bucket index, for example with
`hash(key) % number_of_buckets`. Hash functions should be chosen for the key
type and workload; mutable keys are especially risky because changing a key's
hash after insertion can make its entry unreachable.

## When to use a hash table

Use a hash table when you need fast expected-time lookup by key, membership
checks, or aggregation of values by a key. Common examples include:

- Counting occurrences, such as character frequencies.
- Checking whether an item has already been seen.
- Grouping records by a normalized or computed key.
- Remembering previously visited values or states during a scan.

Prefer a different structure when you need items kept in sorted order, efficient
range queries, or predictable worst-case lookup time. Hash-table operations
also rely on a well-distributed hash function and can take O(n) in the worst
case.

## Complexity

Let `n` be the number of entries and `m` the number of buckets.

| Operation | Average | Worst case | Notes |
|---|---:|---:|---|
| Insert / update | O(1) | O(n) | A resize takes O(n), amortized O(1) per insertion |
| Lookup | O(1) | O(n) | Worst case when many keys collide |
| Delete | O(1) | O(n) | Requires finding the key in its bucket |
| Iterate | O(n + m) | O(n + m) | Visits buckets as well as entries |
| Space | O(n + m) | O(n + m) | Includes bucket-array overhead |

These are expected bounds, not guarantees for every input. A poor or adversarial
hash distribution can make operations linear.

## Implementations

- `python/hash_table.py`: generic separate-chaining map and common hash-table
  interview patterns.
- `python/test_hash_table.py`: unit tests using `unittest` (also works with
  pytest).
- `java/HashTable.java`: generic separate-chaining map and matching interview
  patterns.
- `java/HashTableTest.java`: standalone Java test runner; no third-party test
  framework is required.

### Run the tests

From the repository root:

```powershell
python -m unittest discover -s 28_Hash_table\python -v
javac 28_Hash_table\java\HashTable.java 28_Hash_table\java\HashTableTest.java
java -cp 28_Hash_table\java HashTableTest
```

### Minimal use

Python:

```python
from hash_table import HashTable

table = HashTable()
table["language"] = "Python"
print(table.get("language"))  # Python
```

Java:

```java
HashTable<String, Integer> table = new HashTable<>();
table.put("answer", 42);
System.out.println(table.get("answer")); // 42
```

## Problem-solving patterns

- **Complement lookup:** Store values already visited to solve Two Sum in one
  pass.
- **Frequency counting:** Map each item to its occurrence count; useful for
  anagrams and top-k frequency problems.
- **Canonical keys:** Transform equivalent values into the same key, such as a
  sorted string for grouping anagrams.
- **Set membership:** Use a set for deduplication and expected O(1)
  membership. Starting a consecutive run only when its predecessor is absent
  makes Longest Consecutive Sequence O(n) expected time.
- **Mapping constraints:** For one-to-one mappings, track both directions so
  two inputs cannot map to the same output.

## LeetCode practice

### Easy

- [1. Two Sum](https://leetcode.com/problems/two-sum/) — complement lookup.
- [217. Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) — set membership.
- [242. Valid Anagram](https://leetcode.com/problems/valid-anagram/) — frequency counts.
- [383. Ransom Note](https://leetcode.com/problems/ransom-note/) — available character counts.
- [387. First Unique Character in a String](https://leetcode.com/problems/first-unique-character-in-a-string/) — count, then scan.

### Medium

- [49. Group Anagrams](https://leetcode.com/problems/group-anagrams/) — canonical keys.
- [128. Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) — set membership and sequence starts.
- [169. Majority Element](https://leetcode.com/problems/majority-element/) — frequency counting.
- [202. Happy Number](https://leetcode.com/problems/happy-number/) — detect repeated states.
- [205. Isomorphic Strings](https://leetcode.com/problems/isomorphic-strings/) — bijective mapping.
- [347. Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) — frequency map and heap.
- [349. Intersection of Two Arrays](https://leetcode.com/problems/intersection-of-two-arrays/) — set intersection.

### Hard

- [41. First Missing Positive](https://leetcode.com/problems/first-missing-positive/) — indexing and in-place placement.
- [460. LFU Cache](https://leetcode.com/problems/lfu-cache/) — maps plus frequency buckets.

## Suggested learning sequence

1. Explain hashing, collisions, equality, and load factor in your own words.
2. Trace `put`, `get`, `remove`, and a resize in the custom map.
3. Solve Two Sum, Valid Anagram, and Contains Duplicate.
4. Practice grouping and state tracking with Group Anagrams and Happy Number.
5. Finish with Longest Consecutive Sequence, Top K Frequent Elements, and a
   cache design problem.

See [PRACTICE_PROBLEMS.md](PRACTICE_PROBLEMS.md) to track attempts and record
edge cases.
