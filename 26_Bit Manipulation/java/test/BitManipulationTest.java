import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BitManipulationTest {

    @Test
    void checksBitsAtLowAndHighPositions() {
        assertTrue(BitManipulation.hasBit(10, 1));
        assertFalse(BitManipulation.hasBit(10, 0));
        assertTrue(BitManipulation.hasBit(Integer.MAX_VALUE, 30));
    }

    @Test
    void setsClearsAndTogglesBits() {
        assertEquals(10, BitManipulation.setBit(8, 1));
        assertEquals(10, BitManipulation.setBit(10, 1));
        assertEquals(8, BitManipulation.clearBit(10, 1));
        assertEquals(8, BitManipulation.clearBit(8, 1));
        assertEquals(8, BitManipulation.toggleBit(10, 1));
        assertEquals(10, BitManipulation.toggleBit(8, 1));
    }

    @Test
    void countsSetBitsInZeroAndNonzeroValues() {
        assertEquals(0, BitManipulation.countSetBits(0));
        assertEquals(2, BitManipulation.countSetBits(10));
        assertEquals(31, BitManipulation.countSetBits(Integer.MAX_VALUE));
    }

    @Test
    void detectsOnlyPositivePowersOfTwo() {
        assertFalse(BitManipulation.isPowerOfTwo(0));
        assertTrue(BitManipulation.isPowerOfTwo(1));
        assertTrue(BitManipulation.isPowerOfTwo(1 << 30));
        assertFalse(BitManipulation.isPowerOfTwo(10));
    }

    @Test
    void rejectsNegativeValues() {
        assertThrows(IllegalArgumentException.class,
                () -> BitManipulation.countSetBits(-1));
    }

    @Test
    void rejectsPositionsOutsideSupportedRange() {
        assertThrows(IllegalArgumentException.class,
                () -> BitManipulation.hasBit(0, -1));
        assertThrows(IllegalArgumentException.class,
                () -> BitManipulation.hasBit(0, 31));
    }
}
