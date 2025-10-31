package com.tangazoletu.spotcashPortalEngine.dto;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.math.BigInteger;

@Data
public class AuthRequest {
    @NotEmpty(message = "Email is required") private String username;
    @NotEmpty(message = "Password is required") private String password;
    @NotEmpty(message = "Email is required") private String organization;
}
