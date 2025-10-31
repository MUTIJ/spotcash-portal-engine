package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

import java.util.ArrayList;
import java.util.Collections;

@Data
public class UserRequest {
    @SerializedName("action")
    private FormAction formAction;

    @SerializedName("f")
    private FormName formName;

    @SerializedName("cell")
    private String cell = "";

    @SerializedName("org_type")
    private String organizationType = "";

    @SerializedName("clientName")
    private String clientName = "";

    @SerializedName("login")
    private String login = "";

    @SerializedName("firstname")
    private String firstname = "";

    @SerializedName("middlename")
    private String middleName = "";

    @SerializedName("lastname")
    private String lastName = "";

    @SerializedName("email")
    private String email = "";

    @SerializedName("confirm_email")
    private String confirmEmail = "";

    @SerializedName("msisdn")
    private String msisdn = "";

    @SerializedName("active_status")
    private String activeStatus = "";

    @SerializedName("permission")
    private String permission = "";

    @SerializedName("alert_notification")
    private String[] alertNotification = new String[0];

    @SerializedName("duplicate")
    private String duplicate = "";

}
