package com.tangazoletu.spotcashPortalEngine.controller;

import com.google.gson.Gson;
import com.tangazoletu.spotcashPortalEngine.dto.ApiDto;
import com.tangazoletu.spotcashPortalEngine.dto.ApiResponse;
import com.tangazoletu.spotcashPortalEngine.dto.AuthRequest;
import com.tangazoletu.spotcashPortalEngine.dto.AuthResponse;
import com.tangazoletu.spotcashPortalEngine.exceptions.EncryptionException;
import com.tangazoletu.spotcashPortalEngine.service.AesEncryptionService;
import com.tangazoletu.spotcashPortalEngine.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@Slf4j
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationService authenticationService;
    private final AesEncryptionService encryptionService;

    @PostMapping(value = "/requestToken", produces = MediaType.APPLICATION_JSON_VALUE)
    public AuthResponse requestToken(
            @RequestBody @Valid ApiDto encryptedRequest,
            HttpServletRequest servletRequest,
            HttpServletResponse servletResponse) throws EncryptionException {
        //Decrypt the request
        String decryptedRequest = encryptionService.decrypt(encryptedRequest.getPayload());
        AuthRequest authRequest = new Gson().fromJson(decryptedRequest, AuthRequest.class);
        return authenticationService.authenticate(authRequest, servletRequest, servletResponse);
    }


    @PostMapping(value = "/refreshToken", produces = MediaType.APPLICATION_JSON_VALUE)
    public AuthResponse refreshToken(
            HttpServletRequest servletRequest,
            HttpServletResponse servletResponse){
        return authenticationService.generateRefreshToken(servletRequest, servletResponse);
    }

    @PostMapping(value = "/passwordRecovery", produces = MediaType.APPLICATION_JSON_VALUE)
    public ApiResponse passwordRecovery(
            @RequestBody @Valid ApiDto payload,
            HttpServletRequest servletRequest,
            HttpServletResponse servletResponse) {
        return authenticationService.recoverPassword(payload.getPayload(), servletRequest, servletResponse);
    }

    @PostMapping(value = "/resetPassword", produces = MediaType.APPLICATION_JSON_VALUE)
    public ApiResponse resetPassword(
            @RequestBody @Valid ApiDto payload,
            HttpServletRequest servletRequest,
            HttpServletResponse servletResponse) {
        return authenticationService.resetPassword(payload.getPayload(), servletRequest, servletResponse);
    }

    @PostMapping(value = "/changePassword", produces = MediaType.APPLICATION_JSON_VALUE)
    public ApiResponse changePassword(
            @RequestBody @Valid ApiDto payload,
            HttpServletRequest servletRequest,
            HttpServletResponse servletResponse) {
        return authenticationService.changePassword(payload.getPayload(), servletRequest, servletResponse);
    }

}
