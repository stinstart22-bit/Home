package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ArithmeticTest {


    @Test
    public void testAddPositiveNumbers() {
        assertEquals(5, Arithmetic.add(2, 3));
    }

    @Test
    public void testAddWithZero() {
        assertEquals(3, Arithmetic.add(3, 0));
        assertEquals(3, Arithmetic.add(0, 3));
    }

    @Test
    public void testAddNegativeNumbers() {
        assertEquals(-5, Arithmetic.add(-2, -3));
        assertEquals(1, Arithmetic.add(-2, 3));
    }


    @Test
    public void testSubtractPositiveNumbers() {
        assertEquals(2, Arithmetic.subtract(5, 3));
    }

    @Test
    public void testSubtractWithZero() {
        assertEquals(5, Arithmetic.subtract(5, 0));
        assertEquals(-5, Arithmetic.subtract(0, 5));
    }

    @Test
    public void testSubtractNegativeNumbers() {
        assertEquals(1, Arithmetic.subtract(-2, -3));
        assertEquals(-5, Arithmetic.subtract(-2, 3));
    }


    @Test
    public void testMultiplyPositiveNumbers() {
        assertEquals(6, Arithmetic.multiply(2, 3));
    }

    @Test
    public void testMultiplyWithZero() {
        assertEquals(0, Arithmetic.multiply(5, 0));
        assertEquals(0, Arithmetic.multiply(0, 5));
    }

    @Test
    public void testMultiplyNegativeNumbers() {
        assertEquals(6, Arithmetic.multiply(-2, -3));
        assertEquals(-6, Arithmetic.multiply(-2, 3));
    }


    @Test
    public void testDividePositiveNumbers() {
        assertEquals(2.0, Arithmetic.divide(6, 3));
        assertEquals(2.5, Arithmetic.divide(5, 2));
    }

    @Test
    public void testDivideWithNegativeNumbers() {
        assertEquals(-2.0, Arithmetic.divide(-6, 3));
        assertEquals(-2.0, Arithmetic.divide(6, -3));
        assertEquals(2.0, Arithmetic.divide(-6, -3));
    }

    @Test
    public void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            Arithmetic.divide(5, 0);
        });
    }
}