
package com.studyroom.util;

import java.security.SecureRandom;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordUtil {

    private static final int ITERATIONS = 210000;
    private static final int KEY_LENGTH = 256;
    private static final int SALT_LENGTH = 16;

    private static final String ALGORITHM =
        "PBKDF2WithHmacSHA256";

    private PasswordUtil() {
    }

    public static String hashPassword(String password) {

        byte[] salt = new byte[SALT_LENGTH];

        new SecureRandom().nextBytes(salt);

        byte[] hash = generateHash(password, salt);

        return ITERATIONS + ":"
            + Base64.getEncoder().encodeToString(salt)
            + ":"
            + Base64.getEncoder().encodeToString(hash);
    }

    public static boolean verifyPassword(
            String password, String storedPassword) {

        try {

            String[] parts = storedPassword.split(":");

            if (parts.length != 3) {
                return false;
            }

            int iterations = Integer.parseInt(parts[0]);

            if (iterations <= 0 || iterations > 1000000) {
                return false;
            }

            byte[] salt =
                Base64.getDecoder().decode(parts[1]);

            byte[] originalHash =
                Base64.getDecoder().decode(parts[2]);

            if (salt.length != SALT_LENGTH ||
                    originalHash.length != KEY_LENGTH / 8) {
                return false;
            }

            byte[] newHash =
                generateHash(password, salt, iterations);

            return MessageDigest.isEqual(
                originalHash, newHash
            );

        } catch (Exception e) {

            return false;
        }
    }

    private static byte[] generateHash(
            String password, byte[] salt) {

        return generateHash(password, salt, ITERATIONS);
    }

    private static byte[] generateHash(
            String password, byte[] salt, int iterations) {

        PBEKeySpec spec = new PBEKeySpec(
            password.toCharArray(),
            salt,
            iterations,
            KEY_LENGTH
        );

        try {

            SecretKeyFactory factory =
                SecretKeyFactory.getInstance(ALGORITHM);

            return factory.generateSecret(spec).getEncoded();

        } catch (Exception e) {

            throw new IllegalStateException(
                "Password hashing failed.", e
            );

        } finally {

            spec.clearPassword();
        }
    }
}
