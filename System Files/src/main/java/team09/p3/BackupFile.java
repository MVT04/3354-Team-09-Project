package team09.p3;

import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

public class BackupFile {

    public void saveBackup(List<PasswordEntry> entries) throws IOException, InvalidKeyException, NoSuchPaddingException, NoSuchAlgorithmException {
        // creates a string that stores the information of
        String backupString = "";
        for(PasswordEntry entry: entries){
            backupString += entry.getSite() + "\t" + entry.getUsername() + "\t" + entry.getPassword() + "\n";
        }

        // generate and save key
        SecretKey secretKey = KeyGenerator.getInstance("AES").generateKey();
        try (FileOutputStream outputStream = new FileOutputStream("myKey.ser");
             ObjectOutputStream oout = new ObjectOutputStream(outputStream)) {
            oout.writeObject(secretKey);
        }

        // encrypt backupString to backup.enc
        FileEncrypterDecrypter fileEncrypterDecrypter
                = new FileEncrypterDecrypter("AES/CBC/PKCS5Padding");
        fileEncrypterDecrypter.encrypt(backupString, "backup.enc");


    }

    public List<PasswordEntry> readBackup(Path backupPath) throws IOException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidAlgorithmParameterException, InvalidKeyException {
        if (backupPath == null || !Files.exists(backupPath)) {
            throw new IOException("Backup file does not exist.");
        }

        FileEncrypterDecrypter fileEncrypterDecrypter
                = new FileEncrypterDecrypter("AES/CBC/PKCS5Padding");
        String backupString = fileEncrypterDecrypter.decrypt("backup.enc");
        String[] lines = backupString.split("\n", -1);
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
