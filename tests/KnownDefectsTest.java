//import static org.junit.Assert.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.NoSuchElementException;
//import org.junit.*;

/** Tests that fail today because of a defect listed in P3 section 4.7. */
public class KnownDefectsTest {

    private final InputStream realIn = System.in;
    private final PrintStream realOut = System.out;

    @After
    public void restore() {
        System.setIn(realIn);
        System.setOut(realOut);
    }

    /** UC-01 A3: cancelling ends the use case and says no password was kept. Defect D1. */
    @Test
    public void t7_cancelKeepsNoPassword() {
        ByteArrayOutputStream screen = new ByteArrayOutputStream();
        System.setIn(new ByteArrayInputStream("cancel\n".getBytes()));
        System.setOut(new PrintStream(screen));
        GenerateController gc = null;
        try {
            gc = new GenerateController();
        } catch (NoSuchElementException e) {
            fail("cancel was treated as a rejection: it asked again");
        }
        assertNull(gc.getText());
        assertTrue(screen.toString().toLowerCase().contains("no password"));
    }
}
