package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NumberUtilsTest {

    @Test
    void testIsEven() {
        assertTrue(NumberUtils.isEven(2));
    }

    @Test
    void testIsOdd() {
        assertTrue(NumberUtils.isOdd(3));
    }

    @Test
    void testIsPrime() {
        assertTrue(NumberUtils.isPrime(13));
    }

    @Test
    void testIsDecimal() {
        assertTrue(NumberUtils.isDecimal(3.2));
    }
}
