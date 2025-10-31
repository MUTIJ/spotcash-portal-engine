package com.tangazoletu.spotcashPortalEngine.dto;

import com.tangazoletu.spotcashPortalEngine.enums.ApiResponseCode;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponse {
    private ApiResponseCode responseCode;
    private String responseMessage;
    private String token;
    private String refreshToken;
}