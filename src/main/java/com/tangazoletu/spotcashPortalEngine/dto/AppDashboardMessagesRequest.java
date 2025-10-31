package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

@Data
public class AppDashboardMessagesRequest {
    @SerializedName("action")
    private FormAction formAction;

    @SerializedName("f")
    private FormName formName;

    @SerializedName("cell")
    private String cell = "";

    @SerializedName("message")
    private String message = "";

    @SerializedName("position")
    private String position = "";

    @SerializedName("status")
    private String status = "";

    @SerializedName("client_id")
    private String clientId = "";

}
