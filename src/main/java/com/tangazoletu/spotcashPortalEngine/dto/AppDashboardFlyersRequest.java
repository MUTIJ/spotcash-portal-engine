package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

@Data
public class AppDashboardFlyersRequest {

    @SerializedName("action")
    private FormAction formAction;

    @SerializedName("f")
    private FormName formName;

    @SerializedName("cell")
    private String cell = "";

    @SerializedName("status")
    private String status = "";

    @SerializedName("client_id")
    private String clientId = "";

    @SerializedName("name")
    private String name = "";

    @SerializedName("description")
    private String description = "";

    @SerializedName("clientFlyer")
    private String clientFlyer = "";

    @SerializedName("useCurrentFlyer")
    private String useCurrentFlyer = "";


}
