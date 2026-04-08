package com.api.nutritruck.util;

public class cpfValidator {

        public static boolean isValid(String cpf) {

            if (cpf == null) {
                return false;
            }

            // Remove caracteres não numéricos
            cpf = cpf.replaceAll("[^0-9]", "");

            // Deve ter 11 dígitos
            if (cpf.length() != 11) {
                return false;
            }

            // Bloqueia CPFs iguais (11111111111, 00000000000, etc)
            if (cpf.matches("(\\d)\\1{10}")) {
                return false;
            }

            try {
                int soma = 0;
                int peso = 10;

                // Primeiro dígito verificador
                for (int i = 0; i < 9; i++) {
                    soma += (cpf.charAt(i) - '0') * peso--;
                }

                int resto = 11 - (soma % 11);
                char digito1 = (resto == 10 || resto == 11) ? '0' : (char) (resto + '0');

                // Segundo dígito verificador
                soma = 0;
                peso = 11;

                for (int i = 0; i < 10; i++) {
                    soma += (cpf.charAt(i) - '0') * peso--;
                }

                resto = 11 - (soma % 11);
                char digito2 = (resto == 10 || resto == 11) ? '0' : (char) (resto + '0');

                return digito1 == cpf.charAt(9) && digito2 == cpf.charAt(10);

            } catch (Exception e) {
                return false;
            }
        }
    }

