package com.tangazoletu.spotcashPortalEngine.config.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
public class CustomPasswordEncoder implements PasswordEncoder {

    @Override
    public String encode(CharSequence rawPassword) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            md.update(String.valueOf(rawPassword).getBytes());
            byte[] byteData = md.digest();
            //convert the byte to hex format method 1
            StringBuilder sb = new StringBuilder();
            for (byte byteDatum : byteData) {
                sb.append(Integer.toString((byteDatum & 0xff) + 0x100, 16).substring(1));
            }

            return sb.toString();
        }
        catch (NoSuchAlgorithmException ex) {
            log.info("ERROR CREATING HASHED PASSWORD :: " + ex);
            throw new IllegalStateException("ERROR CREATING HASHED PASSWORD :: " + ex);
        }
    }

    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        String hashedPassword = encode(rawPassword);

        //log.info("RAW HASHED PASSWORD: " + hashedPassword);
        //log.info("STORED HASHED PASSWORD: " + encodedPassword);
        return hashedPassword.equals(encodedPassword.trim());
    }

}
