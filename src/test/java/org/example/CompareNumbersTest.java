package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CompareNumbersTest {

    @Test
    public void testCompareFirstGreater() {
        assertEquals("10 больше 7", CompareNumbers.compare(10, 7));
    }

    @Test
    public void testCompareFirstLess() {
        assertEquals("3 меньше 9", CompareNumbers.compare(3, 9));
    }

    @Test
    public void testCompareEqual() {
        assertEquals("15 равно 15", CompareNumbers.compare(15, 15));
    }


    @Test
    public void testIsEqualTrue() {
        assertTrue(CompareNumbers.isEqual(8, 8));
    }

    @Test
    public void testIsEqualFalse() {
        assertFalse(CompareNumbers.isEqual(12, 7));
    }

    @Test
    public void testGetMaxFirstGreater() {
        assertEquals(20, CompareNumbers.getMax(20, 13));
    }

    @Test
    public void testGetMaxSecondGreater() {
        assertEquals(25, CompareNumbers.getMax(18, 25));
    }

    @Test
    public void testGetMaxEqual() {
        assertEquals(30, CompareNumbers.getMax(30, 30));
    }

    @Test
    public void testGetMinFirstLess() {
        assertEquals(7, CompareNumbers.getMin(7, 14));
    }

    @Test
    public void testGetMinSecondLess() {
        assertEquals(11, CompareNumbers.getMin(22, 11));
    }

    @Test
    public void testGetMinEqual() {
        assertEquals(40, CompareNumbers.getMin(40, 40));
    }
}