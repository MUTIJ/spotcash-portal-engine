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
 * @author mwendwakelvin
 */
@Entity
@Table(name = "MPESA_REVERSAL_TRANSACTIONS")
@XmlRootElement
@NamedQueries({
        @NamedQuery(name = "MpesaReversalTransactions.findAll", query = "SELECT s FROM MpesaReversalTransactions s"),
        @NamedQuery(name = "MpesaReversalTransactions.findById", query = "SELECT s FROM MpesaReversalTransactions s WHERE s.id = :id"),
        @NamedQuery(name = "MpesaReversalTransactions.findByTrxId", query = "SELECT s FROM MpesaReversalTransactions s WHERE s.trxId = :trxId"),
        @NamedQuery(name = "MpesaReversalTransactions.findByOriginalTxnId", query = "SELECT s FROM MpesaReversalTransactions s WHERE s.originalTxnId = :originalTxnId"),
        @NamedQuery(name = "MpesaReversalTransactions.findByClientId", query = "SELECT s FROM MpesaReversalTransactions s WHERE s.clientId = :clientId"),
        @NamedQuery(name = "MpesaReversalTransactions.findByServiceId", query = "SELECT s FROM MpesaReversalTransactions s WHERE s.serviceId = :serviceId"),
        @NamedQuery(name = "MpesaReversalTransactions.findByMsisdn", query = "SELECT s FROM MpesaReversalTransactions s WHERE s.msisdn = :msisdn"),
        @NamedQuery(name = "MpesaReversalTransactions.findByAmount", query = "SELECT s FROM MpesaReversalTransactions s WHERE s.amount = :amount"),
        @NamedQuery(name = "MpesaReversalTransactions.findBySpotcashCommission", query = "SELECT s FROM MpesaReversalTransactions s WHERE s.spotcashCommission = :spotcashCommission"),
        @NamedQuery(name = "MpesaReversalTransactions.findByThirdpartyCharge", query = "SELECT s FROM MpesaReversalTransactions s WHERE s.thirdpartyCharge = :thirdpartyCharge"),
        @NamedQuery(name = "MpesaReversalTransactions.findByTrxStatus", query = "SELECT s FROM MpesaReversalTransactions s WHERE s.trxStatus = :trxStatus"),
        @NamedQuery(name = "MpesaReversalTransactions.findByRespCode", query = "SELECT s FROM MpesaReversalTransactions s WHERE s.respCode = :respCode"),
        @NamedQuery(name = "MpesaReversalTransactions.findByIntermediateStatus", query = "SELECT s FROM MpesaReversalTransactions s WHERE s.intermediateStatus = :intermediateStatus"),
        @NamedQuery(name = "MpesaReversalTransactions.findByTransactionHash", query = "SELECT s FROM MpesaReversalTransactions s WHERE s.transactionHash = :transactionHash"),
        @NamedQuery(name = "MpesaReversalTransactions.findByProcessorFailCount", query = "SELECT s FROM MpesaReversalTransactions s WHERE s.processorFailCount = :processorFailCount")})
public class MpesaReversalTransactions implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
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
    private String msisdn;
    @Column(name = "AMOUNT")
    private BigDecimal amount;
    @Column(name = "SPOTCASH_COMMISSION")
    private BigDecimal spotcashCommission;
    @Column(name = "THIRDPARTY_CHARGE")
    private BigDecimal thirdpartyCharge;
    @Column(name = "TRX_STATUS")
    private BigInteger trxStatus;
    @Size(max = 255)
    @Column(name = "RESP_CODE")
    private String respCode;
    @Column(name = "INTERMEDIATE_STATUS")
    private BigInteger intermediateStatus;
    @Size(max = 100)
    @Column(name = "TRANSACTION_HASH")
    private String transactionHash;
    @Column(name = "PROCESSOR_FAIL_COUNT")
    private Integer processorFailCount;
    @Column(name = "REVERSE")
    private BigInteger reverse;
    @Column(name = "REVERSE_STATUS")
    private BigInteger reverseStatus;
    @Column(name = "REVERSE_COUNT")
    private BigInteger reverseCount;
    @Column(name = "LAST_REVERSE_TIME")
    private Date lastReverseTime;

    public MpesaReversalTransactions() {
    }

    public MpesaReversalTransactions(BigInteger id) {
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

    public BigInteger getReverse() {
        return reverse;
    }

    public void setReverse(BigInteger reverse) {
        this.reverse = reverse;
    }

    public BigInteger getReverseStatus() {
        return reverseStatus;
    }

    public void setReverseStatus(BigInteger reverseStatus) {
        this.reverseStatus = reverseStatus;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MpesaReversalTransactions)) {
            return false;
        }
        MpesaReversalTransactions other = (MpesaReversalTransactions) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.tl.spotcash.app.entity.MpesaReversalTransactions[ id=" + id + " ]";
    }
}