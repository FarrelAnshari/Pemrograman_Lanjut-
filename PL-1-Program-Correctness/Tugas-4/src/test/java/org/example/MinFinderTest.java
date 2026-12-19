package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit test JUnit 5 untuk fungsi MinFinder.findMin(a, b, c).
 */
class MinFinderTest {

    @Test
    void testFindMinPositiveNumbers() {
        // Skenario 1: input a = 1, b = 2, c = 3 -> nilai minimum adalah 1
        assertEquals(1, MinFinder.findMin(1, 2, 3));
    }

    @Test
    void testFindMinNegativeNumbers() {
        // Skenario 2: input a = -1, b = -2, c = -3 -> nilai minimum adalah -3
        assertEquals(-3, MinFinder.findMin(-1, -2, -3));
    }

    @Test
    void testFindMinWithDuplicatesAndZero() {
        // Skenario 3: input a = 0, b = 0, c = 1 -> nilai minimum adalah 0
        assertEquals(0, MinFinder.findMin(0, 0, 1));
    }
}
