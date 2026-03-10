package org.example;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class ArithmeticTest {

    @Test
    public void testAddPositiveNumbers() {
        assertEquals(Arithmetic.add(8, 6), 14);      // 8 + 6 = 14
        assertEquals(Arithmetic.add(12, 7), 19);     // 12 + 7 = 19
    }

    @Test
    public void testAddWithZero() {
        assertEquals(Arithmetic.add(15, 0), 15);     // 15 + 0 = 15
        assertEquals(Arithmetic.add(0, 11), 11);     // 0 + 11 = 11
    }

    @Test
    public void testAddNegativeNumbers() {
        assertEquals(Arithmetic.add(-7, -4), -11);   // (-7) + (-4) = -11
        assertEquals(Arithmetic.add(-9, 5), -4);     // (-9) + 5 = -4
        assertEquals(Arithmetic.add(6, -10), -4);    // 6 + (-10) = -4
    }

    @Test
    public void testSubtractPositiveNumbers() {
        assertEquals(Arithmetic.subtract(20, 7), 13);  // 20 - 7 = 13
        assertEquals(Arithmetic.subtract(15, 9), 6);   // 15 - 9 = 6
    }

    @Test
    public void testSubtractWithZero() {
        assertEquals(Arithmetic.subtract(18, 0), 18);  // 18 - 0 = 18
        assertEquals(Arithmetic.subtract(0, 13), -13); // 0 - 13 = -13
    }

    @Test
    public void testSubtractNegativeNumbers() {
        assertEquals(Arithmetic.subtract(-8, -3), -5);   // (-8) - (-3) = -5
        assertEquals(Arithmetic.subtract(-10, 4), -14);  // (-10) - 4 = -14
        assertEquals(Arithmetic.subtract(7, -5), 12);    // 7 - (-5) = 12
    }

    @Test
    public void testMultiplyPositiveNumbers() {
        assertEquals(Arithmetic.multiply(7, 8), 56);    // 7 * 8 = 56
        assertEquals(Arithmetic.multiply(9, 6), 54);    // 9 * 6 = 54
    }

    @Test
    public void testMultiplyWithZero() {
        assertEquals(Arithmetic.multiply(14, 0), 0);    // 14 * 0 = 0
        assertEquals(Arithmetic.multiply(0, 12), 0);    // 0 * 12 = 0
    }

    @Test
    public void testMultiplyNegativeNumbers() {
        assertEquals(Arithmetic.multiply(-6, -7), 42);   // (-6) * (-7) = 42
        assertEquals(Arithmetic.multiply(-8, 5), -40);   // (-8) * 5 = -40
        assertEquals(Arithmetic.multiply(9, -4), -36);   // 9 * (-4) = -36
    }

    @Test
    public void testDividePositiveNumbers() {
        assertEquals(Arithmetic.divide(24, 6), 4.0);    // 24 / 6 = 4
        assertEquals(Arithmetic.divide(21, 4), 5.25);   // 21 / 4 = 5.25
        assertEquals(Arithmetic.divide(30, 8), 3.75);   // 30 / 8 = 3.75
    }

    @Test
    public void testDivideNegativeNumbers() {
        assertEquals(Arithmetic.divide(-28, 7), -4.0);   // (-28) / 7 = -4
        assertEquals(Arithmetic.divide(36, -9), -4.0);   // 36 / (-9) = -4
        assertEquals(Arithmetic.divide(-45, -5), 9.0);   // (-45) / (-5) = 9
    }

    @Test
    public void testDivideWithOne() {
        assertEquals(Arithmetic.divide(17, 1), 17.0);    // 17 / 1 = 17
        assertEquals(Arithmetic.divide(1, 4), 0.25);     // 1 / 4 = 0.25
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testDivideByZero() {
        Arithmetic.divide(25, 0);
    }
}