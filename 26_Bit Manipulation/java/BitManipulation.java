/**
 * Basic bit operations for non-negative signed 32-bit integers.
 */
public final class BitManipulation {

    private static final int MAX_BIT_POSITION = 30;

    private BitManipulation() {
    }

    /**
     * Returns whether the bit at the zero-based position is set.
     */
    public static boolean hasBit(int value, int position) {
        validateValue(value);
        validatePosition(position);
        return (value & (1 << position)) != 0;
    }

    /**
     * Returns value with the bit at the zero-based position set.
     */
    public static int setBit(int value, int position) {
        validateValue(value);
        validatePosition(position);
        return value | (1 << position);
    }

    /**
     * Returns value with the bit at the zero-based position cleared.
     */
    public static int clearBit(int value, int position) {
        validateValue(value);
        validatePosition(position);
        return value & ~(1 << position);
    }

    /**
     * Returns value with the bit at the zero-based position inverted.
     */
    public static int toggleBit(int value, int position) {
        validateValue(value);
        validatePosition(position);
        return value ^ (1 << position);
    }

    /**
     * Counts set bits by repeatedly clearing the lowest set bit.
     */
    public static int countSetBits(int value) {
        validateValue(value);
        int count = 0;
        while (value != 0) {
            value &= value - 1;
            count++;
        }
        return count;
    }

    /**
     * Returns whether value is a positive power of two.
     */
    public static boolean isPowerOfTwo(int value) {
        validateValue(value);
        return value > 0 && (value & (value - 1)) == 0;
    }

    private static void validateValue(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("value must be non-negative");
        }
    }

    private static void validatePosition(int position) {
        if (position < 0 || position > MAX_BIT_POSITION) {
            throw new IllegalArgumentException(
                    "position must be between 0 and " + MAX_BIT_POSITION);
        }
    }

    public static void main(String[] args) {
        int value = 10;
        System.out.println("Set bits in " + value + ": " + countSetBits(value));
    }
}
