package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class CampaignServiceSubscriptionsRequest {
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

    @SerializedName("draw_dates")
    private List<String> drawDates = new ArrayList<>();

    @SerializedName("draw_awards")
    private List<String> drawAwards = new ArrayList<>();

    @SerializedName("draw_status")
    private List<String> drawStatus = new ArrayList<>();


    @SerializedName("servicename")
    private List<String> serviceName = new ArrayList<>();

    @SerializedName("end_campaign_date")
    private String endCampaignDate = "";

    @SerializedName("start_campaign_date")
    private String startCampaignDate = "";

    @SerializedName("promo_title")
    private String promoTitle = "";

    @SerializedName("comments")
    private String comments = "";

    @SerializedName("subscription_status")
    private String subscriptionStatus = "";

    @SerializedName("account_type")
    private List<String> accountType = new ArrayList<>();

    @SerializedName("award_first_trans")
    private List<String> awardFirstTrans =  new ArrayList<>();

    @SerializedName("first_trans_entry_points")
    private List<String> firstTransEntryPoints = new ArrayList<>();

    @SerializedName("entry_points")
    private List<String> entryPoints = new ArrayList<>();

    @SerializedName("min_amount")
    private List<String> minAmount = new ArrayList<>();

    @SerializedName("trans_count")
    private List<String> transCount = new ArrayList<>();

    @SerializedName("orignal_start_date")
    private String orignalStartDate = "";

    @SerializedName("original_end_date")
    private String orignalEndDate = "";

    @SerializedName("amount")
    private String amount = "";

    @SerializedName("draw_date")
    private String drawDate = "";



















}
