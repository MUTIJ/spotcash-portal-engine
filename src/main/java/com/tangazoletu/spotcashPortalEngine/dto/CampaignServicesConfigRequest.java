package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

@Data
public class CampaignServicesConfigRequest {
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

    @SerializedName("servicename")
    private String servicename = "";

    @SerializedName("minimum_amount")
    private String minimumAmount = "";

    @SerializedName("max_trans_count")
    private String maxTransCount = "";

    @SerializedName("account_type")
    private String accountType = "";

    @SerializedName("entry_points")
    private String entryPoints = "";

    @SerializedName("first_trans_entry_points")
    private String firstTransactionEntry = "";

    @SerializedName("award_first_trans")
    private String awardFirstTransaction = "";


    @SerializedName("campaignSubId")
    private String campaignSubId = "";

    @SerializedName("campaignId")
    private String campaignId = "";






















}
