import java.util.Arrays;

/**
 * Common two-pointer algorithms for arrays and strings.
 */
public final class TwoPointerMethod {

    private TwoPointerMethod() {
    }

    public static int[] twoSumSorted(int[] values, int target) {
        int left = 0;
        int right = values.length - 1;

        while (left < right) {
            long currentSum = (long) values[left] + values[right];
            if (currentSum == target) {
                return new int[]{left, right};
            }
            if (currentSum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[0];
    }

    public static void reverseInPlace(int[] values) {
        int left = 0;
        int right = values.length - 1;
        while (left < right) {
            int current = values[left];
            values[left] = values[right];
            values[right] = current;
            left++;
            right--;
        }
    }

    public static boolean isPalindrome(String text) {
        int left = 0;
        int right = text.length() - 1;

        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(text.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(text.charAt(right))) {
                right--;
            }
            if (Character.toLowerCase(text.charAt(left))
                != Character.toLowerCase(text.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static long maxContainerArea(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        long bestArea = 0;

        while (left < right) {
            long width = right - left;
            bestArea = Math.max(
                bestArea,
                width * Math.min(heights[left], heights[right])
            );
            if (heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }
        }
        return bestArea;
    }

    public static int removeDuplicatesSorted(int[] values) {
        if (values.length == 0) {
            return 0;
        }

        int write = 1;
        for (int read = 1; read < values.length; read++) {
            if (values[read] != values[write - 1]) {
                values[write] = values[read];
                write++;
            }
        }
        return write;
    }

    public static void main(String[] args) {
        int[] sorted = {2, 7, 11, 15};
        System.out.println("Two Sum indices: " + Arrays.toString(twoSumSorted(sorted, 9)));

        int[] values = {1, 2, 3, 4};
        reverseInPlace(values);
        System.out.println("Reversed: " + Arrays.toString(values));
        System.out.println("Is palindrome: " + isPalindrome("A man, a plan, a canal: Panama"));
    }
}
