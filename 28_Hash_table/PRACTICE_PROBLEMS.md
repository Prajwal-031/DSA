# Hash Table Practice Problems

Record your approach, complexity, and any edge cases after solving each
problem. The examples below are a suggested progression; the list is not
exhaustive.

## Easy

- [ ] [1. Two Sum](https://leetcode.com/problems/two-sum/) — complement lookup; duplicate values.
- [ ] [217. Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) — set membership; empty input.
- [ ] [242. Valid Anagram](https://leetcode.com/problems/valid-anagram/) — frequency counts; different lengths.
- [ ] [383. Ransom Note](https://leetcode.com/problems/ransom-note/) — limited character counts.
- [ ] [387. First Unique Character in a String](https://leetcode.com/problems/first-unique-character-in-a-string/) — count then scan.

## Medium

- [ ] [49. Group Anagrams](https://leetcode.com/problems/group-anagrams/) — canonical keys; empty strings and duplicates.
- [ ] [128. Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) — only expand from sequence starts.
- [ ] [169. Majority Element](https://leetcode.com/problems/majority-element/) — count or compare with Boyer-Moore.
- [ ] [202. Happy Number](https://leetcode.com/problems/happy-number/) — repeated-state detection.
- [ ] [205. Isomorphic Strings](https://leetcode.com/problems/isomorphic-strings/) — enforce a bijection.
- [ ] [347. Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) — frequency map and bounded heap.
- [ ] [349. Intersection of Two Arrays](https://leetcode.com/problems/intersection-of-two-arrays/) — unique output via sets.
- [ ] [380. Insert Delete GetRandom O(1)](https://leetcode.com/problems/insert-delete-getrandom-o1/) — array plus value-to-index map.

## Hard

- [ ] [41. First Missing Positive](https://leetcode.com/problems/first-missing-positive/) — expected O(n) time and constant extra space.
- [ ] [146. LRU Cache](https://leetcode.com/problems/lru-cache/) — map plus doubly linked list.
- [ ] [460. LFU Cache](https://leetcode.com/problems/lfu-cache/) — key map, frequency map, and eviction order.

## Notes

For each completed problem, capture:

- The key or state stored in the table.
- Why equivalent items produce the same key, if applicable.
- Expected and worst-case time and space.
- Empty input, duplicates, collisions, and boundary values considered.

## Reusable patterns

- **Complement lookup:** Check whether the required counterpart has already
  been seen before inserting the current value.
- **Frequency map:** Increment counts in one pass, then query or rank counts.
- **Canonical key:** Normalize each value before grouping equivalent values.
- **State set:** Add each visited state; a repeated state indicates a cycle.
- **Two-way mapping:** Track forward and reverse mappings to enforce a
  one-to-one relationship.
