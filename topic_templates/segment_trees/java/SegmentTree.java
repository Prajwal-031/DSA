/**
 * Segment tree supporting point updates and inclusive range-sum queries.
 */
public final class SegmentTree {

    private final int size;
    private final long[] tree;

    public SegmentTree(int[] values) {
        this.size = values.length;
        this.tree = new long[4 * size];
        if (size > 0) {
            build(1, 0, size - 1, values);
        }
    }

    public long rangeSum(int left, int right) {
        if (left < 0 || left > right || right >= size) {
            throw new IllegalArgumentException(
                "range must satisfy 0 <= left <= right < size"
            );
        }
        return rangeSum(1, 0, size - 1, left, right);
    }

    public void update(int index, int value) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index must be within the segment tree");
        }
        update(1, 0, size - 1, index, value);
    }

    public static void main(String[] args) {
        SegmentTree tree = new SegmentTree(new int[]{2, 1, 5, 3});
        System.out.println("Sum [1, 3]: " + tree.rangeSum(1, 3));
        tree.update(1, 4);
        System.out.println("After update, sum [1, 3]: " + tree.rangeSum(1, 3));
    }

    private void build(int node, int start, int end, int[] values) {
        if (start == end) {
            tree[node] = values[start];
            return;
        }

        int middle = start + (end - start) / 2;
        build(node * 2, start, middle, values);
        build(node * 2 + 1, middle + 1, end, values);
        tree[node] = tree[node * 2] + tree[node * 2 + 1];
    }

    private long rangeSum(
        int node, int start, int end, int queryLeft, int queryRight
    ) {
        if (queryLeft <= start && end <= queryRight) {
            return tree[node];
        }

        int middle = start + (end - start) / 2;
        long total = 0;
        if (queryLeft <= middle) {
            total += rangeSum(node * 2, start, middle, queryLeft, queryRight);
        }
        if (queryRight > middle) {
            total += rangeSum(node * 2 + 1, middle + 1, end, queryLeft, queryRight);
        }
        return total;
    }

    private void update(int node, int start, int end, int index, int value) {
        if (start == end) {
            tree[node] = value;
            return;
        }

        int middle = start + (end - start) / 2;
        if (index <= middle) {
            update(node * 2, start, middle, index, value);
        } else {
            update(node * 2 + 1, middle + 1, end, index, value);
        }
        tree[node] = tree[node * 2] + tree[node * 2 + 1];
    }
}
