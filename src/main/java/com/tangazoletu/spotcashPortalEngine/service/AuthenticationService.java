package com.tangazoletu.spotcashPortalEngine.service;

import com.google.gson.Gson;
import com.tangazoletu.spotcashPortalEngine.config.security.JwtUtil;
import com.tangazoletu.spotcashPortalEngine.config.security.SecurityUser;
import com.tangazoletu.spotcashPortalEngine.dto.*;
import com.tangazoletu.spotcashPortalEngine.entity.SpUser;
import com.tangazoletu.spotcashPortalEngine.enums.ApiResponseCode;
import com.tangazoletu.spotcashPortalEngine.exceptions.EncryptionException;
import com.tangazoletu.spotcashPortalEngine.repo.CrudService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthenticationService {
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final CrudService crudService;
    private final MailService mailService;
    private final AesEncryptionService encryptionService;
    private final SharedFunctions sharedFunctions;

    public AuthResponse authenticate(
            AuthRequest authRequest,
            HttpServletRequest servletRequest,
            HttpServletResponse httpServletResponse){
        AuthResponse response = AuthResponse.builder()
                .responseCode(ApiResponseCode.FAIL).responseMessage("Authentication Failed")
                .build();

        try{
            String user = authRequest.getUsername();
            String organization = authRequest.getOrganization();
            String password = authRequest.getPassword();

            String username = String.format("%s__:__%s", user, organization);

            UsernamePasswordAuthenticationToken userAuthentication = new UsernamePasswordAuthenticationToken(username, password);

            Authentication authentication = authManager.authenticate(userAuthentication);
            SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();

            SpUser spUser = securityUser.getApiUser();

            String accessToken = jwtUtil.generateToken(spUser);
            String encryptedDynamicKey =  jwtUtil.getEncryptedDynamicEncryptionKey(accessToken);
            String refreshToken =  jwtUtil.generateRefreshToken(spUser, encryptedDynamicKey);

            response.setToken(accessToken);
            response.setRefreshToken(refreshToken);
            response.setResponseCode(ApiResponseCode.SUCCESS);
            response.setResponseMessage("Authenticated");
        }
        catch (UsernameNotFoundException | BadCredentialsException e){
            //Handles invalid credentials(Wrong phone number or user is inTrash or wrong password)
            //BadCredentialsException occurs when the password is invalid
            log.error("BadCredentialsException :: {}", e.getMessage());
            httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setResponseCode(ApiResponseCode.FAIL);
            response.setResponseMessage("Invalid Username or Password!");
        }
        catch(DisabledException e){
            //User is deactivated
            httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            log.error("DisabledException :: {}", e.getMessage());
            response.setResponseCode(ApiResponseCode.FAIL);
            response.setResponseMessage("Your API Credentials have been deactivated!.");
        }
        catch (Exception e){
            log.error("ERROR OCCURRED DURING LOGIN AUTHENTICATION :: {}" ,e.getMessage());
            e.printStackTrace();
            httpServletResponse.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.setResponseCode(ApiResponseCode.FAIL);
            response.setResponseMessage("Sorry, an authentication Error has occurred! Please Try again later");
        }

        return response;
    }

    public AuthResponse generateRefreshToken(
            HttpServletRequest servletRequest,
            HttpServletResponse servletResponse){
        AuthResponse response = AuthResponse.builder()
                .responseCode(ApiResponseCode.FAIL).responseMessage("Failed to generate a new token")
                .build();

        try{
            //Validate the token
            if (jwtUtil.hasAuthorizationBearer(servletRequest)) {
                String refreshToken = jwtUtil.getJwtToken(servletRequest);

                if (jwtUtil.validateToken(refreshToken)) {
                    //Generate new Access and refresh Token
                    SpUser spUser = jwtUtil.getUserDetails(refreshToken).getApiUser();
                    String encryptedDataKey = jwtUtil.getEncryptedDynamicEncryptionKey(refreshToken);
                    String newAccessToken =  jwtUtil.generateToken(spUser, encryptedDataKey);
                    String newRefreshToken =  jwtUtil.generateRefreshToken(spUser, encryptedDataKey);

                    response.setToken(newAccessToken);
                    response.setRefreshToken(newRefreshToken);
                    response.setResponseCode(ApiResponseCode.SUCCESS);
                    response.setResponseMessage(ApiResponseCode.SUCCESS.name());
                }
                else{
                    servletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.setResponseMessage("Invalid Token!");
                }
            }
            else{
                servletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setResponseMessage("Full authorisation is required!");
            }
        }
        catch (Exception e){
            log.error("ERROR OCCURRED ON REFRESH TOKEN GENERATION :: {}" ,e.getMessage());
            e.printStackTrace();
            servletResponse.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.setResponseCode(ApiResponseCode.FAIL);
            response.setResponseMessage("Failed to generate a new token");
        }

        return response;
    }

    public ApiResponse recoverPassword(
            String encryptedPayload,
            HttpServletRequest servletRequest,
            HttpServletResponse servletResponse) {
        ApiResponse response = ApiResponse.builder()
                .responseCode(ApiResponseCode.FAIL)
                .responseMessage("Failed to process password recovery request")
                .build();

        try{
            //Decrypt the payload
            String decryptedJson = encryptionService.decrypt(encryptedPayload);
            PasswordRecovery request = new Gson().fromJson(decryptedJson, PasswordRecovery.class);

            log.info("RECEIVED PASSWORD RECOVERY REQUEST: {}", new Gson().toJson(request));

            String query = "INSERT INTO SP_PASSWORD_RECOVERY_LOGS (USERID,EXPIRYDATE,ISACTIVE,TOKEN,ORGANIZATION_ID)" +
                    "VALUES(:userId, :expiryDate, '1' , :token, :organizationId)";

            crudService.executeNativeQuery(query, new HashMap<String, Object>() {{
                put("userId", request.getUserId());
                put("expiryDate", request.getExpiryDate());
                put("token", request.getToken());
                put("organizationId", request.getOrganizationId());
            }});

            String emailBody = String.format("Dear %s,<br /><br />We received a request for password change for your SpotCash organization %s and email " +
                            "%s <br /><br />Click this <a href=\"%s\">link</a> to set your new password. <br /><br />The link will be active for 24 hours." +
                            "<br /><br />Best regards,<br />The SpotCash team.<br />",
                    request.getFirstName(), request.getClientName(), request.getRecoveryEmail(), request.getBaseUrl());
            mailService.sendMail(request.getRecoveryEmail(), "Password Recovery", emailBody);
            response.setResponseCode(ApiResponseCode.SUCCESS);
            response.setResponseMessage(ApiResponseCode.SUCCESS.name());
        }
        catch(Exception e){
            log.error("PASSWORD RECOVERY FAILED. ERROR: {}",e.getMessage());
            e.printStackTrace();
        }

        return response;
    }

    public ApiResponse resetPassword(
            String encryptedPayload,
            HttpServletRequest servletRequest,
            HttpServletResponse servletResponse) {
        ApiResponse response = ApiResponse.builder()
                .responseCode(ApiResponseCode.FAIL)
                .responseMessage("Failed to process reset password request")
                .build();

        try{
            //Decrypt the payload
            String decryptedJson = encryptionService.decrypt(encryptedPayload);
            ResetPassword request = new Gson().fromJson(decryptedJson, ResetPassword.class);

            String query = "SELECT USERID FROM SP_PASSWORD_RECOVERY_LOGS WHERE TOKEN = :token";

            List<BigInteger> userId = crudService.fetchWithNativeQuery(query, new HashMap<String, Object>(){{
                put("token", request.getToken());
            }},0,1);

            if(!ObjectUtils.isEmpty(userId)){
                List<QueryDto> queries = new ArrayList<>();
                queries.add(QueryDto.builder()
                        .query("update SP_USERS SET PASSWORD = :hashedPassword,LAST_PASSWORD_CHANGE= :date, ISNEW=0 where ID = :userId")
                        .params(new HashMap<String, Object>() {{
                            put("userId", userId.get(0));
                            put("date", LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MMM-yy hh:mm:ss a")));
                            put("hashedPassword", sharedFunctions.hashMD5(request.getNewPassword()));
                        }})
                        .build()
                );
                queries.add(QueryDto.builder()
                        .query("UPDATE SP_PASSWORD_RECOVERY_LOGS SET ISACTIVE=0 WHERE USERID = :userId")
                        .params(new HashMap<String, Object>() {{put("userId", userId.get(0));}})
                        .build()
                );

                if(crudService.executeNativeQueries(queries)){
                    response.setResponseCode(ApiResponseCode.SUCCESS);
                    response.setResponseMessage("Password changed successfully");
                }
                else response.setResponseMessage("Failed to process password reset. Please try again later!");
            }
            else response.setResponseMessage("Token has expired/Invalid");
        }
        catch(Exception e){
            log.error("PASSWORD RESET FAILED. ERROR: {}",e.getMessage());
            e.printStackTrace();
        }

        return response;
    }

    public ApiResponse changePassword(
            String encryptedPayload,
            HttpServletRequest servletRequest,
            HttpServletResponse servletResponse) {
        ApiResponse response = ApiResponse.builder()
                .responseCode(ApiResponseCode.FAIL)
                .responseMessage("Failed to process change password request")
                .build();

        try {
            //Decrypt the payload
            String decryptedJson = encryptionService.decrypt(encryptedPayload);
            ChangePassword request = new Gson().fromJson(decryptedJson, ChangePassword.class);

            String query = "select USERNAME from SP_USERS where USERNAME = :username and PASSWORD = :hashedPassword " +
                    "AND CLIENT_ID = :clientId";

            List<String> result = crudService.fetchWithNativeQuery(query, new HashMap<String, Object>(){{
                put("username", request.getUsername());
                put("hashedPassword", request.getCurrentPassword());
                put("clientId", request.getClientId());
            }}, 0, 1);

            if(!ObjectUtils.isEmpty(result)){
                // Check if new password exists in the last 5 password history
                String historyQuery = "SELECT COUNT (*) FROM PASSWORD_HISTORY " +
                "WHERE USER_ID = :userId AND PASSWORD = :newHashedPassword " +
                        "AND ID IN (SELECT ID FROM PASSWORD_HISTORY " +
                        "WHERE USER_ID = :userId ORDER BY DATE_CREATED DESC FETCH FIRST 5 ROWS ONLY)";

                List<BigDecimal> historyCount = crudService.fetchWithNativeQuery(historyQuery, new HashMap<String, Object>(){{
                    put("userId", request.getUserId());
                    put("newHashedPassword", request.getNewPassword());
                }}, 0, 1);

                if (historyCount.get(0).intValue() > 0) {
                    response.setResponseMessage("Password cannot be same as last 5 passwords");
                    return response;
                }

                // If password is not in history, proceed with update
                query = "update SP_USERS SET PASSWORD = :newHashedPassword where ID = :userId";
                crudService.executeNativeQuery(query, new HashMap<String, Object>(){{
                    put("userId", request.getUserId());
                    put("newHashedPassword", request.getNewPassword());
                }});

                // Add new entry to PASSWORD_HISTORY
                query = "INSERT INTO PASSWORD_HISTORY (PASSWORD, USER_ID) VALUES (:newHashedPassword, :userId)";
                crudService.executeNativeQuery(query, new HashMap<String, Object>(){{
                    put("userId", request.getUserId());
                    put("newHashedPassword", request.getNewPassword());
                }});

                BigInteger userId = null;
                try {
                    userId = BigInteger.valueOf(Long.parseLong(request.getUserId()));
                } catch(Exception e) {
                    userId = null;
                }

                sharedFunctions.auditAction("CHANGE PASSWORD",
                        String.format("%s changed password", request.getUsername()),
                        sharedFunctions.getClientIpAddr(servletRequest), "", userId
                );
                response.setResponseCode(ApiResponseCode.SUCCESS);
            } else {
                response.setResponseMessage("Username or password is invalid");
            }
        } catch(Exception e) {
            servletResponse.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            log.error("PASSWORD CHANGE FAILED. ERROR: {}", e.getMessage());
            e.printStackTrace();
        }

        return response;
    }


}
