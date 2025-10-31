package com.tangazoletu.spotcashPortalEngine.entity;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Timestamp;

@Entity
@Table(name = "KYC_TRANSACTIONS_STATUS_QUERY")
public class KycTransactionsPendingStatusQuery implements Serializable {
    @Id
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "TRX_ID")
    private String TrxId;
    @Column(name = "MSISDN")
    private String MSISDN;
    @Column(name = "CALLBACK_URL")
    private String callbackURL;
    @Column(name = "TIME_INITIATED")
    private Timestamp timeInitiated;
    @Column(name = "SYNC_RESPONSE_CODE")
    private String syncResponseCode;
    @Column(name = "SYNC_RESPONSE_DESC")
    private String getSyncResponseDesc;
    @Column(name = "VALIDATION_TYPE")
    private int validationType;
    @Column(name = "VALIDATION_TYPE_DESC")
    private String validationTypeDesc;
    @Column(name = "ACCOUNT_NUMBER")
    private String accountNumber;
    @Column(name = "ACCOUNT_NUMBER_CCY")
    private String accountNumberCCY;
    @Column(name = "INSTITUTION_CODE")
    private String institutionCode;
    @Column(name = "COUNTRY_CODE")
    private String countryCode;
    @Column(name = "STATUS")
    private int status;
    @Column(name = "STATUS_DESC")
    private String statusDesc;
    @Column(name = "CONVERSATION_ID")
    private String conversationID;
    @Column(name = "RESPONSE_CODE")
    private String responseCode;
    @Column(name = "RESPONSE_DESC")
    private String responseDesc;
    @Column(name = "RESULT_CODE")
    private String resultCode;
    @Column(name = "RESULT_DESC")
    private String resultDesc;
    @Column(name = "TRANSACTION_ID")
    private String transactionID;
    @Column(name = "TRANSACTION_CREDIT_PARTY")
    private String transactionCreditParty;
    @Column(name = "CREATED_DATE")
    private String createdDate;
    @Column(name = "PICKED_FOR_STATUS_QUERY")
    private BigInteger pickedForStatusQuery;
    @Column(name = "STATUS_QUERY_COUNT")
    private Integer statusQueryCount;
    @Column(name = "PROCESSING_STATUS")
    private BigInteger processingStatus;

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getTrxId() {
        return TrxId;
    }

    public void setTrxId(String trxId) {
        TrxId = trxId;
    }

    public String getMSISDN() {
        return MSISDN;
    }

    public void setMSISDN(String MSISDN) {
        this.MSISDN = MSISDN;
    }

    public String getCallbackURL() {
        return callbackURL;
    }

    public void setCallbackURL(String callbackURL) {
        this.callbackURL = callbackURL;
    }

    public Timestamp getTimeInitiated() {
        return timeInitiated;
    }

    public void setTimeInitiated(Timestamp timeInitiated) {
        this.timeInitiated = timeInitiated;
    }

    public String getSyncResponseCode() {
        return syncResponseCode;
    }

    public void setSyncResponseCode(String syncResponseCode) {
        this.syncResponseCode = syncResponseCode;
    }

    public String getGetSyncResponseDesc() {
        return getSyncResponseDesc;
    }

    public void setGetSyncResponseDesc(String getSyncResponseDesc) {
        this.getSyncResponseDesc = getSyncResponseDesc;
    }

    public int getValidationType() {
        return validationType;
    }

    public void setValidationType(int validationType) {
        this.validationType = validationType;
    }

    public String getValidationTypeDesc() {
        return validationTypeDesc;
    }

    public void setValidationTypeDesc(String validationTypeDesc) {
        this.validationTypeDesc = validationTypeDesc;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountNumberCCY() {
        return accountNumberCCY;
    }

    public void setAccountNumberCCY(String accountNumberCCY) {
        this.accountNumberCCY = accountNumberCCY;
    }

    public String getInstitutionCode() {
        return institutionCode;
    }

    public void setInstitutionCode(String institutionCode) {
        this.institutionCode = institutionCode;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getStatusDesc() {
        return statusDesc;
    }

    public void setStatusDesc(String statusDesc) {
        this.statusDesc = statusDesc;
    }

    public String getConversationID() {
        return conversationID;
    }

    public void setConversationID(String conversationID) {
        this.conversationID = conversationID;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getResponseDesc() {
        return responseDesc;
    }

    public void setResponseDesc(String responseDesc) {
        this.responseDesc = responseDesc;
    }

    public String getResultCode() {
        return resultCode;
    }

    public void setResultCode(String resultCode) {
        this.resultCode = resultCode;
    }

    public String getResultDesc() {
        return resultDesc;
    }

    public void setResultDesc(String resultDesc) {
        this.resultDesc = resultDesc;
    }

    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
    }

    public String getTransactionCreditParty() {
        return transactionCreditParty;
    }

    public void setTransactionCreditParty(String transactionCreditParty) {
        this.transactionCreditParty = transactionCreditParty;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public BigInteger getPickedForStatusQuery() {
        return pickedForStatusQuery;
    }

    public void setPickedForStatusQuery(BigInteger pickedForStatusQuery) {
        this.pickedForStatusQuery = pickedForStatusQuery;
    }

    public Integer getStatusQueryCount() {
        return statusQueryCount;
    }

    public void setStatusQueryCount(Integer statusQueryCount) {
        this.statusQueryCount = statusQueryCount;
    }

    public BigInteger getProcessingStatus() {
        return processingStatus;
    }

    public void setProcessingStatus(BigInteger processingStatus) {
        this.processingStatus = processingStatus;
    }
}
