package com.tangazoletu.spotcashPortalEngine.controller;

import com.tangazoletu.spotcashPortalEngine.config.security.SecurityUser;
import com.tangazoletu.spotcashPortalEngine.dto.ApiDto;
import com.tangazoletu.spotcashPortalEngine.dto.ApiResponse;
import com.tangazoletu.spotcashPortalEngine.entity.SpUser;
import com.tangazoletu.spotcashPortalEngine.enums.ApiResponseCode;
import com.tangazoletu.spotcashPortalEngine.exceptions.EncryptionException;
import com.tangazoletu.spotcashPortalEngine.service.ApiService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.json.JSONObject;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/api")
@Slf4j
@RequiredArgsConstructor
public class ApiController {
    private final ApiService apiService;


    @PostMapping(value = "/process", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiDto processRequest(
            @RequestParam(value = "files", required = false) MultipartFile[] files,
            @RequestParam("formData") String payload,
            @AuthenticationPrincipal UserDetails userDetails,
            HttpServletRequest servletRequest,
            HttpServletResponse servletResponse
            ) throws EncryptionException {
        return apiService.processRequest(files != null ? files : new MultipartFile[0], payload, ((SecurityUser) userDetails).getApiUser(), servletRequest, servletResponse);
    }

    @PostMapping(value = "/restIBAccount", produces = MediaType.APPLICATION_JSON_VALUE)
    public ApiDto restIBAccount(
            @RequestBody @Valid ApiDto payload,
            @AuthenticationPrincipal UserDetails userDetails,
            HttpServletRequest servletRequest,
            HttpServletResponse servletResponse) throws EncryptionException {
        return apiService.resetIBAccount(payload.getPayload(), ((SecurityUser) userDetails).getApiUser(),servletRequest, servletResponse);
    }


}
