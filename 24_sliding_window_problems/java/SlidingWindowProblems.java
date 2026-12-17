import java.util.HashMap;
import java.util.Map;

/**
 * Fixed- and variable-size sliding-window algorithms.
 */
public final class SlidingWindowProblems {

    private SlidingWindowProblems() {
    }

    public static long maxSumSubarrayOfSizeK(int[] values, int k) {
        if (k < 1 || k > values.length) {
            throw new IllegalArgumentException("k must be between 1 and the array length");
        }

        long windowSum = 0;
        for (int index = 0; index < k; index++) {
            windowSum += values[index];
        }
        long bestSum = windowSum;

        for (int right = k; right < values.length; right++) {
            windowSum += (long) values[right] - values[right - k];
            bestSum = Math.max(bestSum, windowSum);
        }
        return bestSum;
    }

    public static int longestUniqueSubstring(String text) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0;
        int longest = 0;

        for (int right = 0; right < text.length(); right++) {
            char character = text.charAt(right);
            Integer previous = lastSeen.put(character, right);
            if (previous != null && previous >= left) {
                left = previous + 1;
            }
            longest = Math.max(longest, right - left + 1);
        }
        return longest;
    }

    public static int minSubarrayLength(int target, int[] values) {
        if (target <= 0) {
            throw new IllegalArgumentException("target must be positive");
        }
        for (int value : values) {
            if (value < 0) {
                throw new IllegalArgumentException("values must be non-negative");
            }
        }

        int left = 0;
        long windowSum = 0;
        int shortest = values.length + 1;

        for (int right = 0; right < values.length; right++) {
            windowSum += values[right];
            while (windowSum >= target) {
                shortest = Math.min(shortest, right - left + 1);
                windowSum -= values[left];
                left++;
            }
        }
        return shortest > values.length ? 0 : shortest;
    }

    public static void main(String[] args) {
        System.out.println(
            "Maximum sum for window size 3: "
                + maxSumSubarrayOfSizeK(new int[]{2, 1, 5, 1, 3, 2}, 3)
        );
        System.out.println(
            "Longest unique substring: " + longestUniqueSubstring("abcabcbb")
        );
        System.out.println(
            "Minimum qualifying length: "
                + minSubarrayLength(7, new int[]{2, 3, 1, 2, 4, 3})
        );
    }
}
