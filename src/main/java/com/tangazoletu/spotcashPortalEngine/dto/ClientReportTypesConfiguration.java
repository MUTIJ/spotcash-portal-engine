package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

@Data
public class ClientReportTypesConfiguration {
    @SerializedName("action")
    private FormAction formAction;

    @SerializedName("f")
    private FormName formName;

    @SerializedName("cell")
    private String cell = "";

    @SerializedName("reportname")
    private String reportName = "";

    @SerializedName("datasource")
    private String datasource = "";

    @SerializedName("fields")
    private String fields = "";

    @SerializedName("is_admin_report")
    private String isAdminReport = "";

    @SerializedName("client_id_column")
    private String clientIdColumn = "";

    @SerializedName("date_created_column")
    private String dateCreatedColumn = "";

    @SerializedName("status")
    private String status = "";

    @SerializedName("client_id")
    private String clientId = "";


}
