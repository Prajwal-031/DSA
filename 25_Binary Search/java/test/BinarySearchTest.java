import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BinarySearchTest {

    @Test
    void findsFirstElement() {
        assertEquals(0, BinarySearch.search(new int[]{-8, -2, 0, 5, 11}, -8));
    }

    @Test
    void findsMiddleElement() {
        assertEquals(2, BinarySearch.search(new int[]{-8, -2, 0, 5, 11}, 0));
    }

    @Test
    void findsLastElement() {
        assertEquals(4, BinarySearch.search(new int[]{-8, -2, 0, 5, 11}, 11));
    }

    @Test
    void returnsAMatchingIndexWhenTargetIsDuplicated() {
        int index = BinarySearch.search(new int[]{1, 3, 3, 3, 8}, 3);
        assertTrue(index >= 1 && index <= 3);
    }

    @Test
    void returnsMinusOneWhenTargetIsMissing() {
        assertEquals(-1, BinarySearch.search(new int[]{-8, -2, 0, 5, 11}, 4));
    }

    @Test
    void returnsMinusOneWhenTargetIsOutsideValues() {
        int[] values = {-8, -2, 0, 5, 11};
        assertEquals(-1, BinarySearch.search(values, -10));
        assertEquals(-1, BinarySearch.search(values, 12));
    }

    @Test
    void handlesEmptyAndSingleElementArrays() {
        assertEquals(-1, BinarySearch.search(new int[]{}, 1));
        assertEquals(0, BinarySearch.search(new int[]{7}, 7));
        assertEquals(-1, BinarySearch.search(new int[]{7}, 3));
    }
}
