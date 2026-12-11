import static org.junit.Assert.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.*;
import team09.p3.BackupFile;
import team09.p3.PasswordEntry;

/** UC-03 restore: the vault gets the credentials from a valid backup, and an invalid file is refused. */
public class BackupFileTest {

    private Path file;

    @Before
    public void makeFile() throws IOException {
        file = Files.createTempFile("backup", ".txt");
    }

    @After
    public void deleteFile() throws IOException {
        Files.deleteIfExists(file);
    }

    /** UC-03 postcondition: after restore, the vault contains the credentials from the backup. */
    @Test
    public void t12_validBackupRestoresEveryCredential() throws IOException {
        Files.writeString(file, "netflix.com\tme@email.com\tpass123\ngithub.com\tmyuser\thunter2\n");
        List<PasswordEntry> restored = new BackupFile().readBackup(file);
        assertEquals(2, restored.size());
        assertEquals("netflix.com", restored.get(0).getSite());
        assertEquals("me@email.com", restored.get(0).getUsername());
        assertEquals("pass123", restored.get(0).getPassword());
        assertEquals("github.com", restored.get(1).getSite());
        assertEquals("myuser", restored.get(1).getUsername());
        assertEquals("hunter2", restored.get(1).getPassword());
    }

    /** UC-03 A4: a file that is not a valid backup is refused. */
    @Test(expected = IOException.class)
    public void t13_lineWithMissingFieldIsRefused() throws IOException {
        Files.writeString(file, "netflix.com\tme@email.com\n");
        new BackupFile().readBackup(file);
    }

    /** UC-03 A4: a file that is not a valid backup is refused. */
    @Test(expected = IOException.class)
    public void t14_lineWithExtraFieldIsRefused() throws IOException {
        Files.writeString(file, "netflix.com\tme@email.com\tpass123\textra\n");
        new BackupFile().readBackup(file);
    }

    /** UC-03 A4: a file that does not exist cannot be used as a backup. */
    @Test(expected = IOException.class)
    public void t15_missingFileIsRefused() throws IOException {
        Files.delete(file);
        new BackupFile().readBackup(file);
    }
}
