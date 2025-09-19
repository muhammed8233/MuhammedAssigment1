import junit.framework.TestCase;

public class CalculatorTest extends TestCase {
    Calculator number = new Calculator();

    public void testCalculator() {
        number.calculator(2, '*', 7);
        assertEquals(14, number.calculator(2, '*', 7));
    }
}