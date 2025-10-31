package com.tangazoletu.spotcashPortalEngine.dto;

import com.google.gson.annotations.SerializedName;
import com.tangazoletu.spotcashPortalEngine.enums.FormAction;
import com.tangazoletu.spotcashPortalEngine.enums.FormName;
import lombok.Data;

@Data
public class TopUpRequest {
    @SerializedName("txntype")
    private String transactionType = "";

    @SerializedName("org_type")
    private String organizationType = "";

    @SerializedName("clientName")
    private String clientName = "";

    @SerializedName("client_id")
    private String clientId = "";

    @SerializedName("thirdpartyid")
    private String thirdPartyId = "";

    @SerializedName("spaccountid")
    private String spAccountId = "";

    @SerializedName("balance")
    private String balance = "";

    @SerializedName("actual_trx_date")
    private String actualTrxDate = "";

    @SerializedName("payment_mode")
    private String paymentMode = "";

    @SerializedName("reference")
    private String reference = "";

    @SerializedName("client_bank_name")
    private String clientBankName = "";

    @SerializedName("client_bank_branch")
    private String clientBankBranch = "";

    @SerializedName("spotcash_bank_id")
    private String spotCashBankId = "";

    @SerializedName("deposit_amount")
    private String depositAmount = "";

    @SerializedName("transaction_amount")
    private String transactionAmount = "";

    @SerializedName("origscanned_copy")
    private String origScannedCopy = "";

    @SerializedName("notes")
    private String notes = "";

    @SerializedName("action")
    private FormAction formAction;

    @SerializedName("cell")
    private String cell = "";

    @SerializedName("f")
    private FormName formName;

    @SerializedName("approve")
    private String approve = "";

    @SerializedName("comments")
    private String comments = "";

    @SerializedName("fileTarget")
    private String fileTarget = "";

    @SerializedName("dest_bank")
    private String destinationBank = "";

    @SerializedName("client_acc_no")
    private String clientAccountNo = "";

    @SerializedName("client_acc_name")
    private String clientAccountName = "";

    @SerializedName("drspaccountid")
    private String drSpAccountId = "";

    @SerializedName("crspaccountid")
    private String crSpAccountId = "";
}
