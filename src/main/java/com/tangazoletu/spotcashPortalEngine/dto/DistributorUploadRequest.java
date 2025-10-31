package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import lombok.Data;

@Data
public class DistributorUploadRequest {

    private String distributor;
    private String distributorMobileNumber;
    private String distributorAccountNumber;
    private String disbursementType;
    private String tillNumber;
    private String paybillNumber;
    private String paybillAccountNumber;
    @SerializedName("client_id")
    private String clientId = "";

}
