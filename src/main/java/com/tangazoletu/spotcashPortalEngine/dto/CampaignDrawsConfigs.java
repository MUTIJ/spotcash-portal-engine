package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

@Data
public class CampaignDrawsConfigs {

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

    @SerializedName("newUrl")
    private String newUrl = "";

    @SerializedName("draw_awards")
    private String drawAwards = "";

    @SerializedName("comments")
    private String comments = "";

    @SerializedName("award_date")
    private String awardDate = "";

    @SerializedName("campaignSubId")
    private String campaignSubId = "";

    @SerializedName("draw_dates")
    private String drawDates = "";


}
