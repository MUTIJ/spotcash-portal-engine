package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

@Data
public class ProcessTxnCancelRequest {
    @SerializedName("action")
    private FormAction formAction;

    @SerializedName("f")
    private FormName formName;

    @SerializedName("cell")
    private String cell = "";

    @SerializedName("primarykey")
    private String primaryKey = "";

    @SerializedName("confirm_status")
    private String confirmStatus = "";

    @SerializedName("subcell")
    private String subCell = "";

    @SerializedName("desc")
    private String desc = "";

    @SerializedName("comments")
    private String comments = "";

}
