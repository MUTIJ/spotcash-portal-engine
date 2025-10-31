package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;
import org.json.JSONArray;
import org.json.JSONObject;

@Data
public class SpotCashSubscriberRequest {
    @SerializedName("msisdn1")
    private String msisdn1 = "";

    @SerializedName("customer_name")
    private String customerName = "";

    @SerializedName("subscription_status")
    private String subscriptionStatus = "";

    @SerializedName("reason")
    private String comment = "";

    @SerializedName("ab_subscription_status")
    private String abSubscriptionStatus = "";

    @SerializedName("receive_receipt")
    private String receiveReceipt = "";

    @SerializedName("cell")
    private String cell = "";

    @SerializedName("clientId")
    private String clientId = "";

    @SerializedName("msisdn")
    private String msisdn = "";

    @SerializedName("status")
    private String status = "";

    @SerializedName("action")
    private FormAction formAction;

    @SerializedName("f")
    private FormName formName;
    @SerializedName(("servicename"))
    private Object servicename;
    @SerializedName("min_amount")
    private Object minAmount;
    @SerializedName("max_amount")
    private Object maxAmount;
    @SerializedName("max_daily")
    private Object maxDaily;
    @SerializedName("chnl")
    private Object chnl;


    //Array variables: min_amount, max_amount, max_daily,


}
