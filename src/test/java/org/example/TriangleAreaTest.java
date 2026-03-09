package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TriangleAreaTest {

    @Test
    public void testRightTriangle() {
        assertEquals(6.0, TriangleArea.calculate(3, 4, 5), 0.001);
    }

    @Test
    public void testEquilateralTriangle() {
        assertEquals(10.825, TriangleArea.calculate(5, 5, 5), 0.001);
    }

    @Test
    public void testAnotherTriangle() {
        assertEquals(24.0, TriangleArea.calculate(6, 8, 10), 0.001);
    }

    @Test
    public void testNegativeSides() {
        assertThrows(IllegalArgumentException.class, () -> {
            TriangleArea.calculate(-1, 2, 3);
        });
    }

    @Test
    public void testZeroSide() {
        assertThrows(IllegalArgumentException.class, () -> {
            TriangleArea.calculate(0, 4, 5);
        });
    }

    @Test
    public void testImpossibleTriangle() {
        assertThrows(IllegalArgumentException.class, () -> {
            TriangleArea.calculate(1, 1, 3);
        });
    }
}