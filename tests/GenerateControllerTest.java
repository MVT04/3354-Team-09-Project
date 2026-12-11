import static org.junit.Assert.*;

import org.junit.Test;
import team09.p3.GenerateController;

/** UC-01 A2: asking again gives another password, shown with a strength rating. */
public class GenerateControllerTest {

    @Test
    public void t4_generatingAgainGivesADifferentPassword() {
        GenerateController gc = new GenerateController();
        gc.asksForPassword();
        String first = gc.getText();
        gc.asksForPassword();
        String second = gc.getText();
        assertNotNull(first);
        assertNotEquals(first, second);
    }

    @Test
    public void t5_everyGeneratedPasswordHasAStrengthRating() {
        GenerateController gc = new GenerateController();
        for (int i = 0; i < 100; i++) {
            gc.asksForPassword();
            String rating = gc.getStrength();
            assertTrue("rating was: " + rating, rating.matches("strength score ([1-9][0-9]?|100)%"));
        }
    }
}
