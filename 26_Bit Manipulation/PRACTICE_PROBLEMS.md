# Bit Manipulation Practice Problems

Problems are grouped by difficulty and ordered from basic bit tests to
problems that combine multiple bitwise patterns.

## Easy

- [191. Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) - count set bits; the lowest-set-bit trick runs once per set bit.
- [231. Power of Two](https://leetcode.com/problems/power-of-two/) - use the one-set-bit property.
- [136. Single Number](https://leetcode.com/problems/single-number/) - XOR cancels pairs of equal values.
- [190. Reverse Bits](https://leetcode.com/problems/reverse-bits/) - extract and place bits across a fixed-width value.
- [268. Missing Number](https://leetcode.com/problems/missing-number/) - use XOR to cancel matching indices and values.

## Medium

- [338. Counting Bits](https://leetcode.com/problems/counting-bits/) - build each answer from a smaller number by removing its lowest set bit.
- [201. Bitwise AND of Numbers Range](https://leetcode.com/problems/bitwise-and-of-numbers-range/) - find the common high-order prefix.
- [260. Single Number III](https://leetcode.com/problems/single-number-iii/) - partition values by a differing bit to separate two unique values.
- [137. Single Number II](https://leetcode.com/problems/single-number-ii/) - track bit counts modulo three.

## Hard

- [421. Maximum XOR of Two Numbers in an Array](https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/) - greedily build a maximum XOR value from high bits to low bits.

## Patterns and edge cases

- Use `1 << position` to create a mask, then combine it with `&`, `|`, or `^`.
- XOR is associative and commutative, and `x ^ x == 0`, which makes it useful for finding unmatched values.
- `value & (value - 1)` clears the lowest set bit. It also distinguishes positive powers of two from other positive values.
- Check how a problem defines integer width and signed values before shifting or inverting bits.
- Test zero, one, repeated values, and the highest allowed bit position.
