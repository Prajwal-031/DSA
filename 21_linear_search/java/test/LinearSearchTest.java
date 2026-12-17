import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LinearSearchTest {

    @Test
    void findsFirstElement() {
        assertEquals(0, LinearSearch.search(new int[]{4, 8, 2}, 4));
    }

    @Test
    void findsMiddleElement() {
        assertEquals(1, LinearSearch.search(new int[]{4, 8, 2}, 8));
    }

    @Test
    void findsLastElement() {
        assertEquals(2, LinearSearch.search(new int[]{4, 8, 2}, 2));
    }

    @Test
    void returnsFirstMatchWhenTargetIsDuplicated() {
        assertEquals(0, LinearSearch.search(new int[]{5, 2, 5, 5}, 5));
    }

    @Test
    void returnsMinusOneWhenTargetIsMissing() {
        assertEquals(-1, LinearSearch.search(new int[]{4, 8, 2}, 7));
    }

    @Test
    void handlesEmptyArray() {
        assertEquals(-1, LinearSearch.search(new int[]{}, 1));
    }

    @Test
    void handlesNegativeValues() {
        assertEquals(1, LinearSearch.search(new int[]{-7, -3, 0}, -3));
    }
}
