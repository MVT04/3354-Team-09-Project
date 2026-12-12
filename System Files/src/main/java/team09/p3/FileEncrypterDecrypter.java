package team09.p3;

import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;
import java.io.*;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;


// Implementation in large thanks to Kevin Wittek
// in "Encrypting and Decrypting Files in Java"

public class FileEncrypterDecrypter {
    SecretKey secretKey;
    Cipher cipher;
    public FileEncrypterDecrypter(String transformation) throws NoSuchPaddingException, NoSuchAlgorithmException {
        // load stored key in myKey.ser
        Key key;
        try (FileInputStream inputStream = new FileInputStream("myKey.ser");
             ObjectInputStream oin = new ObjectInputStream(inputStream)) {
             key = (Key) oin.readObject();
        } catch (ClassNotFoundException | IOException e) {
            throw new RuntimeException(e);
        }

        this.secretKey = (SecretKey) key;
        this.cipher = Cipher.getInstance(transformation);
    }

    void encrypt(String content, String fileName) throws InvalidKeyException {
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] iv = cipher.getIV();

        try (FileOutputStream fileOut = new FileOutputStream(fileName);
             CipherOutputStream cipherOut = new CipherOutputStream(fileOut, cipher)) {
            fileOut.write(iv);
            cipherOut.write(content.getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    String decrypt(String fileName) throws InvalidAlgorithmParameterException, InvalidKeyException {
        String content;

        try (FileInputStream fileIn = new FileInputStream(fileName)) {
            byte[] fileIv = new byte[16];
            fileIn.read(fileIv);
            cipher.init(Cipher.DECRYPT_MODE, secretKey, new IvParameterSpec(fileIv));

            try (
                    CipherInputStream cipherIn = new CipherInputStream(fileIn, cipher);
                    InputStreamReader inputReader = new InputStreamReader(cipherIn);
                    BufferedReader reader = new BufferedReader(inputReader)
            ) {

                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                }
                content = sb.toString();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return content;
    }
}
