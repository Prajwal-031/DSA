"""Basic bit operations for non-negative signed 32-bit integers."""

MAX_VALUE = (1 << 31) - 1
MAX_BIT_POSITION = 30


def _validate_value(value: int) -> None:
    if not isinstance(value, int) or value < 0 or value > MAX_VALUE:
        raise ValueError(f"value must be between 0 and {MAX_VALUE}")


def _validate_position(position: int) -> None:
    if not isinstance(position, int) or position < 0 or position > MAX_BIT_POSITION:
        raise ValueError(f"position must be between 0 and {MAX_BIT_POSITION}")


def has_bit(value: int, position: int) -> bool:
    """Return whether the bit at the zero-based position is set."""
    _validate_value(value)
    _validate_position(position)
    return (value & (1 << position)) != 0


def set_bit(value: int, position: int) -> int:
    """Return value with the bit at the zero-based position set."""
    _validate_value(value)
    _validate_position(position)
    return value | (1 << position)


def clear_bit(value: int, position: int) -> int:
    """Return value with the bit at the zero-based position cleared."""
    _validate_value(value)
    _validate_position(position)
    return value & ~(1 << position)


def toggle_bit(value: int, position: int) -> int:
    """Return value with the bit at the zero-based position inverted."""
    _validate_value(value)
    _validate_position(position)
    return value ^ (1 << position)


def count_set_bits(value: int) -> int:
    """Count set bits by repeatedly clearing the lowest set bit."""
    _validate_value(value)
    count = 0
    while value:
        value &= value - 1
        count += 1
    return count


def is_power_of_two(value: int) -> bool:
    """Return whether value is a positive power of two."""
    _validate_value(value)
    return value > 0 and (value & (value - 1)) == 0
