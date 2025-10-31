package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import lombok.Data;

@Data
public class PasswordRecovery {
    @SerializedName("userId")
    private String userId = "";
    @SerializedName("expiryDate")
    private String expiryDate = "";
    @SerializedName("token")
    private String token = "";
    @SerializedName("organizationId")
    private String organizationId = "";
    @SerializedName("clientName")
    private String clientName = "";
    @SerializedName("recoveryEmail")
    private String recoveryEmail = "";
    @SerializedName("firstName")
    private String firstName = "";
    @SerializedName("baseUrl")
    private String baseUrl = "";
}
