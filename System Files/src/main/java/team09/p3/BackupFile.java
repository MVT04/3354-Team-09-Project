package team09.p3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class BackupFile {

    public List<PasswordEntry> readBackup(Path backupPath) throws IOException {
        if (backupPath == null || !Files.exists(backupPath)) {
            throw new IOException("Backup file does not exist.");
        }

        List<String> lines = Files.readAllLines(backupPath);
        List<PasswordEntry> restoredEntries = new ArrayList<>();

        for (String line : lines) {
            if (line.isBlank()) {
                continue;
            }

            String[] parts = line.split("\t", -1);

            if (parts.length != 3) {
                throw new IOException("Invalid backup file format.");
            }

            restoredEntries.add(
                    new PasswordEntry(parts[0], parts[1], parts[2])
            );
        }

        return restoredEntries;
    }
}