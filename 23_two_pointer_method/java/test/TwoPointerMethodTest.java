import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TwoPointerMethodTest {

    @Test
    void twoSumSortedReturnsZeroBasedIndices() {
        assertArrayEquals(
            new int[]{0, 1},
            TwoPointerMethod.twoSumSorted(new int[]{2, 7, 11, 15}, 9)
        );
    }

    @Test
    void twoSumSortedHandlesDuplicateValuesAndNoSolution() {
        assertArrayEquals(
            new int[]{3, 4},
            TwoPointerMethod.twoSumSorted(new int[]{1, 2, 3, 4, 4}, 8)
        );
        assertArrayEquals(new int[0], TwoPointerMethod.twoSumSorted(new int[]{1, 2}, 9));
    }

    @Test
    void reverseInPlaceHandlesOddEvenAndEmptyArrays() {
        int[] values = {1, 2, 3, 4};
        TwoPointerMethod.reverseInPlace(values);
        assertArrayEquals(new int[]{4, 3, 2, 1}, values);

        int[] empty = {};
        TwoPointerMethod.reverseInPlace(empty);
        assertArrayEquals(new int[]{}, empty);
    }

    @Test
    void palindromeIgnoresPunctuationAndCase() {
        assertTrue(TwoPointerMethod.isPalindrome("A man, a plan, a canal: Panama"));
        assertFalse(TwoPointerMethod.isPalindrome("race a car"));
        assertTrue(TwoPointerMethod.isPalindrome("!!!"));
    }

    @Test
    void computesMaximumContainerArea() {
        assertEquals(
            49L,
            TwoPointerMethod.maxContainerArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7})
        );
        assertEquals(0L, TwoPointerMethod.maxContainerArea(new int[]{}));
    }

    @Test
    void removesDuplicatesInPlaceFromSortedInput() {
        int[] values = {0, 0, 1, 1, 2};

        int length = TwoPointerMethod.removeDuplicatesSorted(values);

        assertEquals(3, length);
        assertArrayEquals(new int[]{0, 1, 2}, new int[]{values[0], values[1], values[2]});
    }

    @Test
    void removesDuplicatesFromEmptyInput() {
        assertEquals(0, TwoPointerMethod.removeDuplicatesSorted(new int[]{}));
    }
}
