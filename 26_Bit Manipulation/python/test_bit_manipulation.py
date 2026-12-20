import pytest

from bit_manipulation import (
    MAX_VALUE,
    clear_bit,
    count_set_bits,
    has_bit,
    is_power_of_two,
    set_bit,
    toggle_bit,
)


def test_checks_bits_at_low_and_high_positions():
    assert has_bit(10, 1)
    assert not has_bit(10, 0)
    assert has_bit(MAX_VALUE, 30)


def test_sets_clears_and_toggles_bits():
    assert set_bit(8, 1) == 10
    assert set_bit(10, 1) == 10
    assert clear_bit(10, 1) == 8
    assert clear_bit(8, 1) == 8
    assert toggle_bit(10, 1) == 8
    assert toggle_bit(8, 1) == 10


def test_counts_set_bits_in_zero_and_nonzero_values():
    assert count_set_bits(0) == 0
    assert count_set_bits(10) == 2
    assert count_set_bits(MAX_VALUE) == 31


def test_detects_only_positive_powers_of_two():
    assert not is_power_of_two(0)
    assert is_power_of_two(1)
    assert is_power_of_two(1 << 30)
    assert not is_power_of_two(10)


@pytest.mark.parametrize("value", [-1, MAX_VALUE + 1])
def test_rejects_values_outside_supported_range(value):
    with pytest.raises(ValueError):
        count_set_bits(value)


@pytest.mark.parametrize("position", [-1, 31])
def test_rejects_positions_outside_supported_range(position):
    with pytest.raises(ValueError):
        has_bit(0, position)
