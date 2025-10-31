package com.tangazoletu.spotcashPortalEngine.config.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.tangazoletu.spotcashPortalEngine.entity.SpUser;
import com.tangazoletu.spotcashPortalEngine.enums.JwtClaims;
import com.tangazoletu.spotcashPortalEngine.exceptions.EncryptionException;
import com.tangazoletu.spotcashPortalEngine.service.AesEncryptionService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import javax.servlet.http.HttpServletRequest;
import java.security.SecureRandom;
import java.util.Date;
import java.util.Map;

@Component
@Slf4j
@RequiredArgsConstructor
public class JwtUtil {
    @Value("${jwt.tokenExpiration}")
    private String JWT_TOKEN_EXPIRATION;

    @Value("${jwt.refreshTokenExpiration}")
    private String JWT_REFRESH_TOKEN_EXPIRATION;

    @Value("${jwt.signingKey}")
    private String SIGNING_KEY;

    private JWTVerifier jwtVerifier = null;

    private final AesEncryptionService encryptionService;
    private final UserDetailsService userDetailsService;

    public boolean hasAuthorizationBearer(HttpServletRequest request) {
        String header = request.getHeader("Authorization");

        return !ObjectUtils.isEmpty(header) && header.startsWith("Bearer");
    }

    public String getJwtToken(HttpServletRequest request) {
        return request.getHeader("Authorization").split(" ")[1].trim();
    }

    public String generateToken(SpUser apiUser) {
        try {
            String encryptedUsername = encryptionService.encrypt(apiUser.getUsername());
            String encryptedClientId = encryptionService.encrypt(apiUser.getClient().getClientId().toString());
            String encryptedAgentId = encryptionService.encrypt(apiUser.getAgentId().toString());
            String encryptedUserId = encryptionService.encrypt(apiUser.getId().toString());
            String encryptedDynamicKey = encryptionService.encrypt(generateRandomKey(16));
//            String encryptedOrganization = encryptionService.encrypt(apiUser.getClient().getClientName());
            String encryptedOrganization = apiUser.getClient().getClientName();

            return JWT.create()
                    .withIssuer("SPOTCASH_PORTAL_ENGINE")
                    .withSubject(encryptedUsername)
                    .withIssuedAt(new Date())
                    .withExpiresAt(new Date(System.currentTimeMillis() + Long.parseLong(JWT_TOKEN_EXPIRATION)))
                    .withClaim(JwtClaims.CLIENT_ID.name(), encryptedClientId)
                    .withClaim(JwtClaims.AGENT_ID.name(), encryptedAgentId)
                    .withClaim(JwtClaims.USER_ID.name(), encryptedUserId)
                    .withClaim(JwtClaims.DATA_KEY.name(), encryptedDynamicKey)
                    .withClaim(JwtClaims.ORGANIZATION.name(), encryptedOrganization)
                    .sign(Algorithm.HMAC256(SIGNING_KEY));
        }
        catch (JWTCreationException exception){
            log.info("Invalid Signing configuration / Couldn't convert Claims. Error :: {}", exception.getMessage());
            throw new JWTCreationException(exception.getMessage(), exception);
        }
        catch (EncryptionException e) { throw new JWTCreationException(e.getMessage(), e);}
    }

    public String generateToken(SpUser apiUser, String encryptedDynamicKey) {
        try {
            String encryptedUsername = encryptionService.encrypt(apiUser.getUsername());
            String encryptedClientId = encryptionService.encrypt(apiUser.getClient().getClientId().toString());
            String encryptedAgentId = encryptionService.encrypt(apiUser.getAgentId().toString());
            String encryptedUserId = encryptionService.encrypt(apiUser.getId().toString());
            String encryptedOrganization = apiUser.getClient().getClientName();

            return JWT.create()
                    .withIssuer("SPOTCASH_PORTAL_ENGINE")
                    .withSubject(encryptedUsername)
                    .withIssuedAt(new Date())
                    .withExpiresAt(new Date(System.currentTimeMillis() + Long.parseLong(JWT_TOKEN_EXPIRATION)))
                    .withClaim(JwtClaims.CLIENT_ID.name(), encryptedClientId)
                    .withClaim(JwtClaims.AGENT_ID.name(), encryptedAgentId)
                    .withClaim(JwtClaims.USER_ID.name(), encryptedUserId)
                    .withClaim(JwtClaims.DATA_KEY.name(), encryptedDynamicKey)
                    .withClaim(JwtClaims.ORGANIZATION.name(), encryptedOrganization)
                    .sign(Algorithm.HMAC256(SIGNING_KEY));
        }
        catch (JWTCreationException exception){
            log.info("Invalid Signing configuration / Couldn't convert Claims. Error :: {}", exception.getMessage());
            throw new JWTCreationException(exception.getMessage(), exception);
        }
        catch (EncryptionException e) { throw new JWTCreationException(e.getMessage(), e);}
    }

