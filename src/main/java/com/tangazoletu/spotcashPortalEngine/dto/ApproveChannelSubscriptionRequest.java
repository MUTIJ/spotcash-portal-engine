package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

@Data
public class ApproveChannelSubscriptionRequest {
    @SerializedName("Notes")
    private String notes;

    @SerializedName("primarykey")
    private String primaryKey;

    @SerializedName("status")
    private String status;

    @SerializedName("action")
    private FormAction formAction;

    @SerializedName("formName")
    private FormName formName;
}
