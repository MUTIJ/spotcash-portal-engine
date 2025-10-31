package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.AllArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 * @author liam
 * @author yeghon
 */
@Entity
@Table(name = "SP_TRANS_TEMP_TABLE")
@XmlRootElement
@AllArgsConstructor
@NamedQueries({
        @NamedQuery(name = "SpTransTempTable.findAll", query = "SELECT s FROM SpTransTempTable s"),
        @NamedQuery(name = "SpTransTempTable.findById", query = "SELECT s FROM SpTransTempTable s WHERE s.id = :id"),
        @NamedQuery(name = "SpTransTempTable.findByTrxId", query = "SELECT s FROM SpTransTempTable s WHERE s.trxId = :trxId"),
        @NamedQuery(name = "SpTransTempTable.findByOriginalTxnId", query = "SELECT s FROM SpTransTempTable s WHERE s.originalTxnId = :originalTxnId"),
        @NamedQuery(name = "SpTransTempTable.findByClientId", query = "SELECT s FROM SpTransTempTable s WHERE s.clientId = :clientId"),
        @NamedQuery(name = "SpTransTempTable.findByServiceId", query = "SELECT s FROM SpTransTempTable s WHERE s.serviceId = :serviceId"),
        @NamedQuery(name = "SpTransTempTable.findByMsisdn", query = "SELECT s FROM SpTransTempTable s WHERE s.msisdn = :msisdn"),
        @NamedQuery(name = "SpTransTempTable.findByAmount", query = "SELECT s FROM SpTransTempTable s WHERE s.amount = :amount"),
        @NamedQuery(name = "SpTransTempTable.findBySpotcashCommission", query = "SELECT s FROM SpTransTempTable s WHERE s.spotcashCommission = :spotcashCommission"),
        @NamedQuery(name = "SpTransTempTable.findByThirdpartyCharge", query = "SELECT s FROM SpTransTempTable s WHERE s.thirdpartyCharge = :thirdpartyCharge"),
        @NamedQuery(name = "SpTransTempTable.findBySaccoCommission", query = "SELECT s FROM SpTransTempTable s WHERE s.saccoCommission = :saccoCommission"),
        @NamedQuery(name = "SpTransTempTable.findByAmntColOne", query = "SELECT s FROM SpTransTempTable s WHERE s.amntColOne = :amntColOne"),
        @NamedQuery(name = "SpTransTempTable.findByAmntColTwo", query = "SELECT s FROM SpTransTempTable s WHERE s.amntColTwo = :amntColTwo"),
        @NamedQuery(name = "SpTransTempTable.findByTrxStatus", query = "SELECT s FROM SpTransTempTable s WHERE s.trxStatus = :trxStatus"),
        @NamedQuery(name = "SpTransTempTable.findByRespCode", query = "SELECT s FROM SpTransTempTable s WHERE s.respCode = :respCode"),
        @NamedQuery(name = "SpTransTempTable.findByDescription", query = "SELECT s FROM SpTransTempTable s WHERE s.description = :description"),
        @NamedQuery(name = "SpTransTempTable.findByRefId", query = "SELECT s FROM SpTransTempTable s WHERE s.refId = :refId"),
        @NamedQuery(name = "SpTransTempTable.findByCustomerName", query = "SELECT s FROM SpTransTempTable s WHERE s.customerName = :customerName"),
        @NamedQuery(name = "SpTransTempTable.findByThirdpartyInfo", query = "SELECT s FROM SpTransTempTable s WHERE s.thirdpartyInfo = :thirdpartyInfo"),
        @NamedQuery(name = "SpTransTempTable.findByRequestTime", query = "SELECT s FROM SpTransTempTable s WHERE s.requestTime = :requestTime"),
        @NamedQuery(name = "SpTransTempTable.findByRequestRespTime", query = "SELECT s FROM SpTransTempTable s WHERE s.requestRespTime = :requestRespTime"),
        @NamedQuery(name = "SpTransTempTable.findByTimeInitiated", query = "SELECT s FROM SpTransTempTable s WHERE s.timeInitiated = :timeInitiated"),
        @NamedQuery(name = "SpTransTempTable.findByTimeCompleted", query = "SELECT s FROM SpTransTempTable s WHERE s.timeCompleted = :timeCompleted"),
        @NamedQuery(name = "SpTransTempTable.findByAccesschannelId", query = "SELECT s FROM SpTransTempTable s WHERE s.accesschannelId = :accesschannelId"),
        @NamedQuery(name = "SpTransTempTable.findByThirdpartySid", query = "SELECT s FROM SpTransTempTable s WHERE s.thirdpartySid = :thirdpartySid"),
        @NamedQuery(name = "SpTransTempTable.findByBridgeIp", query = "SELECT s FROM SpTransTempTable s WHERE s.bridgeIp = :bridgeIp"),
        @NamedQuery(name = "SpTransTempTable.findByOtherFields", query = "SELECT s FROM SpTransTempTable s WHERE s.otherFields = :otherFields"),
        @NamedQuery(name = "SpTransTempTable.findByFailCount", query = "SELECT s FROM SpTransTempTable s WHERE s.failCount = :failCount"),
        @NamedQuery(name = "SpTransTempTable.findByIntermediateStatus", query = "SELECT s FROM SpTransTempTable s WHERE s.intermediateStatus = :intermediateStatus"),
        @NamedQuery(name = "SpTransTempTable.findByTransactionHash", query = "SELECT s FROM SpTransTempTable s WHERE s.transactionHash = :transactionHash"),
        @NamedQuery(name = "SpTransTempTable.findByProcessorFailCount", query = "SELECT s FROM SpTransTempTable s WHERE s.processorFailCount = :processorFailCount"),
        @NamedQuery(name = "SpTransTempTable.findBySyncStatus", query = "SELECT s FROM SpTransTempTable s WHERE s.syncStatus = :syncStatus"),
        @NamedQuery(name = "SpTransTempTable.findByConversationId", query = "SELECT s FROM SpTransTempTable s WHERE s.conversationId = :conversationId"),
        @NamedQuery(name = "SpTransTempTable.findByAgentId", query = "SELECT s FROM SpTransTempTable s WHERE s.agentId = :agentId"),
        @NamedQuery(name = "SpTransTempTable.findByAgentStoreId", query = "SELECT s FROM SpTransTempTable s WHERE s.agentStoreId = :agentStoreId"),
        @NamedQuery(name = "SpTransTempTable.findByCustBal", query = "SELECT s FROM SpTransTempTable s WHERE s.custBal = :custBal")})
