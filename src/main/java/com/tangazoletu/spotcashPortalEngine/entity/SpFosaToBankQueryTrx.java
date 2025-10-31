package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.math.BigInteger;
import java.util.Date;

@Entity
@Table(name="SP_FOSATOBANK_QUERY_TRX")
public class SpFosaToBankQueryTrx {
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigInteger id;
    @Column(name="TRX_ID")
    private String trxId;
    @Column(name="ORIGINAL_TXN_ID")
    private String originaTxn;
    @Column(name="CLIENT_ID")
    private BigInteger clientId;
    @Column(name="SERVICE_ID")
    private BigInteger serviceId;
    @Column(name="MSISDN")
    private String msisdn;
    @Column(name="AMOUNT")
    private BigInteger amount;
    @Column(name="SPOTCASH_COMMISSION")
    private BigInteger spotcashCommission;
    @Column(name="THIRDPARTY_CHARGE")
    private BigInteger thirdPartyCharge;
    @Column(name="TRX_STATUS")
    private BigInteger trxStatus;
    @Column(name="RESP_CODE")
    private String responseCode;
    @Column(name="DESCRIPTION")
    private String description;
    @Column(name="REF_ID")
    private String refId;
    @Column(name="CUSTOMER_NAME")
    private String customerName;
    @Column(name="THIRDPARTY_INFO")
    private String thirdPartyInfo;
    @Column(name="REQUEST_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date requestTime;
    @Column(name="REQUEST_RESP_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date requestRespTime;
    @Column(name = "TIME_INITIATED")
    @Temporal(TemporalType.TIMESTAMP)
    private Date timeInitated;
    @Column(name="TIME_COMPLETED")
    @Temporal(TemporalType.TIMESTAMP)
    private Date timeCompleted;
    @Column(name="ACCESSCHANNEL_ID")
    private BigInteger accessChannelId;
    @Column(name="THIRDPARTY_SID")
    private BigInteger thirdPartySid;
    @Column(name="FAIL_COUNT")
    private BigInteger failCount;
    @Column(name="INTERMEDIATE_STATUS")
    private BigInteger intermediateStatus;
    @Column(name="TRANSACTION_HASH")
    private String transactionHash;
    @Column(name="PROCESSOR_FAIL_COUNT")
    private BigInteger processorFailCount;
    @Column(name="TO_ACCOUNT")
    private String toAccount;
    @Column(name="BILL_ACCOUNT_NO")
    private String billAccountNo;
    @Column(name="ACC_PICKED_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date accPickedTime;
    @Column(name="ACC_ASSIGN_THREAD_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date accAssignThreadTime;
    @Column(name="ACC_COMPLETE_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date accCompleteTime;
    @Column(name="LAST_RESET_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastResetTime;
    @Column(name="TRACK_STATUS")
    private BigInteger trackStatus;
    @Column(name="VALIDATE_TRANSACTION")
    private BigInteger validateTransaction;
    @Column(name="SACCO_COMMISSION")
    private BigInteger saccoCommision;
    @Column(name="RETRY_UTILITY_COUNT")
    private BigInteger retryUtilityCount;
    @Column(name="RETRY_UTILITY")
    private BigInteger retryUtility;
    @Column(name="LAST_RETRY_UTILITY_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastRetryUtilityTime;
    @Column(name="PAYMENT_REFERENCE")
    private String paymentReference;
    @Column(name="FOSATOBANK_RETRY_COUNT")
    private  BigInteger fosaToBankRetryCount;
    @Column(name = "LAST_FOSATOBANK_RETRY_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastFosaToBankRetryTime;
    @Column(name="FOSATOBANK_REFERENCE")
    private String fosaToBankReference;
    @Column(name="FOSATOBANK_QUERY_STATUS")
    private BigInteger fosaToBankQueryStatus;


    public BigInteger getId() {
        return id;
    }

    public void setId(BigInteger id) {
        this.id = id;
    }

    public String getTrxId() {
        return trxId;
    }

    public void setTrxId(String trxId) {
        this.trxId = trxId;
    }

    public String getOriginaTxn() {
        return originaTxn;
    }

    public void setOriginaTxn(String originaTxn) {
        this.originaTxn = originaTxn;
    }

    public BigInteger getClientId() {
        return clientId;
    }

    public void setClientId(BigInteger clientId) {
        this.clientId = clientId;
    }

    public BigInteger getServiceId() {
        return serviceId;
    }

    public void setServiceId(BigInteger serviceId) {
        this.serviceId = serviceId;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public BigInteger getAmount() {
        return amount;
    }

    public void setAmount(BigInteger amount) {
        this.amount = amount;
    }

    public BigInteger getSpotcashCommission() {
        return spotcashCommission;
    }

    public void setSpotcashCommission(BigInteger spotcashCommission) {
        this.spotcashCommission = spotcashCommission;
    }

    public BigInteger getThirdPartyCharge() {
        return thirdPartyCharge;
    }

    public void setThirdPartyCharge(BigInteger thirdPartyCharge) {
        this.thirdPartyCharge = thirdPartyCharge;
    }

    public BigInteger getTrxStatus() {
        return trxStatus;
    }

    public void setTrxStatus(BigInteger trxStatus) {
        this.trxStatus = trxStatus;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRefId() {
        return refId;
    }

    public void setRefId(String refId) {
        this.refId = refId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getThirdPartyInfo() {
        return thirdPartyInfo;
    }

    public void setThirdPartyInfo(String thirdPartyInfo) {
        this.thirdPartyInfo = thirdPartyInfo;
    }

    public Date getRequestTime() {
        return requestTime;
    }

    public void setRequestTime(Date requestTime) {
        this.requestTime = requestTime;
    }

    public Date getRequestRespTime() {
        return requestRespTime;
    }

    public void setRequestRespTime(Date requestRespTime) {
        this.requestRespTime = requestRespTime;
    }

    public Date getTimeInitated() {
        return timeInitated;
    }

    public void setTimeInitated(Date timeInitated) {
        this.timeInitated = timeInitated;
    }

    public Date getTimeCompleted() {
        return timeCompleted;
    }

    public void setTimeCompleted(Date timeCompleted) {
        this.timeCompleted = timeCompleted;
    }

    public BigInteger getAccessChannelId() {
        return accessChannelId;
    }

    public void setAccessChannelId(BigInteger accessChannelId) {
        this.accessChannelId = accessChannelId;
    }

    public BigInteger getThirdPartySid() {
        return thirdPartySid;
    }

    public void setThirdPartySid(BigInteger thirdPartySid) {
        this.thirdPartySid = thirdPartySid;
    }

    public BigInteger getFailCount() {
        return failCount;
    }

    public void setFailCount(BigInteger failCount) {
        this.failCount = failCount;
    }

    public BigInteger getIntermediateStatus() {
        return intermediateStatus;
    }

    public void setIntermediateStatus(BigInteger intermediateStatus) {
        this.intermediateStatus = intermediateStatus;
    }

    public String getTransactionHash() {
        return transactionHash;
    }

    public void setTransactionHash(String transactionHash) {
        this.transactionHash = transactionHash;
    }

    public BigInteger getProcessorFailCount() {
        return processorFailCount;
    }

    public void setProcessorFailCount(BigInteger processorFailCount) {
        this.processorFailCount = processorFailCount;
    }

    public String getToAccount() {
        return toAccount;
    }

    public void setToAccount(String toAccount) {
        this.toAccount = toAccount;
    }

    public String getBillAccountNo() {
        return billAccountNo;
    }

    public void setBillAccountNo(String billAccountNo) {
        this.billAccountNo = billAccountNo;
    }

    public Date getAccPickedTime() {
        return accPickedTime;
    }

    public void setAccPickedTime(Date accPickedTime) {
        this.accPickedTime = accPickedTime;
    }

    public Date getAccAssignThreadTime() {
        return accAssignThreadTime;
    }

    public void setAccAssignThreadTime(Date accAssignThreadTime) {
        this.accAssignThreadTime = accAssignThreadTime;
    }

    public Date getAccCompleteTime() {
        return accCompleteTime;
    }

    public void setAccCompleteTime(Date accCompleteTime) {
        this.accCompleteTime = accCompleteTime;
    }

    public Date getLastResetTime() {
        return lastResetTime;
    }

    public void setLastResetTime(Date lastResetTime) {
        this.lastResetTime = lastResetTime;
    }

    public BigInteger getTrackStatus() {
        return trackStatus;
    }

    public void setTrackStatus(BigInteger trackStatus) {
        this.trackStatus = trackStatus;
    }

    public BigInteger getValidateTransaction() {
        return validateTransaction;
    }

    public void setValidateTransaction(BigInteger validateTransaction) {
        this.validateTransaction = validateTransaction;
    }

    public BigInteger getSaccoCommision() {
        return saccoCommision;
    }

    public void setSaccoCommision(BigInteger saccoCommision) {
        this.saccoCommision = saccoCommision;
    }

    public BigInteger getRetryUtilityCount() {
        return retryUtilityCount;
    }

    public void setRetryUtilityCount(BigInteger retryUtilityCount) {
        this.retryUtilityCount = retryUtilityCount;
    }

    public BigInteger getRetryUtility() {
        return retryUtility;
    }

    public void setRetryUtility(BigInteger retryUtility) {
        this.retryUtility = retryUtility;
    }

    public Date getLastRetryUtilityTime() {
        return lastRetryUtilityTime;
    }

    public void setLastRetryUtilityTime(Date lastRetryUtilityTime) {
        this.lastRetryUtilityTime = lastRetryUtilityTime;
    }

    public String getPaymentReference() {
        return paymentReference;
    }

    public void setPaymentReference(String paymentReference) {
        this.paymentReference = paymentReference;
    }

    public BigInteger getFosaToBankRetryCount() {
        return fosaToBankRetryCount;
    }

    public void setFosaToBankRetryCount(BigInteger fosaToBankRetryCount) {
        this.fosaToBankRetryCount = fosaToBankRetryCount;
    }

    public Date getLastFosaToBankRetryTime() {
        return lastFosaToBankRetryTime;
    }

    public void setLastFosaToBankRetryTime(Date lastFosaToBankRetryTime) {
        this.lastFosaToBankRetryTime = lastFosaToBankRetryTime;
    }

    public String getFosaToBankReference() {
        return fosaToBankReference;
    }

    public void setFosaToBankReference(String fosaToBankReference) {
        this.fosaToBankReference = fosaToBankReference;
    }

    public BigInteger getFosaToBankQueryStatus() {
        return fosaToBankQueryStatus;
    }

    public void setFosaToBankQueryStatus(BigInteger fosaToBankQueryStatus) {
        this.fosaToBankQueryStatus = fosaToBankQueryStatus;
    }
}