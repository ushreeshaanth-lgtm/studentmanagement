import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class studentmanagementtest {

    @Test
    public void testPassResult() {
        assertEquals("PASS",studentmanagement.getStudentResult(75));
    }

    @Test
    public void testFailResult() {
        assertEquals("FAIL",studentmanagement.getStudentResult(35));
    }

    @Test
    public void testMinimumPassMark() {
        assertEquals("PASS",studentmanagement.getStudentResult(50));
    }
}