    public String generateRefreshToken(SpUser apiUser, String encryptedDynamicKey) {
        try {
            String encryptedUsername = encryptionService.encrypt(apiUser.getUsername());
            String encryptedOrganization = apiUser.getClient().getClientName();

            return JWT.create()
                    .withIssuer("SPOTCASH_PORTAL_ENGINE")
                    .withSubject(encryptedUsername)
                    .withIssuedAt(new Date())
                    .withExpiresAt(new Date(System.currentTimeMillis() + Long.parseLong(JWT_REFRESH_TOKEN_EXPIRATION)))
                    .withClaim(JwtClaims.DATA_KEY.name(), encryptedDynamicKey)
                    .withClaim(JwtClaims.ORGANIZATION.name(), encryptedOrganization)
                    .sign(Algorithm.HMAC256(SIGNING_KEY));
        }
        catch (JWTCreationException exception){
            log.info("Invalid Signing configuration / Couldn't convert Claims. Error :: {}", exception.getMessage());
            throw new JWTCreationException(exception.getMessage(), exception);
        }
        catch (EncryptionException e) { throw new JWTCreationException(e.getMessage(), e);}
    }

    public DecodedJWT decodeJwt(String token){
        DecodedJWT decodedJWT;
        try {decodedJWT = getJwtVerifier().verify(token);}
        catch (JWTVerificationException exception){
            log.error("JWT TOKEN FOR API USER:{}, IS INVALID :: {}", JWT.decode(token).getSubject(), exception.getMessage());
            throw new JWTVerificationException(exception.getMessage(), exception);
        }

        return decodedJWT;
    }

    private JWTVerifier getJwtVerifier() {
        Algorithm algorithm = Algorithm.HMAC256(SIGNING_KEY);
        if(jwtVerifier == null){
            jwtVerifier = JWT.require(algorithm)
                    // specify any specific claim validations
                    .withIssuer("SPOTCASH_PORTAL_ENGINE")
                    // reusable verifier instance
                    .build();
        }
        return jwtVerifier;
    }

    public boolean validateToken(String token){
        try { getJwtVerifier().verify(token); return true; }
        catch (JWTVerificationException exception){
            log.error("JWT TOKEN FOR API USER:{}, IS INVALID :: {}", JWT.decode(token).getSubject(), exception.getMessage());
        }
        catch (Exception e) { log.error("Error Occurred During Encryption :: {}", e.getMessage()); }
        return false;
    }

    public Map<String, Claim> getClaims(String token){
        return decodeJwt(token).getClaims();
    }

    @SneakyThrows
    public String getDynamicEncryptionKey(String token){
        String encryptedDynamicKey = decodeJwt(token).getClaim(JwtClaims.DATA_KEY.name()).asString();
        return encryptionService.decrypt(encryptedDynamicKey);
    }

    @SneakyThrows
    public String getEncryptedDynamicEncryptionKey(String token){
        return decodeJwt(token).getClaim(JwtClaims.DATA_KEY.name()).asString(); //NB: the key is encrypted
    }

    @SneakyThrows
    public String getSubject(String token) {
        return encryptionService.decrypt(decodeJwt(token).getSubject());
    }

    @SneakyThrows
    public String getOrg(String token) {
        return encryptionService.decrypt(String.valueOf(decodeJwt(token).getClaim(JwtClaims.ORGANIZATION.name())));
    }

    private String generateRandomKey(int length) {
        final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789_"; //!@#$%^&*()_+[]{}|;:,.<>?
        SecureRandom random = new SecureRandom();
        StringBuilder key = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int randomIndex = random.nextInt(CHARACTERS.length());
            char randomChar = CHARACTERS.charAt(randomIndex);
            key.append(randomChar);
        }

        return key.toString();
    }

    public SecurityUser getUserDetails(String token) {
        String org = String.valueOf(decodeJwt(token).getClaim(JwtClaims.ORGANIZATION.name()));
        String username = getSubject(token);
        String combined = username+"__:__"+org;
        return (SecurityUser) userDetailsService.loadUserByUsername(combined);
    }

}
