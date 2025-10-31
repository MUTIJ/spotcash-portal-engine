package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

@Data
public class    ClientAppConfigsRequest {
    @SerializedName("action")
    private FormAction formAction;

    @SerializedName("f")
    private FormName formName;

    @SerializedName("client_id")
    private String clientId = "";

    @SerializedName("app_name")
    private String appName = "";

    @SerializedName("status")
    private String status = "";

    @SerializedName("primary_background_colour")
    private String primaryBackgroundColour = "";

    @SerializedName("secondary_background_colour")
    private String secondaryBackgroundColour = "";

    @SerializedName("font_colour")
    private String fontColour = "";

    @SerializedName("client_slogan")
    private String clientSlogan = "";

    @SerializedName("bridge_endpoint_type")
    private String bridgeEndpointType = "";

    @SerializedName("host_url")
    private String hostUrl = "";

    @SerializedName("sms_url")
    private String smsUrl = "";

    @SerializedName("otp_authentication")
    private String otpAuthentication = "";

    @SerializedName("notify_friend")
    private String notifyFriend = "";

    @SerializedName("utility_pay_option")
    private String utilityPayOption = "";

    @SerializedName("mpesa_withdrawal_to_other")
    private String mpesaWithdrawalToOther = "";

    @SerializedName("validate_financials")
    private String validateFinancials = "";

    @SerializedName("app_idle_timeout")
    private String appIdleTimeout = "";

    @SerializedName("username")
    private String username = "";

    @SerializedName("password")
    private String password = "";

    @SerializedName("user_member_channels")
    private String userMemberChannels = "";

    @SerializedName("upfront_loan_fee")
    private String upFrontLoanFee = "";

    @SerializedName("loan_interest")
    private String loanInterest = "";

    @SerializedName("new_ministatement")
    private String newMinistatement = "";

    @SerializedName("validate_type")
    private String validateType = "";

    @SerializedName("auto_deposit_reversal")
    private String autoDepositReversal = "";

    @SerializedName("reversal_resp_codes")
    private String reversalResponseCodes = "";

    @SerializedName("use_cbs_response")
    private String useCBSResponse = "";

    @SerializedName("use_message_templates")
    private String useMessageTemplates = "";

    @SerializedName("old_app_version")
    private String oldAppVersion = "";

    @SerializedName("new_app_version")
    private String newAppVersion = "";

    @SerializedName("force_app_update")
    private String forceAppUpdate = "";

    @SerializedName("cell")
    private String cell = "";

    @SerializedName("client_logo")
    private String clientLogo = "";

    @SerializedName("app_logo")
    private String appLogo = "";

    @SerializedName("dashboard_tiles")
    private String dashboardTitles = "";

    @SerializedName("dashboard_tabs")
    private String dashboardTabs = "";

    @SerializedName("pin_expiry_time")
    private String pinExpiryTime = "";

}
