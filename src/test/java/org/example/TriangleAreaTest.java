package org.example;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class TriangleAreaTest {


    @Test
    public void testRightTriangle() {
        assertEquals(TriangleArea.calculate(5, 12, 13), 30.0, 0.001);
    }


    @Test
    public void testEquilateralTriangle() {
        assertEquals(TriangleArea.calculate(6, 6, 6), 15.588, 0.001);
    }


    @Test
    public void testScaleneTriangle() {
        assertEquals(TriangleArea.calculate(7, 8, 9), 26.8328, 0.0001);
    }


    @Test
    public void testIsoscelesTriangle() {
        assertEquals(TriangleArea.calculate(5, 5, 8), 12.0, 0.001);
    }


    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNegativeSide() {
        TriangleArea.calculate(-3, 4, 5);
    }


    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testZeroSide() {
        TriangleArea.calculate(0, 7, 8);
    }


    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testImpossibleTriangle() {
        TriangleArea.calculate(2, 2, 5);
    }


    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testAnotherImpossibleTriangle() {
        TriangleArea.calculate(1, 2, 10);
    }
}