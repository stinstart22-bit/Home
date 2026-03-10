package org.example;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class CompareNumbersTest {


    @Test
    public void testCompareFirstGreater() {
        assertEquals(CompareNumbers.compare(15, 7), "15 больше 7");
    }

    @Test
    public void testCompareFirstLess() {
        assertEquals(CompareNumbers.compare(4, 11), "4 меньше 11");
    }

    @Test
    public void testCompareEqual() {
        assertEquals(CompareNumbers.compare(23, 23), "23 равно 23");
    }

    @Test
    public void testCompareWithNegativeNumbers() {
        assertEquals(CompareNumbers.compare(-5, -2), "-5 меньше -2");
        assertEquals(CompareNumbers.compare(-1, -8), "-1 больше -8");
        assertEquals(CompareNumbers.compare(-3, -3), "-3 равно -3");
    }

    @Test
    public void testIsEqualTrue() {
        assertTrue(CompareNumbers.isEqual(42, 42));
        assertTrue(CompareNumbers.isEqual(-7, -7));
        assertTrue(CompareNumbers.isEqual(0, 0));
    }

    @Test
    public void testIsEqualFalse() {
        assertFalse(CompareNumbers.isEqual(15, 8));
        assertFalse(CompareNumbers.isEqual(-3, 3));
        assertFalse(CompareNumbers.isEqual(10, -10));
    }


    @Test
    public void testGetMaxFirstGreater() {
        assertEquals(CompareNumbers.getMax(25, 13), 25);
    }

    @Test
    public void testGetMaxSecondGreater() {
        assertEquals(CompareNumbers.getMax(18, 31), 31);
    }

    @Test
    public void testGetMaxEqual() {
        assertEquals(CompareNumbers.getMax(50, 50), 50);
    }

    @Test
    public void testGetMaxWithNegative() {
        assertEquals(CompareNumbers.getMax(-5, -2), -2);  // -2 больше чем -5
        assertEquals(CompareNumbers.getMax(-10, 3), 3);   // 3 больше чем -10
    }


    @Test
    public void testGetMinFirstLess() {
        assertEquals(CompareNumbers.getMin(12, 27), 12);
    }

    @Test
    public void testGetMinSecondLess() {
        assertEquals(CompareNumbers.getMin(35, 19), 19);
    }

    @Test
    public void testGetMinEqual() {
        assertEquals(CompareNumbers.getMin(44, 44), 44);
    }

    @Test
    public void testGetMinWithNegative() {
        assertEquals(CompareNumbers.getMin(-5, -2), -5);   // -5 меньше чем -2
        assertEquals(CompareNumbers.getMin(-8, 4), -8);    // -8 меньше чем 4
        assertEquals(CompareNumbers.getMin(0, -3), -3);    // -3 меньше чем 0
    }


    @Test
    public void testCompareWithZero() {
        assertEquals(CompareNumbers.compare(0, 7), "0 меньше 7");
        assertEquals(CompareNumbers.compare(5, 0), "5 больше 0");
        assertEquals(CompareNumbers.compare(0, 0), "0 равно 0");
    }

    @Test
    public void testMaxMinWithZero() {
        assertEquals(CompareNumbers.getMax(0, -15), 0);
        assertEquals(CompareNumbers.getMin(0, -15), -15);
        assertEquals(CompareNumbers.getMax(0, 8), 8);
        assertEquals(CompareNumbers.getMin(0, 8), 0);
    }
}