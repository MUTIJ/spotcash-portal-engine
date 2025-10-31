package com.tangazoletu.spotcashPortalEngine.service;


import com.tangazoletu.spotcashPortalEngine.dto.ApiDto;
import com.tangazoletu.spotcashPortalEngine.exceptions.EncryptionException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

@Service
@Slf4j
public class AesEncryptionService {
    @Value("${encryption.key}")
    private String secret;

    private static final String ALGO = "AES"; // Default uses ECB PKCS5Padding
    public String encrypt(String Data) throws EncryptionException {
        try {
            Key key = generateKey(secret);
            Cipher c = Cipher.getInstance(ALGO);
            c.init(Cipher.ENCRYPT_MODE, key);
            byte[] encVal = c.doFinal(Data.getBytes());
            return Base64.getEncoder().encodeToString(encVal);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException
                 | IllegalBlockSizeException | BadPaddingException | InvalidKeyException e) {
            log.error("ERROR OCCURRED DURING ENCRYPTION :: {}", e.getMessage());
            throw new EncryptionException(e.getMessage(), e);
        }
    }

    public String encrypt(String Data, String encryptionKey) throws EncryptionException {
        try {
            Key key = generateKey(encryptionKey);
            Cipher c = Cipher.getInstance(ALGO);
            c.init(Cipher.ENCRYPT_MODE, key);
            byte[] encVal = c.doFinal(Data.getBytes());
            return Base64.getEncoder().encodeToString(encVal);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException
                 | IllegalBlockSizeException | BadPaddingException | InvalidKeyException e) {
            log.error("ERROR OCCURRED DURING ENCRYPTION :: {}", e.getMessage());
            throw new EncryptionException(e.getMessage(), e);
        }
    }

    public String decrypt(String strToDecrypt, String encryptionKey) throws EncryptionException {
        try {
            Key key = generateKey(encryptionKey);
            Cipher cipher = Cipher.getInstance(ALGO);
            cipher.init(Cipher.DECRYPT_MODE, key);
            return new String(cipher.doFinal(Base64.getDecoder().decode(strToDecrypt.replace("\n", ""))));
        } catch (NoSuchAlgorithmException | NoSuchPaddingException | IllegalBlockSizeException | BadPaddingException |
                 InvalidKeyException e) {
            log.error("ERROR OCCURRED DURING DECRYPTION :: {}", e.getMessage());
            throw new EncryptionException(e.getMessage(), e);
        }
    }

    public String decrypt(String strToDecrypt) throws EncryptionException {
        try {
            Key key = generateKey(secret);
            Cipher cipher = Cipher.getInstance(ALGO);
            cipher.init(Cipher.DECRYPT_MODE, key);
            return new String(cipher.doFinal(Base64.getDecoder().decode(strToDecrypt.replace("\n", ""))));
        } catch (NoSuchAlgorithmException | NoSuchPaddingException | IllegalBlockSizeException | BadPaddingException |
                 InvalidKeyException e) {
            log.error("ERROR OCCURRED DURING DECRYPTION :: {}", e.getMessage());
            throw new EncryptionException(e.getMessage(), e);
        }
    }

    public boolean isRequestValid(ApiDto encryptedRequest){
        String encryptedData = encryptedRequest.getPayload();
        return encryptedData != null && !encryptedData.isEmpty();
    }

    private Key generateKey(String secret) {
        return new SecretKeySpec(secret.getBytes(), ALGO);
    }
}
