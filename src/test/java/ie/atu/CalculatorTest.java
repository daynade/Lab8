package ie.atu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {
    Calculator calc;

    @BeforeEach
    public void setup()
    {
        calc = new Calculator();
    }

    @Test
    public void testAdd_Successs()
    {
        assertEquals(20, calc.add(16, 4));
    }

    @Test
    public void testSubtract_Successs()
    {
        assertEquals(7, calc.subtract(10,3));
    }

}
