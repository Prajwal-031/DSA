import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SegmentTreeTest {

    @Test
    void answersFullPartialAndSingleElementRanges() {
        SegmentTree tree = new SegmentTree(new int[]{2, 1, 5, 3});

        assertEquals(11L, tree.rangeSum(0, 3));
        assertEquals(9L, tree.rangeSum(1, 3));
        assertEquals(5L, tree.rangeSum(2, 2));
    }

    @Test
    void pointUpdateChangesRangeSums() {
        SegmentTree tree = new SegmentTree(new int[]{2, 1, 5, 3});

        tree.update(1, 4);

        assertEquals(12L, tree.rangeSum(1, 3));
        assertEquals(14L, tree.rangeSum(0, 3));
    }

    @Test
    void sumsMayExceedIntegerRange() {
        SegmentTree tree = new SegmentTree(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE});

        assertEquals(4294967294L, tree.rangeSum(0, 1));
    }

    @Test
    void handlesEmptyArrayByRejectingOperations() {
        SegmentTree tree = new SegmentTree(new int[]{});

        assertThrows(IllegalArgumentException.class, () -> tree.rangeSum(0, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> tree.update(0, 1));
    }

    @Test
    void rejectsInvalidRangeBounds() {
        SegmentTree tree = new SegmentTree(new int[]{2, 1, 5});

        assertThrows(IllegalArgumentException.class, () -> tree.rangeSum(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> tree.rangeSum(0, 3));
        assertThrows(IllegalArgumentException.class, () -> tree.rangeSum(2, 1));
    }

    @Test
    void rejectsInvalidUpdateIndex() {
        SegmentTree tree = new SegmentTree(new int[]{2, 1, 5});

        assertThrows(IndexOutOfBoundsException.class, () -> tree.update(3, 10));
    }
}
