package team09.p3;

import javax.crypto.NoSuchPaddingException;
import java.io.IOException;
import java.nio.file.Path;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

public class BackupController {

    private final VaultController vaultController;
    private final BackupFile backupFile;

    public BackupController(VaultController vaultController) {
        this.vaultController = vaultController;
        this.backupFile = new BackupFile();
    }

    public void saveBackup() throws NoSuchPaddingException, IOException, NoSuchAlgorithmException, InvalidKeyException {
        backupFile.saveBackup(vaultController.getEntries());
    }

    public void restoreBackup(Path backupPath) throws IOException, InvalidAlgorithmParameterException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        List<PasswordEntry> restoredEntries = backupFile.   readBackup(backupPath);

        if (restoredEntries == null) {
            throw new IllegalArgumentException("Restored entries cannot be null");
        }

        vaultController.replaceEntries(restoredEntries);
    }
}
