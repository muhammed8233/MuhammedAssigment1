import junit.framework.TestCase;

public class FindNumberTest extends TestCase {
    FindNumber digit = new FindNumber();

    public void testFindNumbers() {
        digit.largestNumbers(23,54,21);
        assertEquals("54 is the largest number", digit.largestNumbers(23, 54, 21));
    }

    public void testSmallestNumber() {
        digit.smallestNumber(34,23,65);
        assertEquals("23 is the smallest number", digit.smallestNumber(34,23,65));
    }
}