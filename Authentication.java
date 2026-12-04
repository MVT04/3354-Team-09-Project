package com.example.passmanager;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

    public class Authentication {

        private static final Path AUTH_FILE =
                Path.of(System.getProperty("user.home"), ".passmanager", "master.auth");
        private static final int ITERATIONS = 210_000;

        public static boolean vaultExists() {
            return Files.exists(AUTH_FILE);
        }

        // Called by CreateVaultController
        public static void createMasterPassword(String password) throws Exception {
            byte[] salt = new byte[16];
            new SecureRandom().nextBytes(salt);
            byte[] hash = hash(password, salt, ITERATIONS);

            String line = ITERATIONS + ":"
                    + Base64.getEncoder().encodeToString(salt) + ":"
                    + Base64.getEncoder().encodeToString(hash);

            Files.createDirectories(AUTH_FILE.getParent());
            Files.writeString(AUTH_FILE, line);
        }

        // Called by LoginController
        public static boolean verify(String password) throws Exception {
            String[] parts = Files.readString(AUTH_FILE).trim().split(":");
            int iterations = Integer.parseInt(parts[0]);
            byte[] salt = Base64.getDecoder().decode(parts[1]);
            byte[] expected = Base64.getDecoder().decode(parts[2]);

            byte[] actual = hash(password, salt, iterations);
            return MessageDigest.isEqual(expected, actual); // constant-time compare
        }

        private static byte[] hash(String password, byte[] salt, int iterations) throws Exception {
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, iterations, 256);
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec).getEncoded();
        }
    }

