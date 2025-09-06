package com.example.InventoryManagementSystem.config;
import java.util.Base64;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
public class JWTSecretGenerator {  public static void main(String[] args) throws Exception {
    KeyGenerator keyGen = KeyGenerator.getInstance("HmacSHA256");
    keyGen.init(256); // Use at least 256 bits
    SecretKey secretKey = keyGen.generateKey();
    String encodedKey = Base64.getEncoder().encodeToString(secretKey.getEncoded());
    System.out.println("Generated JWT Secret: " + encodedKey);
}
}
