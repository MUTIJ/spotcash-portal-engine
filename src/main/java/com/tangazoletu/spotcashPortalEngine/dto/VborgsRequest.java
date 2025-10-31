package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

@Data
public class VborgsRequest {


    @SerializedName("action")
    private FormAction formAction;

    @SerializedName("f")
    private FormName formName;

    @SerializedName("client_id")
    private String clientId = "";

    @SerializedName("active_status")
    private String status = "";

    @SerializedName("cell")
    private String cell = "";

    @SerializedName("$organization_name")
    private String organizationName = "";
}