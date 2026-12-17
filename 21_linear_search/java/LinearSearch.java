/**
 * Sequentially searches an integer array for the first occurrence of a target.
 */
public final class LinearSearch {

    private LinearSearch() {
    }

    /**
     * Returns the first index containing {@code target}, or {@code -1} if absent.
     */
    public static int search(int[] values, int target) {
        for (int index = 0; index < values.length; index++) {
            if (values[index] == target) {
                return index;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] values = {4, 8, 2};
        int target = 8;
        System.out.println("Index of " + target + ": " + search(values, target));
    }
}
