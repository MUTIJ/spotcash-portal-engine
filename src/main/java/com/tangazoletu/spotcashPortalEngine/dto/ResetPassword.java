package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import lombok.Data;

@Data
public class ResetPassword {
    @SerializedName("token") private String token = "";
    @SerializedName("newPassword") private String newPassword = "";
}
