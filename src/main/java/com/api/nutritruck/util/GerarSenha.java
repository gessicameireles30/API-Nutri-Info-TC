package com.api.nutritruck.util;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GerarSenha {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hash = encoder.encode("1234"); // define a senha que você quer usar
        System.out.println("Hash gerado: " + hash);
    }
}
