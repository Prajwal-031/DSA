/**
 * Binary search over an ascending integer array.
 */
public final class BinarySearch {

    private BinarySearch() {
    }

    /**
     * Returns an index containing {@code target}, or {@code -1} if absent.
     * The array must be sorted in ascending order. If the target occurs more
     * than once, the returned index may be any matching index.
     */
    public static int search(int[] values, int target) {
        int low = 0;
        int high = values.length - 1;

        while (low <= high) {
            int middle = low + (high - low) / 2;
            int value = values[middle];

            if (value == target) {
                return middle;
            }
            if (value < target) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] values = {-8, -2, 0, 5, 11};
        int target = 5;
        System.out.println("Index of " + target + ": " + search(values, target));
    }
}
