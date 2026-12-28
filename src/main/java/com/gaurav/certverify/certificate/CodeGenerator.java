package com.gaurav.certverify.certificate;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class CodeGenerator {

    private static final String Alphabet = "ABCDEFGHJKLMNOPQRSTUVWYZ23456789";
    private static final int length =10;
    private final SecureRandom random = new SecureRandom();

    public String generateCode(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(Alphabet.charAt(random.nextInt(Alphabet.length())));
        }
        return sb.toString();
    }

}
