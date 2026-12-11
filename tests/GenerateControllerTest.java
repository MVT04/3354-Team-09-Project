//import static org.junit.Assert.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
//import org.junit.*;

/** UC-01 steps 4-6 and alternate flow A2, run by typing scripted answers. */
public class GenerateControllerTest {

    private final InputStream realIn = System.in;
    private final PrintStream realOut = System.out;
    private final ByteArrayOutputStream screen = new ByteArrayOutputStream();

    @After
    public void restore() {
        System.setIn(realIn);
        System.setOut(realOut);
    }

    private GenerateController run(String answers) {
        System.setIn(new ByteArrayInputStream(answers.getBytes()));
        System.setOut(new PrintStream(screen));
        return new GenerateController();
    }

    /** The passwords shown: each is printed on the line just before the question. */
    private List<String> passwordsShown() {
        String[] lines = screen.toString().split("\\R");
        List<String> shown = new ArrayList<>();
        for (int i = 1; i < lines.length; i++) {
            if (lines[i].startsWith("Do you like")) shown.add(lines[i - 1]);
        }
        return shown;
    }

    @Test
    public void t4_rejectingShowsAnotherPasswordAndKeepsTheLastOne() {
        GenerateController gc = run("no\nyes\n");
        List<String> shown = passwordsShown();
        assertEquals(2, shown.size());
        assertNotEquals(shown.get(0), shown.get(1));
        assertEquals(shown.get(1), gc.getText());
    }

    @Test
    public void t5_everyPasswordIsShownWithAStrengthRating() {
        run("no\nyes\n");
        long ratings = screen.toString().lines()
                .filter(l -> l.matches("Strength Rating: ([1-9][0-9]?|100)%")).count();
        assertEquals(2, ratings);
    }

    @Test
    public void t6_acceptingKeepsTheShownPasswordAndConfirms() {
        GenerateController gc = run("yes\n");
        assertEquals(1, passwordsShown().size());
        assertEquals(passwordsShown().get(0), gc.getText());
        assertTrue(screen.toString().contains("Confirmation"));
    }
}
