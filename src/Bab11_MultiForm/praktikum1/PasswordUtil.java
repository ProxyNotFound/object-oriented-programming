package Bab11_MultiForm.praktikum1;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public final class PasswordUtil {
    private PasswordUtil() {
    }

    public static String sha256(String password) {
        try {
            byte[] hash = MessageDigest.getInstance("SHA-256")
                    .digest(password.getBytes(StandardCharsets.UTF_8));
            StringBuilder hasil = new StringBuilder(hash.length * 2);
            for (byte nilai : hash) {
                hasil.append(String.format("%02x", nilai & 0xff));
            }
            return hasil.toString();
        } catch (NoSuchAlgorithmException exception) {
            throw new IllegalStateException("Algoritma SHA-256 tidak tersedia.", exception);
        }
    }
}
