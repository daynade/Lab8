package ie.atu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {
    Calculator calc;

    @BeforeEach
    public void setup()
    {
        calc = new Calculator(); //creates a new instance before every test
    }

    @Test
    public void testAdd_Successs()
    {
        assertEquals(20, calc.add(16, 4)); //test that adding 16 and 4 gives the result 20
    }

    @Test
    public void testSubtract_Successs()
    {
        assertEquals(7, calc.subtract(10,3)); //test that subtracting 3 from 10 gives the result 7
    }

    @Test
    public void testMultiply_Successs()
    {
        assertEquals(21, calc.multiply(7,3)); //test that muliplying 7 by 3 givest he result 21
    }

    @Test
    public void testDivide_Successs()
    {
        assertEquals(4, calc.divide(16,4)); //test that dividing 16 by 4 gives the result 4
    }

    @Test
    public void testAdd_Fail()
    {
        //test that adding a number to Integer.MAX_VALUE throws an ArithmeticException
        Exception ex = assertThrows(ArithmeticException.class, () -> calc.add(Integer.MAX_VALUE, 1));
        assertEquals("Number cannot be greater than or equal to Integer.MAX_VALUE", ex.getMessage());
    }

    @Test
    public void testSubtract_Fail()
    {
        //test that subtracting a number from Integer.MIN_VALUE throws an ArithmeticException
        Exception ex = assertThrows(ArithmeticException.class, () -> calc.subtract(Integer.MIN_VALUE, 1));
        assertEquals("Number cannot be less than or equal to Integer.MIN_VALUE", ex.getMessage());
    }

    @Test
    public void testMultiply_Fail()
    {
        //test that multiplying an integer greater than 1 by Integer.MAX_VALUE throws an ArithmeticException
        Exception ex = assertThrows(ArithmeticException.class, () -> calc.multiply(Integer.MAX_VALUE, 2));
        assertEquals("Number cannot be greater than or equal to Integer.MAX_VALUE", ex.getMessage());
    }

    @Test
    public void testDivide_Fail()
    {
        //test that dividing 0 by Integer.MAX_VALUE throws an ArithmeticException
        Exception ex = assertThrows(ArithmeticException.class, () -> calc.divide(Integer.MAX_VALUE, 0));
        assertEquals("Number cannot divide by 0", ex.getMessage());
    }
}
