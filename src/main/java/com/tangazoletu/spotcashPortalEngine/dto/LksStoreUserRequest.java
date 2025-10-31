package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

@Data
public class LksStoreUserRequest {
    @SerializedName("action")
    private FormAction formAction;

    @SerializedName("f")
    private FormName formName;

    @SerializedName("cell")
    private String cell = "";

    @SerializedName("confirm_status")
    private String confirmStatus = "";

    @SerializedName("primarykey")
    private String primaryKey = "";

    @SerializedName("msisdn")
    private String msisdn = "";

    @SerializedName("merchant_type")
    private String merchantType = "";

    @SerializedName("ls_account_name")
    private String lsAccountName = "";

    @SerializedName("client_id")
    private String clientId = "";

    @SerializedName("name")
    private String name = "";

    @SerializedName("msg_status")
    private String msgStatus = "";

    @SerializedName("status")
    private String status = "";

}
