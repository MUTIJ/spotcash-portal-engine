package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

@Data
public class ThirdPartyServiceConfigurations {
    @SerializedName("action")
    private FormAction formAction;

    @SerializedName("f")
    private FormName formName;

    @SerializedName("cell")
    private String cell = "";

    @SerializedName("status")
    private String status = "";

    @SerializedName("title")
    private String title = "";

    @SerializedName("access_point")
    private String accessPoint = "";

    @SerializedName("access_port")
    private String accessPort = "";

    @SerializedName("username1")
    private String username1 = "";

    @SerializedName("username2")
    private String username2 = "";

    @SerializedName("password1")
    private String password1 = "";

    @SerializedName("password2")
    private String password2 = "";

    @SerializedName("service_status_uptime")
    private String serviceStatusUptime = "";








}
