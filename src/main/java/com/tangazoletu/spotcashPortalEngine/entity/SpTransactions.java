/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author liam
 */
@Entity
@Table(name = "SP_TRANSACTIONS")
@XmlRootElement
@NamedQueries({
        @NamedQuery(name = "SpTransactions.findAll", query = "SELECT s FROM SpTransactions s"),
        @NamedQuery(name = "SpTransactions.findById", query = "SELECT s FROM SpTransactions s WHERE s.id = :id"),
        @NamedQuery(name = "SpTransactions.findByTrxId", query = "SELECT s FROM SpTransactions s WHERE s.trxId = :trxId"),
        @NamedQuery(name = "SpTransactions.findByOriginalTxnId", query = "SELECT s FROM SpTransactions s WHERE s.originalTxnId = :originalTxnId"),
        @NamedQuery(name = "SpTransactions.findByClientId", query = "SELECT s FROM SpTransactions s WHERE s.clientId = :clientId"),
        @NamedQuery(name = "SpTransactions.findByServiceId", query = "SELECT s FROM SpTransactions s WHERE s.serviceId = :serviceId"),
        @NamedQuery(name = "SpTransactions.findByMsisdn", query = "SELECT s FROM SpTransactions s WHERE s.msisdn = :msisdn"),
        @NamedQuery(name = "SpTransactions.findByAmount", query = "SELECT s FROM SpTransactions s WHERE s.amount = :amount"),
        @NamedQuery(name = "SpTransactions.findBySpotcashCommission", query = "SELECT s FROM SpTransactions s WHERE s.spotcashCommission = :spotcashCommission"),
        @NamedQuery(name = "SpTransactions.findByThirdpartyCharge", query = "SELECT s FROM SpTransactions s WHERE s.thirdpartyCharge = :thirdpartyCharge"),
        @NamedQuery(name = "SpTransactions.findByAmntColOne", query = "SELECT s FROM SpTransactions s WHERE s.amntColOne = :amntColOne"),
        @NamedQuery(name = "SpTransactions.findByAmntColTwo", query = "SELECT s FROM SpTransactions s WHERE s.amntColTwo = :amntColTwo"),
        @NamedQuery(name = "SpTransactions.findByTrxStatus", query = "SELECT s FROM SpTransactions s WHERE s.trxStatus = :trxStatus"),
        @NamedQuery(name = "SpTransactions.findByRespCode", query = "SELECT s FROM SpTransactions s WHERE s.respCode = :respCode"),
        @NamedQuery(name = "SpTransactions.findByDescription", query = "SELECT s FROM SpTransactions s WHERE s.description = :description"),
        @NamedQuery(name = "SpTransactions.findByRefId", query = "SELECT s FROM SpTransactions s WHERE s.refId = :refId"),
        @NamedQuery(name = "SpTransactions.findByCustomerName", query = "SELECT s FROM SpTransactions s WHERE s.customerName = :customerName"),
        @NamedQuery(name = "SpTransactions.findByThirdpartyInfo", query = "SELECT s FROM SpTransactions s WHERE s.thirdpartyInfo = :thirdpartyInfo"),
        @NamedQuery(name = "SpTransactions.findByRequestTime", query = "SELECT s FROM SpTransactions s WHERE s.requestTime = :requestTime"),
        @NamedQuery(name = "SpTransactions.findByRequestRespTime", query = "SELECT s FROM SpTransactions s WHERE s.requestRespTime = :requestRespTime"),
        @NamedQuery(name = "SpTransactions.findByTimeInitiated", query = "SELECT s FROM SpTransactions s WHERE s.timeInitiated = :timeInitiated"),
        @NamedQuery(name = "SpTransactions.findByTimeCompleted", query = "SELECT s FROM SpTransactions s WHERE s.timeCompleted = :timeCompleted"),
        @NamedQuery(name = "SpTransactions.findByAccesschannelId", query = "SELECT s FROM SpTransactions s WHERE s.accesschannelId = :accesschannelId"),
        @NamedQuery(name = "SpTransactions.findByThirdpartySid", query = "SELECT s FROM SpTransactions s WHERE s.thirdpartySid = :thirdpartySid"),
        @NamedQuery(name = "SpTransactions.findByBridgeIp", query = "SELECT s FROM SpTransactions s WHERE s.bridgeIp = :bridgeIp"),
        @NamedQuery(name = "SpTransactions.findByOtherFields", query = "SELECT s FROM SpTransactions s WHERE s.otherFields = :otherFields"),
        @NamedQuery(name = "SpTransactions.findByFailCount", query = "SELECT s FROM SpTransactions s WHERE s.failCount = :failCount"),
        @NamedQuery(name = "SpTransactions.findByIntermediateStatus", query = "SELECT s FROM SpTransactions s WHERE s.intermediateStatus = :intermediateStatus"),
        @NamedQuery(name = "SpTransactions.findBySyncStatus", query = "SELECT s FROM SpTransactions s WHERE s.syncStatus = :syncStatus"),
        @NamedQuery(name = "SpTransactions.findByAgentId", query = "SELECT s FROM SpTransactions s WHERE s.agentId = :agentId"),
        @NamedQuery(name = "SpTransactions.findByAgentStoreId", query = "SELECT s FROM SpTransactions s WHERE s.agentStoreId = :agentStoreId"),
        @NamedQuery(name = "SpTransactions.findByCustBal", query = "SELECT s FROM SpTransactions s WHERE s.custBal = :custBal")})
public class SpTransactions implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    @Size(max = 255)
    @Column(name = "TRX_ID")
    private String trxId;
    @Size(max = 255)
    @Column(name = "ORIGINAL_TXN_ID")
    private String originalTxnId;
    @Column(name = "CLIENT_ID")
    private BigInteger clientId;
    @Column(name = "SERVICE_ID")
    private BigInteger serviceId;
    @Size(max = 255)
    @Column(name = "MSISDN")
    private String msisdn;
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
    @Size(max = 255)
    @Column(name = "DESCRIPTION")
    private String description;
    @Size(max = 255)
    @Column(name = "REF_ID")
    private String refId;
    @Size(max = 255)
    @Column(name = "CUSTOMER_NAME")
    private String customerName;
    @Size(max = 255)
    @Column(name = "THIRDPARTY_INFO")
    private String thirdpartyInfo;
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
    @Size(max = 255)
    @Column(name = "BRIDGE_IP")
    private String bridgeIp;
    @Size(max = 255)
    @Column(name = "OTHER_FIELDS")
    private String otherFields;
    @Column(name = "FAIL_COUNT")
    private BigInteger failCount;
    @Column(name = "INTERMEDIATE_STATUS")
    private BigInteger intermediateStatus;
    @Column(name = "SYNC_STATUS")
    private BigInteger syncStatus;
    @Column(name = "AGENT_ID")
    private BigInteger agentId;
    @Column(name = "AGENT_STORE_ID")
    private BigInteger agentStoreId;
    @Column(name = "CUST_BAL")
    private BigInteger custBal;

    public SpTransactions() {
    }

    public SpTransactions(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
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

    public BigInteger getSyncStatus() {
        return syncStatus;
    }

    public void setSyncStatus(BigInteger syncStatus) {
        this.syncStatus = syncStatus;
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

    public BigInteger getCustBal() {
        return custBal;
    }

    public void setCustBal(BigInteger custBal) {
        this.custBal = custBal;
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
        if (!(object instanceof SpTransactions)) {
            return false;
        }
        SpTransactions other = (SpTransactions) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.tl.spotcash.app.entity.SpTransactions[ id=" + id + " ]";
    }

}
