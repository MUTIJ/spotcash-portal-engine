package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

@Data
public class UssdServiceGroupsRequest {

    @SerializedName("action")
    private FormAction formAction;

    @SerializedName("f")
    private FormName formName;

    @SerializedName("cell")
    private String cell = "";

    @SerializedName("client_id")
    private String clientId = "";

    @SerializedName("status")
    private String status = "";

    @SerializedName("displayName")
    private String displayName = "";

    @SerializedName("description")
    private String description = "";

    @SerializedName("position")
    private String position = "";

    @SerializedName("menuLevel")
    private String menuLevel = "";

    @SerializedName("childOf")
    private String childOf = "";

    @SerializedName("category")
    private String category = "";




}
