package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.xml.bind.annotation.XmlRootElement;
import java.math.BigInteger;
import java.util.Date;
import java.util.Objects;

@Entity
@Table(name = "SP_GROUP_WITHDRAWAL")
@XmlRootElement
@NamedQueries({
        @NamedQuery(name = "SpGroupWithdrawalEntity.updateSignatoryDescriptionById", query = "UPDATE SpGroupWithdrawalEntity SET description = :description WHERE id = :id"),
        @NamedQuery(name = "SpGroupWithdrawalEntity.updateSignatoryCodeById", query = "UPDATE SpGroupWithdrawalEntity SET ackCode = :ackCode, lastRemTime  = current_timestamp WHERE id = :id"),
        @NamedQuery(name = "SpGroupWithdrawalEntity.updateSignatoryResponseById", query = "UPDATE SpGroupWithdrawalEntity  SET ackResponse = :ackResponse, ackReceiptTime = current_timestamp WHERE id = :id "),
        @NamedQuery(name = "SpGroupWithdrawalEntity.updateSignatoryCountById", query = "UPDATE SpGroupWithdrawalEntity  SET counter = :counter, lastRemTime  = current_timestamp WHERE id = :id"),
})
public class SpGroupWithdrawalEntity {

    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_GROUP_WITHDRAWAL_SEQ")
    @SequenceGenerator(name = "SP_GROUP_WITHDRAWAL_SEQ", sequenceName = "SP_GROUP_WITHDRAWAL_SEQ", allocationSize = 1)
    @Id
    @Column(name = "ID")
    private BigInteger id;
    @Basic
    @Column(name = "TRX_ID")
    private String trxId;
    @Basic
    @Column(name = "MSISDN")
    private String msisdn;
    @Basic
    @Column(name = "ACK_RESPONSE")
    private BigInteger ackResponse;
    @Basic
    @Column(name = "DESCRIPTION")
    private String description;
    @Basic
    @Column(name = "ACK_CODE")
    private String ackCode;
    @Basic
    @Column(name = "MESSAGE_REQUEST_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date messageRequestTime;
    @Basic
    @Column(name = "ACK_RECEIPT_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date ackReceiptTime;

    @Basic
    @Column(name = "LAST_REM_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastRemTime;

    @Basic
    @Column(name = "COUNT")
    private BigInteger counter;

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

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public BigInteger getAckResponse() {
        return ackResponse;
    }

    public void setAckResponse(BigInteger ackResponse) {
        this.ackResponse = ackResponse;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAckCode() {
        return ackCode;
    }

    public void setAckCode(String ackCode) {
        this.ackCode = ackCode;
    }

    public Date getMessageRequestTime() {
        return messageRequestTime;
    }

    public void setMessageRequestTime(Date messageRequestTime) {
        this.messageRequestTime = messageRequestTime;
    }

    public Date getAckReceiptTime() {
        return ackReceiptTime;
    }

    public void setAckReceiptTime(Date ackReceiptTime) {
        this.ackReceiptTime = ackReceiptTime;
    }

    public Date getLastRemTime() {
        return lastRemTime;
    }

    public void setLastRemTime(Date lastRemTime) {
        this.lastRemTime = lastRemTime;
    }

    public BigInteger getCount() {
        return counter;
    }

    public void setCount(BigInteger counter) {
        this.counter = counter;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SpGroupWithdrawalEntity that = (SpGroupWithdrawalEntity) o;
        return Objects.equals(id, that.id) && Objects.equals(trxId, that.trxId) && Objects.equals(msisdn, that.msisdn) && Objects.equals(ackResponse, that.ackResponse) && Objects.equals(description, that.description) && Objects.equals(ackCode, that.ackCode) && Objects.equals(messageRequestTime, that.messageRequestTime) && Objects.equals(ackReceiptTime, that.ackReceiptTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, trxId, msisdn, ackResponse, description, ackCode, messageRequestTime, ackReceiptTime);
    }
}
