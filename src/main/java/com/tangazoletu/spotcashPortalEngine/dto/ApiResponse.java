package com.tangazoletu.spotcashPortalEngine.dto;

import com.tangazoletu.spotcashPortalEngine.enums.ApiResponseCode;

import com.tangazoletu.spotcashPortalEngine.enums.ApiResponseCode;
import lombok.Builder;
import lombok.Data;
import org.json.JSONObject;

import java.util.HashMap;

import java.io.File;

@Data
@Builder
public class ApiResponse {
    private File file;
    private String clientId;
    private ApiResponseCode responseCode;
    private String responseMessage;
    private boolean redirect = false;
    private HashMap<String, Object> sessionVariables;

}
