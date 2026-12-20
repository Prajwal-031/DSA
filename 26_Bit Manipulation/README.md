# Bit Manipulation

Bit manipulation uses Boolean operations on an integer's binary representation.
It can express compact checks and updates without converting a number to a
binary string.

## Core operations

For a non-negative integer `value` and bit position `position`:

| Goal | Expression | Example with bit 1 |
|---|---|---|
| Check whether a bit is set | `value & (1 << position)` | `10 & 2` is nonzero |
| Set a bit | `value | (1 << position)` | `8 | 2` is `10` |
| Clear a bit | `value & ~(1 << position)` | `10 & ~2` is `8` |
| Toggle a bit | `value ^ (1 << position)` | `10 ^ 2` is `8` |

`&` keeps bits set in both operands, `|` keeps bits set in either operand,
`^` keeps bits that differ, and `~` inverts bits. Left shift `<<` moves a
single set bit into the desired position. The expression
`value & (value - 1)` clears the lowest set bit; repeating it counts the
set bits in O(k), where `k` is the number of set bits.

## Behavior and constraints

- Values must be non-negative signed 32-bit integers.
- Bit positions are zero-based and must be from 0 through 30.
- Invalid values or positions raise `ValueError` in Python and
  `IllegalArgumentException` in Java.
- A positive value is a power of two exactly when it has one set bit:
  `value > 0 and (value & (value - 1)) == 0`.

## Implementations and tests

- Python: [bit_manipulation.py](python/bit_manipulation.py)
- Python tests: [test_bit_manipulation.py](python/test_bit_manipulation.py)
- Java: [BitManipulation.java](java/BitManipulation.java)
- JUnit 5 tests: [BitManipulationTest.java](java/test/BitManipulationTest.java)

Run Python tests from the repository root:

```powershell
python -m pytest ".\26_Bit Manipulation\python\test_bit_manipulation.py" -q
```

Run Java tests from this topic folder:

```powershell
mvn test
```

## Practice problems

See [PRACTICE_PROBLEMS.md](PRACTICE_PROBLEMS.md) for LeetCode problems and
the patterns they practice.

## Study path

1. Write out a small integer in binary and trace each operation above.
2. Implement checking, setting, clearing, and toggling a bit using masks.
3. Use the lowest-set-bit identity to count bits and test powers of two.
4. Try the practice problems, checking zero, repeated values, and boundary
   bit positions as appropriate.
