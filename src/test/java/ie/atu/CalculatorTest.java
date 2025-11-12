package ie.atu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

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



}
