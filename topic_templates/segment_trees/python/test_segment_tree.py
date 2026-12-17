import pytest

from segment_tree import SegmentTree


def test_range_sum_full_and_partial_ranges():
    tree = SegmentTree([2, 1, 5, 3])

    assert tree.range_sum(0, 3) == 11
    assert tree.range_sum(1, 3) == 9
    assert tree.range_sum(2, 2) == 5


def test_point_update_changes_range_sums():
    tree = SegmentTree([2, 1, 5, 3])

    tree.update(1, 4)

    assert tree.range_sum(1, 3) == 12
    assert tree.range_sum(0, 3) == 14


def test_range_sum_handles_negative_values():
    tree = SegmentTree([-4, 6, -2])

    assert tree.range_sum(0, 2) == 0
    assert tree.range_sum(1, 2) == 4


def test_update_can_replace_a_value_with_zero():
    tree = SegmentTree([7])

    tree.update(0, 0)

    assert tree.range_sum(0, 0) == 0


def test_empty_tree_rejects_queries_and_updates():
    tree = SegmentTree([])

    with pytest.raises(IndexError):
        tree.range_sum(0, 0)
    with pytest.raises(IndexError):
        tree.update(0, 1)


@pytest.mark.parametrize(
    ("left", "right"),
    [(-1, 0), (0, 3), (2, 1)],
)
def test_range_sum_rejects_invalid_bounds(left: int, right: int):
    tree = SegmentTree([2, 1, 5])

    with pytest.raises(IndexError):
        tree.range_sum(left, right)


def test_update_rejects_invalid_index():
    tree = SegmentTree([2, 1, 5])

    with pytest.raises(IndexError):
        tree.update(3, 10)
