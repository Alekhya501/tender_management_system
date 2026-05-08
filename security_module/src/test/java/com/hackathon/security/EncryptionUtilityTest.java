package com.hackathon.security;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EncryptionUtilityTest {
    @Test void testEncryptDecrypt() throws Exception {
        String original = "1000.0";
        String encrypted = EncryptionUtility.encrypt(original);
        String decrypted = EncryptionUtility.decrypt(encrypted);
        assertEquals(original, decrypted);
    }
}
