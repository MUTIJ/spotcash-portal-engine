package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

@Data
public class AccessChannelsRequest {
    @SerializedName("action")
    private FormAction formAction;

    @SerializedName("f")
    private FormName formName;

    @SerializedName("cell")
    private String cell = "";

    @SerializedName("title")
    private String title = "";

    @SerializedName("description")
    private String description = "";

    @SerializedName("status")
    private String status = "";

    @SerializedName("message_code")
    private String messageCode = "";

}