public class SpTransTempTable implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_TRANS_TEMP_TABLE_SEQ")
    @SequenceGenerator(name = "SP_TRANS_TEMP_TABLE_SEQ", sequenceName = "SP_TRANS_TEMP_TABLE_SEQ", allocationSize = 1)
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigInteger id;
    @Size(max = 100)
    @Column(name = "TRX_ID")
    private String trxId;
    @Size(max = 20)
    @Column(name = "ORIGINAL_TXN_ID")
    private String originalTxnId;
    @Column(name = "CLIENT_ID")
    private BigInteger clientId;
    @Column(name = "SERVICE_ID")
    private BigInteger serviceId;
    @Size(max = 20)
    @Column(name = "MSISDN")
    private String msisdn;//Phone number used for transactions either to transfer to or from etc
    @Column(name = "SOURCE_MSISDN")
    private String sourceMsisdn;//Who originated the request created on 13/09/2021
    @Column(name = "AMOUNT")
    private BigDecimal amount;
    @Column(name = "SPOTCASH_COMMISSION")
    private BigDecimal spotcashCommission;
    @Column(name = "THIRDPARTY_CHARGE")
    private BigDecimal thirdpartyCharge;
    @Column(name = "AMNT_COL_ONE")
    private BigDecimal amntColOne;
    @Column(name = "AMNT_COL_TWO")
    private BigDecimal amntColTwo;
    @Column(name = "TRX_STATUS")
    private BigInteger trxStatus;
    @Size(max = 255)
    @Column(name = "RESP_CODE")
    private String respCode;
    @Column(name = "DESCRIPTION")
    private String description;
    @Size(max = 50)
    @Column(name = "REF_ID")
    private String refId;
    @Size(max = 100)
    @Column(name = "CUSTOMER_NAME")
    private String customerName;
    @Size(max = 100)
    @Column(name = "THIRDPARTY_INFO")
    private String thirdpartyInfo;
    @Column(name = "ACCOUNT_NUMBER")
    private String accountNumber;
    @Column(name = "TO_ACCOUNT")
    private String toAccount;
    @Column(name = "REQUEST_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date requestTime;
    @Column(name = "REQUEST_RESP_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date requestRespTime;
    @Column(name = "TIME_INITIATED")
    @Temporal(TemporalType.TIMESTAMP)
    private Date timeInitiated;
    @Column(name = "TIME_COMPLETED")
    @Temporal(TemporalType.TIMESTAMP)
    private Date timeCompleted;
    @Column(name = "ACCESSCHANNEL_ID")
    private BigInteger accesschannelId;
    @Column(name = "THIRDPARTY_SID")
    private BigInteger thirdpartySid;
    @Size(max = 20)
    @Column(name = "BRIDGE_IP")
    private String bridgeIp;
    @Size(max = 1024)
    @Column(name = "OTHER_FIELDS")
    private String otherFields;
    @Column(name = "FAIL_COUNT")
    private BigInteger failCount;
    @Column(name = "INTERMEDIATE_STATUS")
    private BigInteger intermediateStatus;
    @Size(max = 100)
    @Column(name = "TRANSACTION_HASH")
    private String transactionHash;
    @Column(name = "PROCESSOR_FAIL_COUNT")
    private Integer processorFailCount;
    @Column(name = "SYNC_STATUS")
    private BigInteger syncStatus;
    @Size(max = 255)
    @Column(name = "CONVERSATION_ID")
    private String conversationId;
    @Column(name = "AGENT_ID")
    private BigInteger agentId;
    @Column(name = "AGENT_STORE_ID")
    private BigInteger agentStoreId;
    @Column(name = "CUST_BAL")
    private BigDecimal custBal;
    @Column(name = "REVERSE")
    private BigInteger reverse;
    @Column(name = "VALIDATE_TRANSACTION")
    private BigInteger validateTransaction;
    @Column(name = "REVERSE_COUNT")
    private BigInteger reverseCount;
    @Column(name = "TRACK_STATUS")
    private BigInteger trackStatus;
    @Column(name = "LAST_REVERSE_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastReverseTime;
    @Column(name = "SACCO_COMMISSION")
    private BigDecimal saccoCommission;
    @Column(name = "RETRY_UTILITY")
    private BigInteger retryUtility;
    @Column(name = "RETRY_UTILITY_COUNT")
    private BigInteger retryUtilityCount;
    @Column(name = "LAST_RETRY_UTILITY_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastRetryUtilityTime;
    @Size(max = 255)
    @Column(name = "PAYMENT_REFERENCE")
    private String paymentReference;
    @Column(name = "RETRY_MPESA_DEPOSIT")
    private BigInteger retryMpesaDeposit;
    @Column(name = "RETRY_MPESA_DEPOSIT_COUNT")
    private BigInteger retryMpesaDepositCount;
    @Column(name = "LAST_RETRY_MPESA_DEPOSIT_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastRetryMpesaDepositTime;
    @Column(name = "REVERSE_STATUS")
    private BigInteger reverseStatus;
    @Column(name = "APPROVE_REVERSAL")
    private BigInteger approveReversal;
    @Column(name = "PROCESSING_FEE")
    private BigDecimal processingFee;
    @Column(name = "EXTRA_DATA")
    private String extraData;
    @Column(name = "VALIDATE_COUNT")
    private BigInteger validateCount;
    @Column(name = "LAST_VALIDATE_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastValidateTime;
    @Column(name="FOSATOBANK_RETRY_COUNT")
    private BigInteger fosaToBankRetryCount;
    @Column(name="LAST_FOSATOBANK_RETRY_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastFosaToBankRetryTime;
    @Column(name="FOSATOBANK_REFERENCE")
    private String fosaToBankReference;
    @Column(name="FOSATOBANK_QUERY_STATUS")
    private BigInteger fosaToBankQueryStatus;
    @Column(name="SOURCE_IP")
    private String sourceIp;
    @Column(name="UNIQUE_MPESA_RECEIPT")
    private String uniqueMpesaReceipt;
    @Column(name="STO_DURATION")
    private String stoDuration;
    @Column(name="STO_FREQUENCY")
    private String stoFrequency;
    @Column(name="STO_TYPE")
    private String stoType;

    @Column(name = "REPAYMENT_PERIOD")
    private BigInteger repaymentPeriod;
    @Column(name = "E_LOAN_CODE")
    private String eloanCode;
    @Column(name = "GUARANTOR_VERIFIED")
    private BigInteger guarantorVerified;
    @Basic
    @Column(name = "NO_OF_GUARANTORS")
    private BigInteger noOfGuarantors;

    @Column(name = "CBS_RESPONSE_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date cbsResponseTime;

    @Column(name = "LOAN_PRODUCT_NAME")
    private String loanProductName;
    @Column(name = "REPAYMENT_FREQUENCY")
    private String repaymentFrequency;

    @Column(name = "ID_TYPE")
    private String idType;

    @Column(name = "ID_NUMBER")
    private String idNumber;

    @Column(name="MPESA_REGISTERED_NAME")
    private String mpesaRegisteredName;

    @Column(name = "LOAN_AMOUNT")
    private BigDecimal loanAmount;

    @Column(name = "ACCOUNT_TYPE")
    private String accountType;

    @Column(name = "LOAN_APPRAISAL_STATUS")
    private  BigInteger loanAppraisalStatus;

    public SpTransTempTable() {
    }

    public SpTransTempTable(String trxId, BigInteger clientId,
                            BigInteger serviceId, String msisdn, BigDecimal amount, BigDecimal spotcashCommission,
                            BigDecimal thirdpartyCharge, BigInteger trxStatus, String description,
                            String refId, String customerName, String accountNumber, String toAccount, Date requestTime,
                            BigInteger accesschannelId, String otherFields, BigInteger intermediateStatus, BigDecimal saccoCommission,
                            String extraData, BigDecimal processingFee, BigInteger failCount, Integer processorFailCount,
                            String paymentReference, BigInteger retryMpesaDepositCount,String idNumber,String idType, String mpesaRegisteredName) {
        this.trxId = trxId;
        this.clientId = clientId;
        this.serviceId = serviceId;
        this.msisdn = msisdn;
        this.amount = amount;
        this.spotcashCommission = spotcashCommission;
        this.thirdpartyCharge = thirdpartyCharge;
        this.trxStatus = trxStatus;
        this.description = description;
        this.refId = refId;
        this.customerName = customerName;
        this.accountNumber = accountNumber;
        this.toAccount = toAccount;
        this.requestTime = requestTime;
        this.accesschannelId = accesschannelId;
        this.otherFields = otherFields;
        this.intermediateStatus = intermediateStatus;
        this.saccoCommission = saccoCommission;
        this.extraData = extraData;
        this.processingFee = processingFee;
        this.failCount = failCount;
        this.processorFailCount = processorFailCount;
        this.paymentReference = paymentReference;
        this.retryMpesaDepositCount = retryMpesaDepositCount;
        this.idType = idType;
        this.idNumber = idNumber;
        this.mpesaRegisteredName = mpesaRegisteredName;
    }

    public SpTransTempTable(String trxId, BigInteger clientId,
                            BigInteger serviceId, String msisdn, BigDecimal amount, BigDecimal spotcashCommission,
                            BigDecimal thirdpartyCharge, BigInteger trxStatus, String description,
                            String refId, String customerName, String accountNumber, String toAccount, Date requestTime,
                            BigInteger accesschannelId, String otherFields, BigInteger intermediateStatus, BigDecimal saccoCommission,
                            String extraData, BigDecimal processingFee, BigInteger failCount, Integer processorFailCount,
                            String paymentReference, BigInteger retryMpesaDepositCount,String idNumber,String idType, BigDecimal loanAmount,String repaymentFrequency,BigInteger guarantorVerified,BigInteger repaymentPeriod,String eloanCode) {
        this.trxId = trxId;
        this.clientId = clientId;
        this.serviceId = serviceId;
        this.msisdn = msisdn;
        this.amount = amount;
        this.spotcashCommission = spotcashCommission;
        this.thirdpartyCharge = thirdpartyCharge;
        this.trxStatus = trxStatus;
        this.description = description;
        this.refId = refId;
        this.customerName = customerName;
        this.accountNumber = accountNumber;
        this.toAccount = toAccount;
        this.requestTime = requestTime;
        this.accesschannelId = accesschannelId;
        this.otherFields = otherFields;
        this.intermediateStatus = intermediateStatus;
        this.saccoCommission = saccoCommission;
        this.extraData = extraData;
        this.processingFee = processingFee;
        this.failCount = failCount;
        this.processorFailCount = processorFailCount;
        this.paymentReference = paymentReference;
        this.retryMpesaDepositCount = retryMpesaDepositCount;
        this.idType = idType;
        this.idNumber = idNumber;
        this.loanAmount = loanAmount;
        this.repaymentFrequency = repaymentFrequency;
        this.guarantorVerified = guarantorVerified;
        this.repaymentPeriod = repaymentPeriod;
        this.eloanCode = eloanCode;
    }

    public String getIdType() {
        return idType;
    }

    public void setIdType(String idType) {
        this.idType = idType;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }

    public SpTransTempTable(BigInteger id) {
        this.id = id;
    }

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

    public String getOriginalTxnId() {
        return originalTxnId;
    }

    public void setOriginalTxnId(String originalTxnId) {
        this.originalTxnId = originalTxnId;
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
    public BigInteger getTrackStatus() {
        return trackStatus;
    }

    public void setTrackStatus(BigInteger trackStatus) {
        this.trackStatus = trackStatus;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getSpotcashCommission() {
        return spotcashCommission;
    }

    public void setSpotcashCommission(BigDecimal spotcashCommission) {
        this.spotcashCommission = spotcashCommission;
    }

    public BigDecimal getThirdpartyCharge() {
        return thirdpartyCharge;
    }

    public void setThirdpartyCharge(BigDecimal thirdpartyCharge) {
        this.thirdpartyCharge = thirdpartyCharge;
    }

    public BigDecimal getAmntColOne() {
        return amntColOne;
    }

    public void setAmntColOne(BigDecimal amntColOne) {
        this.amntColOne = amntColOne;
    }

    public BigDecimal getAmntColTwo() {
        return amntColTwo;
    }

    public void setAmntColTwo(BigDecimal amntColTwo) {
        this.amntColTwo = amntColTwo;
    }

    public BigInteger getTrxStatus() {
        return trxStatus;
    }

    public void setTrxStatus(BigInteger trxStatus) {
        this.trxStatus = trxStatus;
    }

    public String getRespCode() {
        return respCode;
    }

    public void setRespCode(String respCode) {
        this.respCode = respCode;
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

    public String getThirdpartyInfo() {
        return thirdpartyInfo;
    }

    public void setThirdpartyInfo(String thirdpartyInfo) {
        this.thirdpartyInfo = thirdpartyInfo;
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

    public Date getTimeInitiated() {
        return timeInitiated;
    }

    public void setTimeInitiated(Date timeInitiated) {
        this.timeInitiated = timeInitiated;
    }

    public Date getTimeCompleted() {
        return timeCompleted;
    }

    public void setTimeCompleted(Date timeCompleted) {
        this.timeCompleted = timeCompleted;
    }

    public BigInteger getAccesschannelId() {
        return accesschannelId;
    }

    public void setAccesschannelId(BigInteger accesschannelId) {
        this.accesschannelId = accesschannelId;
    }

    public BigInteger getThirdpartySid() {
        return thirdpartySid;
    }

    public void setThirdpartySid(BigInteger thirdpartySid) {
        this.thirdpartySid = thirdpartySid;
    }

    public String getBridgeIp() {
        return bridgeIp;
    }

    public void setBridgeIp(String bridgeIp) {
        this.bridgeIp = bridgeIp;
    }

    public String getOtherFields() {
        return otherFields;
    }

    public void setOtherFields(String otherFields) {
        this.otherFields = otherFields;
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

    public Integer getProcessorFailCount() {
        return processorFailCount;
    }

    public void setProcessorFailCount(Integer processorFailCount) {
        this.processorFailCount = processorFailCount;
    }

    public BigInteger getSyncStatus() {
        return syncStatus;
    }

    public void setSyncStatus(BigInteger syncStatus) {
        this.syncStatus = syncStatus;
    }

    public String getConversationId() {
        return conversationId;
    }

    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }

    public BigInteger getAgentId() {
        return agentId;
    }

    public void setAgentId(BigInteger agentId) {
        this.agentId = agentId;
    }

    public BigInteger getAgentStoreId() {
        return agentStoreId;
    }

    public void setAgentStoreId(BigInteger agentStoreId) {
        this.agentStoreId = agentStoreId;
    }

    public BigDecimal getCustBal() {
        return custBal;
    }

    public void setCustBal(BigDecimal custBal) {
        this.custBal = custBal;
    }

    public BigInteger getReverse() {
        return reverse;
    }

    public void setReverse(BigInteger reverse) {
        this.reverse = reverse;
    }

    public BigInteger getValidateTransaction() {
        return validateTransaction;
    }

    public void setValidateTransaction(BigInteger validateTransaction) {
        this.validateTransaction = validateTransaction;
    }

    public BigInteger getReverseCount() {
        return reverseCount;
    }

    public void setReverseCount(BigInteger reverseCount) {
        this.reverseCount = reverseCount;
    }

    public Date getLastReverseTime() {
        return lastReverseTime;
    }

    public void setLastReverseTime(Date lastReverseTime) {
        this.lastReverseTime = lastReverseTime;
    }

    public BigDecimal getSaccoCommission() {
        return saccoCommission;
    }

    public void setSaccoCommission(BigDecimal saccoCommission) {
        this.saccoCommission = saccoCommission;
    }

    public BigInteger getRetryUtility() {
        return retryUtility;
    }

    public void setRetryUtility(BigInteger retryUtility) {
        this.retryUtility = retryUtility;
    }

    public BigInteger getRetryUtilityCount() {
        return retryUtilityCount;
    }

    public void setRetryUtilityCount(BigInteger retryUtilityCount) {
        this.retryUtilityCount = retryUtilityCount;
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

    public BigInteger getReverseStatus() {
        return reverseStatus;
    }

    public void setReverseStatus(BigInteger reverseStatus) {
        this.reverseStatus = reverseStatus;
    }

    public BigInteger getRetryMpesaDeposit() {
        return this.retryMpesaDeposit;
    }

    public void setRetryMpesaDeposit(BigInteger retryMpesaDeposit) {
        this.retryMpesaDeposit = retryMpesaDeposit;
    }

    public BigInteger getRetryMpesaDepositCount() {
        return this.retryMpesaDepositCount;
    }

    public void setRetryMpesaDepositCount(BigInteger retryMpesaDepositCount) {
        this.retryMpesaDepositCount = retryMpesaDepositCount;
    }

    public Date getLastRetryMpesaDepositTime() {
        return this.lastRetryMpesaDepositTime;
    }

    public void setLastRetryMpesaDepositTime(Date lastRetryMpesaDepositTime) {
        this.lastRetryMpesaDepositTime = lastRetryMpesaDepositTime;
    }

    public String getAccountNumber() {
        return this.accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getToAccount() {
        return this.toAccount;
    }

    public void setToAccount(String toAccount) {
        this.toAccount = toAccount;
    }

    public BigInteger getApproveReversal() {
        return approveReversal;
    }

    public void setApproveReversal(BigInteger approveReversal) {
        this.approveReversal = approveReversal;
    }

    public BigDecimal getProcessingFee() {
        return processingFee;
    }

    public void setProcessingFee(BigDecimal processingFee) {
        this.processingFee = processingFee;
    }

    public String getExtraData() {
        return extraData;
    }

    public void setExtraData(String extraData) {
        this.extraData = extraData;
    }

    public BigInteger getValidateCount() {
        return this.validateCount;
    }

    public void setValidateCount(BigInteger validateCount) {
        this.validateCount = validateCount;
    }

    public Date getLastValidateTime() {
        return this.lastValidateTime;
    }

    public void setLastValidateTime(Date lastValidateTime) {
        this.lastValidateTime = lastValidateTime;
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

    public String getUniqueMpesaReceipt() {
        return uniqueMpesaReceipt;
    }

    public void setUniqueMpesaReceipt(String uniqueMpesaReceipt) {
        this.uniqueMpesaReceipt = uniqueMpesaReceipt;
    }

    public Date getCbsResponseTime() {
        return cbsResponseTime;
    }

    public void setCbsResponseTime(Date cbsResponseTime) {
        this.cbsResponseTime = cbsResponseTime;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof SpTransTempTable)) {
            return false;
        }
        SpTransTempTable other = (SpTransTempTable) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    public String getSourceMsisdn() {
        return sourceMsisdn;
    }

    public void setSourceMsisdn(String sourceMsisdn) {
        this.sourceMsisdn = sourceMsisdn;
    }

    public BigInteger getFosaToBankQueryStatus() {
        return fosaToBankQueryStatus;
    }

    public void setFosaToBankQueryStatus(BigInteger fosaToBankQueryStatus) {
        this.fosaToBankQueryStatus = fosaToBankQueryStatus;
    }

    public String getSourceIp() {
        return sourceIp;
    }

    public void setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
    }

    public BigInteger getRepaymentPeriod() {
        return repaymentPeriod;
    }

    public void setRepaymentPeriod(BigInteger repaymentPeriod) {
        this.repaymentPeriod = repaymentPeriod;
    }

    public String getStoDuration() {
        return stoDuration;
    }

    public void setStoDuration(String stoDuration) {
        this.stoDuration = stoDuration;
    }

    public String getEloanCode() {
        return eloanCode;
    }

    public void setEloanCode(String eloanCode) {
        this.eloanCode = eloanCode;
    }

    public BigInteger getGuarantorVerified() {
        return guarantorVerified;
    }

    public void setGuarantorVerified(BigInteger guarantorVerified) {
        this.guarantorVerified = guarantorVerified;
    }

    public String getStoFrequency() {
        return stoFrequency;
    }

    public void setStoFrequency(String stoFrequency) {
        this.stoFrequency = stoFrequency;
    }

    public String getStoType() {
        return stoType;
    }

    public void setStoType(String stoType) {
        this.stoType = stoType;
    }

    public String getMpesaRegisteredName() { return mpesaRegisteredName; }

    public void setMpesaRegisteredName(String mpesaRegisteredName) { this.mpesaRegisteredName = mpesaRegisteredName; }

    public BigInteger getLoanAppraisalStatus() {
        return loanAppraisalStatus;
    }

    public void setLoanAppraisalStatus(BigInteger loanAppraisalStatus) {
        this.loanAppraisalStatus = loanAppraisalStatus;
    }

    @Override
    public String toString() {
        return "SpTransTempTable{" +
                "id=" + id +
                ", trxId='" + trxId + '\'' +
                ", originalTxnId='" + originalTxnId + '\'' +
                ", clientId=" + clientId +
                ", serviceId=" + serviceId +
                ", msisdn='" + msisdn + '\'' +
                ", amount=" + amount +
                ", spotcashCommission=" + spotcashCommission +
                ", thirdpartyCharge=" + thirdpartyCharge +
                ", amntColOne=" + amntColOne +
                ", amntColTwo=" + amntColTwo +
                ", trxStatus=" + trxStatus +
                ", respCode='" + respCode + '\'' +
                ", description='" + description + '\'' +
                ", refId='" + refId + '\'' +
                ", customerName='" + customerName + '\'' +
                ", thirdpartyInfo='" + thirdpartyInfo + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                ", requestTime=" + requestTime +
                ", requestRespTime=" + requestRespTime +
                ", timeInitiated=" + timeInitiated +
                ", timeCompleted=" + timeCompleted +
                ", accesschannelId=" + accesschannelId +
                ", thirdpartySid=" + thirdpartySid +
                ", bridgeIp='" + bridgeIp + '\'' +
                ", otherFields='" + otherFields + '\'' +
                ", failCount=" + failCount +
                ", intermediateStatus=" + intermediateStatus +
                ", transactionHash='" + transactionHash + '\'' +
                ", processorFailCount=" + processorFailCount +
                ", syncStatus=" + syncStatus +
                ", conversationId='" + conversationId + '\'' +
                ", agentId=" + agentId +
                ", agentStoreId=" + agentStoreId +
                ", custBal=" + custBal +
                ", reverse=" + reverse +
                ", validateTransaction=" + validateTransaction +
                ", reverseCount=" + reverseCount +
                ", lastReverseTime=" + lastReverseTime +
                ", saccoCommission=" + saccoCommission +
                ", retryUtility=" + retryUtility +
                ", retryUtilityCount=" + retryUtilityCount +
                ", lastRetryUtilityTime=" + lastRetryUtilityTime +
                ", paymentReference='" + paymentReference + '\'' +
                ", retryMpesaDeposit=" + retryMpesaDeposit +
                ", retryMpesaDepositCount=" + retryMpesaDepositCount +
                ", lastRetryMpesaDepositTime=" + lastRetryMpesaDepositTime +
                ", validateCount=" + validateCount +
                ", lastValidateTime=" + lastValidateTime +
                ", reverseStatus=" + reverseStatus +
                ", approveReversal=" + approveReversal +
                ", processingFee=" + processingFee +
                ", extraData='" + extraData + '\'' +
                '}';
    }

    public BigInteger getNoOfGuarantors() {
        return noOfGuarantors;
    }

    public void setNoOfGuarantors(BigInteger noOfGuarantors) {
        this.noOfGuarantors = noOfGuarantors;
    }

    public String getLoanProductName() {
        return loanProductName;
    }

    public void setLoanProductName(String loanProductName) {
        this.loanProductName = loanProductName;
    }

    public String getRepaymentFrequency() {
        return repaymentFrequency;
    }

    public void setRepaymentFrequency(String repaymentFrequency) {
        this.repaymentFrequency = repaymentFrequency;
    }

    public BigDecimal getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(BigDecimal loanAmount) {
        this.loanAmount = loanAmount;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
}