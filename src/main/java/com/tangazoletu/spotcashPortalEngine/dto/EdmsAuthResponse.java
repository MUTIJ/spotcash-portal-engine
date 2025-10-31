package com.tangazoletu.spotcashPortalEngine.dto;

import lombok.Data;

@Data
public class EdmsAuthResponse {

    private String data;

    private String return_message;

    private String otp;

    private String return_code;

}
