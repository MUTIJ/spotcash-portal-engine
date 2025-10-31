package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

@Data
public class UnprocessedMemberDeposits {

    @SerializedName("action")
    private FormAction formAction;

    @SerializedName("f")
    private FormName formName;

    @SerializedName("cell")
    private String cell = "";

    @SerializedName("details")
    private String details = "";

    @SerializedName("phoneNumber")
    private String phoneNumber = "";

    @SerializedName("otherInfo")
    private String otherInfo = "";

    @SerializedName("businessNumber")
    private String businessNumber = "";

}
