package com.tangazoletu.spotcashPortalEngine.dto;

import com.tangazoletu.spotcashPortalEngine.enums.ApiResponseCode;
import lombok.Data;

@Data
public class BadRequest {
    private ApiResponseCode responseCode;
    private String responseMessage;
}
