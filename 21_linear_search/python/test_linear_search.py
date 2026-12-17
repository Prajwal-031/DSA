from linear_search import linear_search


def test_finds_first_element():
    assert linear_search([4, 8, 2], 4) == 0


def test_finds_middle_element():
    assert linear_search([4, 8, 2], 8) == 1


def test_finds_last_element():
    assert linear_search([4, 8, 2], 2) == 2


def test_returns_first_match_when_target_is_duplicated():
    assert linear_search([5, 2, 5, 5], 5) == 0


def test_returns_minus_one_when_target_is_missing():
    assert linear_search([4, 8, 2], 7) == -1


def test_handles_empty_sequence():
    assert linear_search([], 1) == -1


def test_handles_negative_values():
    assert linear_search([-7, -3, 0], -3) == 1
