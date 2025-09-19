import junit.framework.TestCase;

public class TemperatureTest extends TestCase {
    Temperature temp = new Temperature();
    public void testTemperature() {
        temp.temperature(-3);
        assertEquals("-3 temperature is freezing", temp.temperature(-3));
    }
}