package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

@Data
public class MessageTemplatesRequest {

    @SerializedName("action")
    private FormAction formAction;

    @SerializedName("f")
    private FormName formName;

    @SerializedName("client_id")
    private String clientId = "";

    @SerializedName("status")
    private String status = "";

    @SerializedName("templateMessage")
    private String templateMessage ="";

    @SerializedName("templateName")
    private String templateName = "";

    @SerializedName("cell")
    private String cell = "";



}
