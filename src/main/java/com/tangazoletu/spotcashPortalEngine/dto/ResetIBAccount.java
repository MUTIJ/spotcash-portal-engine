package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import lombok.Data;

@Data
public class ResetIBAccount {
    @SerializedName("email") private String email = "";
    @SerializedName("organization") private String organization = "";
    @SerializedName("customerId") private String customerId = "";
}
