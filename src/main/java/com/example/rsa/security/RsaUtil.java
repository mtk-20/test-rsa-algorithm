package com.example.rsa.security;

import javax.crypto.Cipher;
import java.security.*;
import java.util.Base64;

public class RsaUtil {

    private static final String ALGORITHM = "RSA";

    public static KeyPair getKeyPair() throws NoSuchAlgorithmException {
        KeyPairGenerator key = KeyPairGenerator.getInstance(ALGORITHM);
        key.initialize(1024);
        return key.generateKeyPair();
    }

    public static String encrypt(String data, PublicKey publicKey) throws Exception {
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        byte[] bytes = cipher.doFinal(data.getBytes());
        return Base64.getEncoder().encodeToString(bytes);
    }

    public static String decrypt(String data, PrivateKey privateKey) throws  Exception {
        byte[] bytes =  Base64.getDecoder().decode(data);
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] newBytes = cipher.doFinal(bytes);
        return new String(newBytes);
    }

}
