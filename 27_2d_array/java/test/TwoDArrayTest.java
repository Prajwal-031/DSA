import java.util.Arrays;
import java.util.Collections;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TwoDArrayTest {

    @Test
    void transposesRectangularAndEmptyMatrices() {
        assertMatrixEquals(
            new int[][]{{1, 4}, {2, 5}, {3, 6}},
            TwoDArray.transpose(new int[][]{{1, 2, 3}, {4, 5, 6}})
        );
        assertMatrixEquals(new int[0][0], TwoDArray.transpose(new int[0][0]));
    }

    @Test
    void rotatesRectangularMatrixClockwise() {
        assertMatrixEquals(
            new int[][]{{4, 1}, {5, 2}, {6, 3}},
            TwoDArray.rotateClockwise(new int[][]{{1, 2, 3}, {4, 5, 6}})
        );
    }

    @Test
    void traversesSpiralsWithoutRepeatingMiddleRowsOrColumns() {
        assertEquals(
            Arrays.asList(1, 2, 3, 6, 9, 8, 7, 4, 5),
            TwoDArray.spiralOrder(new int[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
            })
        );
        assertEquals(
            Arrays.asList(1, 2, 3, 4),
            TwoDArray.spiralOrder(new int[][]{{1, 2, 3, 4}})
        );
        assertEquals(Collections.emptyList(), TwoDArray.spiralOrder(new int[0][0]));
    }

    @Test
    void searchesSortedRowsAndColumns() {
        int[][] matrix = {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}};

        assertTrue(TwoDArray.searchSortedMatrix(matrix, 6));
        assertFalse(TwoDArray.searchSortedMatrix(matrix, 10));
        assertFalse(TwoDArray.searchSortedMatrix(new int[0][0], 1));
    }

    @Test
    void setsZeroesInPlaceIncludingFirstRowAndColumn() {
        int[][] matrix = {{0, 1, 2}, {3, 4, 5}, {6, 0, 8}};

        TwoDArray.setZeroes(matrix);

        assertMatrixEquals(new int[][]{{0, 0, 0}, {0, 0, 5}, {0, 0, 0}}, matrix);
    }

    @Test
    void rejectsRaggedMatrices() {
        assertThrows(
            IllegalArgumentException.class,
            () -> TwoDArray.transpose(new int[][]{{1, 2}, {3}})
        );
        assertThrows(
            IllegalArgumentException.class,
            () -> TwoDArray.setZeroes(new int[][]{{1}, {2, 3}})
        );
    }

    private static void assertMatrixEquals(int[][] expected, int[][] actual) {
        assertEquals(expected.length, actual.length);
        for (int row = 0; row < expected.length; row++) {
            org.junit.jupiter.api.Assertions.assertArrayEquals(expected[row], actual[row]);
        }
    }
}
