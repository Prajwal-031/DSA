from binary_search import binary_search


def test_finds_first_element():
    assert binary_search([-8, -2, 0, 5, 11], -8) == 0


def test_finds_middle_element():
    assert binary_search([-8, -2, 0, 5, 11], 0) == 2


def test_finds_last_element():
    assert binary_search([-8, -2, 0, 5, 11], 11) == 4


def test_returns_a_matching_index_for_duplicates():
    values = [1, 3, 3, 3, 8]
    assert binary_search(values, 3) in (1, 2, 3)


def test_returns_minus_one_when_target_is_between_values():
    assert binary_search([-8, -2, 0, 5, 11], 4) == -1


def test_returns_minus_one_when_target_is_outside_values():
    values = [-8, -2, 0, 5, 11]
    assert binary_search(values, -10) == -1
    assert binary_search(values, 12) == -1


def test_handles_empty_and_single_element_sequences():
    assert binary_search([], 1) == -1
    assert binary_search([7], 7) == 0
    assert binary_search([7], 3) == -1
