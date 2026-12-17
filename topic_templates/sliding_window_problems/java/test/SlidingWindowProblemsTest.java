import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SlidingWindowProblemsTest {

    @Test
    void maximumSumUsesFixedWindow() {
        assertEquals(9L, SlidingWindowProblems.maxSumSubarrayOfSizeK(
            new int[]{2, 1, 5, 1, 3, 2}, 3
        ));
    }

    @Test
    void maximumSumHandlesNegativeValuesAndFullWindow() {
        assertEquals(-2L, SlidingWindowProblems.maxSumSubarrayOfSizeK(
            new int[]{-5, -2, -8}, 1
        ));
        assertEquals(6L, SlidingWindowProblems.maxSumSubarrayOfSizeK(
            new int[]{1, 2, 3}, 3
        ));
    }

    @Test
    void maximumSumRejectsInvalidWindowSize() {
        assertThrows(IllegalArgumentException.class,
            () -> SlidingWindowProblems.maxSumSubarrayOfSizeK(new int[]{1, 2}, 0));
        assertThrows(IllegalArgumentException.class,
            () -> SlidingWindowProblems.maxSumSubarrayOfSizeK(new int[]{1, 2}, 3));
    }

    @Test
    void longestUniqueSubstringHandlesRepeatsAndEmptyInput() {
        assertEquals(3, SlidingWindowProblems.longestUniqueSubstring("abcabcbb"));
        assertEquals(1, SlidingWindowProblems.longestUniqueSubstring("bbbbb"));
        assertEquals(0, SlidingWindowProblems.longestUniqueSubstring(""));
    }

    @Test
    void minimumSubarrayLengthFindsShortestQualifyingWindow() {
        assertEquals(2, SlidingWindowProblems.minSubarrayLength(
            7, new int[]{2, 3, 1, 2, 4, 3}
        ));
        assertEquals(1, SlidingWindowProblems.minSubarrayLength(
            4, new int[]{1, 4, 4}
        ));
        assertEquals(0, SlidingWindowProblems.minSubarrayLength(
            11, new int[]{1, 1, 1, 1}
        ));
    }

    @Test
    void minimumSubarrayLengthHandlesZerosAndRejectsNegativeValues() {
        assertEquals(3, SlidingWindowProblems.minSubarrayLength(
            3, new int[]{0, 2, 0, 1}
        ));
        assertThrows(IllegalArgumentException.class,
            () -> SlidingWindowProblems.minSubarrayLength(2, new int[]{1, -1, 2}));
    }

    @Test
    void minimumSubarrayLengthRejectsNonPositiveTarget() {
        assertThrows(IllegalArgumentException.class,
            () -> SlidingWindowProblems.minSubarrayLength(0, new int[]{1, 2}));
    }
}
