//import static org.junit.Assert.*;

import java.nio.file.Files;
import java.nio.file.Path;
//import org.junit.*;
import team09.p3.Authentication;

/** FR-01 (unlock with valid login information), QR-01 and QR-02. */
public class AuthenticationTest {

    private static final String MASTER = "Correct-Horse-12";

    @Before
    public void createVault() throws Exception {
        // Safety: refuse to run against someone's real saved master password.
        Assume.assumeTrue("run with: mvn test",
                System.getProperty("user.home").endsWith("test-home"));
        Authentication.createMasterPassword(MASTER);
    }

    @Test
    public void t8_correctMasterPasswordIsAccepted() throws Exception {
        assertTrue(Authentication.verify(MASTER));
    }

    @Test
    public void t9_wrongMasterPasswordsAreRejected() throws Exception {
        assertFalse(Authentication.verify(""));
        assertFalse(Authentication.verify("Correct-Horse-13"));  // last character differs
        assertFalse(Authentication.verify("correct-horse-12"));  // case differs
        assertFalse(Authentication.verify("Correct-Horse-1"));   // one too short
        assertFalse(Authentication.verify("Correct-Horse-123")); // one too long
    }

    @Test
    public void t10_savedFileDoesNotContainTheMasterPassword() throws Exception {
        Path file = Path.of(System.getProperty("user.home"), ".passmanager", "master.auth");
        assertFalse(Files.readString(file).contains(MASTER));
    }

    @Test
    public void t11_nineteenOfTwentyChecksFinishIn3Seconds() throws Exception {
        int fast = 0;
        for (int i = 0; i < 20; i++) {
            long start = System.nanoTime();
            assertTrue(Authentication.verify(MASTER));
            if (System.nanoTime() - start <= 3_000_000_000L) fast++;
        }
        assertTrue(fast + " of 20 were fast enough", fast >= 19);
    }
}
