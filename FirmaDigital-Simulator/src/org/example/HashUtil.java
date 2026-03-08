package org.example;

import java.security.MessageDigest;

public class HashUtil {

    // Método estático para no tener que instanciar la clase
    public static String hash(String mensaje) {
        try {
            // Usamos SHA-256 (más seguro que MD5)
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            // Convertimos el mensaje a bytes y aplicamos el HASH
            byte[] hashBytes = digest.digest(mensaje.getBytes());

            // Convertimos bytes a formato hexadecimal legible (String)
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();

        } catch (Exception e) {
            throw new RuntimeException("Error al generar Hash", e);
        }
    }
}