package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

@Data
public class ClientReportsConfigsService {
    @SerializedName("action")
    private FormAction formAction;

    @SerializedName("f")
    private FormName formName;

    @SerializedName("cell")
    private String cell = "";

    @SerializedName("master_report_types")
    private String masterReportTypes = "";

    @SerializedName("reciepient_type")
    private String recipientType = "";

    @SerializedName("emailAddresses")
    private String emailAddresses = "";

    @SerializedName("duration_period")
    private String durationPeriod = "";

    @SerializedName("report_schedule")
    private String reportSchedule = "";

    @SerializedName("report_name_alias")
    private String reportNameAlias = "";

    @SerializedName("status")
    private String status = "";

    @SerializedName("action")
    private String action = "";

    @SerializedName("client_report_organisation")
    private String clientReportOrganization = "";

}
