package team09.p3;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class BackupController {

    private final VaultController vaultController;
    private final BackupFile backupFile;

    public BackupController(VaultController vaultController) {
        this.vaultController = vaultController;
        this.backupFile = new BackupFile();
    }

    public void restoreBackup(Path backupPath) throws IOException {
        List<PasswordEntry> restoredEntries = backupFile.readBackup(backupPath);

        if (restoredEntries == null) {
            throw new IllegalArgumentException("Restored entries cannot be null");
        }

        vaultController.replaceEntries(restoredEntries);
    }
}