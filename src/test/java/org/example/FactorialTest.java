package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class FactorialTest {
    @Test
    public void testFactorialOfZero(){
        assertEquals(1, Factorial.calculate(0));
    }
@Test
    public void TestFactorialOffOne(){
        assertEquals(1, Factorial.calculate(1));
}
@Test
    public void testFactorialOfThree(){
        assertEquals(6, Factorial.calculate(3));
}
@Test
    public void testFactorialOfFive(){
        assertEquals(120, Factorial.calculate(5));
}
@Test
    public void testFactorialOfTen(){
        assertEquals(3628800, Factorial.calculate(10));
}
    @Test
    public void testFactorialOfNegativeNumber() {
        assertThrows(IllegalArgumentException.class, () -> {
            Factorial.calculate(-3);
        });
    }
}

