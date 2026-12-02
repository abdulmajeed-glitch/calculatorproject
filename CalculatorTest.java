
import calculator.Calculator;
import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorTest {

    Calculator calc = new Calculator();

    @Test
    public void testAdd() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    public void testAddNegative() {
        assertEquals(0, calc.add(-2, 2));
    }

    @Test
    public void testSubtract() {
        assertEquals(3, calc.subtract(5, 2));
    }

    @Test
    public void testMultiply() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    public void testDivide() {
        assertEquals(2, calc.divide(10, 5));
    }

    @Test
    public void testDivideByOne() {
        assertEquals(7, calc.divide(7, 1));
    }
}