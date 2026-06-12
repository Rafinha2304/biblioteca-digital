package com.senai.biblioteca.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class SenhaUtil {

    private SenhaUtil() {
    }

    public static String gerarHash(String senha) {
        if (senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("A senha deve ser informada.");
        }

        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(senha.getBytes(StandardCharsets.UTF_8));
            StringBuilder senhaCriptografada = new StringBuilder();

            for (byte b : hash) {
                senhaCriptografada.append(String.format("%02x", b));
            }

            return senhaCriptografada.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Nao foi possivel proteger a senha.", e);
        }
    }
}
