import junit.framework.TestCase;

public class LeapYearTest extends TestCase {
    LeapYear year = new LeapYear();
    public void testYears() {
        year.years(2020);
        assertEquals("2020 is a leap year", year.years(2020));
    }
}