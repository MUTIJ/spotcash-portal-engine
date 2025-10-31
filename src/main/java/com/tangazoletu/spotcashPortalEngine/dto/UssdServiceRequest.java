package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import lombok.Data;

@Data
public class UssdServiceRequest {
    @SerializedName("id")
    private Integer id;

    @SerializedName("name")
    private String name;

    @SerializedName("description")
    private String description;

    @SerializedName("status")
    private Integer status;

    @SerializedName("ussd_constraints")
    private String ussdConstraints;

    @SerializedName("service_endpoint")
    private String serviceEndpoint;

    @SerializedName("txn_type")
    private String txnType;

    @SerializedName("looping_ussd_constraints")
    private String loopingUssdConstraints;

    @SerializedName("trx_service_id")
    private Integer trxServiceId;
}