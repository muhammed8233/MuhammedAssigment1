import junit.framework.TestCase;

public class NumberCheckerTest extends TestCase {
    NumberChecker check = new NumberChecker();

    public void testCheckNumb() {
        check.CheckNumb(-45);
        assertEquals("-45 is a negative number", check.CheckNumb(-45));
    }
}