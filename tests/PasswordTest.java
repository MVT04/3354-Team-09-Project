import static org.junit.Assert.*;

import org.junit.Test;
import team09.p3.Password;

/** UC-01 step 4: the generated password fits the restrictions (fixed values, see P3 section 3.3). */
public class PasswordTest {

    // Generation is random, so one lucky password proves little. Check many.
    private static final int SAMPLES = 2000;

    @Test
    public void t1_lengthIsBetween8And16() {
        Password p = new Password();
        for (int i = 0; i < SAMPLES; i++) {
            int length = p.produceCandidate().length();
            assertTrue("length was " + length, length >= 8 && length <= 16);
        }
    }

    @Test
    public void t2_hasOneOfEachCharacterType() {
        Password p = new Password();
        for (int i = 0; i < SAMPLES; i++) {
            String s = p.produceCandidate();
            assertTrue("no uppercase: " + s, s.matches(".*[A-Z].*"));
            assertTrue("no lowercase: " + s, s.matches(".*[a-z].*"));
            assertTrue("no digit: " + s, s.matches(".*[0-9].*"));
            assertTrue("no special: " + s, s.matches(".*[!@#$%^&*()].*"));
        }
    }

    @Test
    public void t3_usesOnlyAllowedCharacters() {
        Password p = new Password();
        for (int i = 0; i < SAMPLES; i++) {
            String s = p.produceCandidate();
            assertTrue("bad character in: " + s, s.matches("[A-Za-z0-9!@#$%^&*()]+"));
        }
    }
}
