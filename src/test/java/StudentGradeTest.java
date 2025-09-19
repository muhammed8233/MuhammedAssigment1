import junit.framework.TestCase;

public class StudentGradeTest extends TestCase {
    StudentGrade grade = new StudentGrade();

    public void testAverage() {
        grade.Average(56);
        assertEquals("C", grade.Average(56));
    }
}