package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import lombok.Data;

@Data
public class ChangePassword {
    @SerializedName("username") private String username = "";
    @SerializedName("newPassword") private String newPassword = "";
    @SerializedName("currentPassword") private String currentPassword = "";
    @SerializedName("clientId") private String clientId = "";
    @SerializedName("userId") private String userId = "";
}
