package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/*
 * Created on 3/19/21
 * Author YeghonHaron
 */
@Entity
@XmlRootElement
@Table(name = "SP_REVERSE_TO_MPESA")
@NamedQueries({
        @NamedQuery(name = "SpReverseToMpesa.findAll", query = "SELECT s FROM SpReverseToMpesa s"),
        @NamedQuery(name = "SpReverseToMpesa.findId", query = "SELECT s FROM SpReverseToMpesa s WHERE s.id = :id"),
        @NamedQuery(name = "SpReverseToMpesa.findMsisdn", query = "SELECT s FROM SpReverseToMpesa s WHERE s.msisdn = :msisdn"),
        @NamedQuery(name = "SpReverseToMpesa.findThirdPartyId", query = "SELECT s FROM SpReverseToMpesa s WHERE s.thirdPartyId = :thirdPartyId"),
        @NamedQuery(name = "SpReverseToMpesa.findOrigConversationId", query = "SELECT s FROM SpReverseToMpesa s WHERE s.origConversationId = :origConversationId")
})
public class SpReverseToMpesa implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_REVERSE_TO_MPESA_SEQ")
    @SequenceGenerator(name = "SP_REVERSE_TO_MPESA_SEQ", sequenceName = "SP_REVERSE_TO_MPESA_SEQ", allocationSize = 1)
    @Column(name = "ID")
    @Basic
    @NotNull
    private BigDecimal Id;
    @Column(name = "MSISDN")
    private String msisdn;
    @Column(name = "THIRD_PARTY_ID")
    private String thirdPartyId;
    @Column(name = "MPESA_REFERENCE")
    private String mpesaReceipt;
    @Column(name = "CALLBACK_URL")
    private String callbackUrl;
    @Column(name = "COMMAND_ID")
    private String commandId;
    @Column(name = "SHORT_CODE")
    private String shortCode;
    @Column(name = "ORIGIN_CONVERSATION_ID")
    private String origConversationId;
    @Column(name = "STATUS")
    private BigInteger status;
    @Column(name = "LAST_STATUS_CHECK_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastStatusCheckTime;
    @Column(name = "STATUS_QUERY_COUNT")
    private BigInteger statusQueryCount;


    public BigDecimal getId() {
        return Id;
    }

    public void setId(BigDecimal id) {
        Id = id;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getThirdPartyId() {
        return thirdPartyId;
    }

    public void setThirdPartyId(String thirdPartyId) {
        this.thirdPartyId = thirdPartyId;
    }

    public String getMpesaReceipt() {
        return mpesaReceipt;
    }

    public void setMpesaReceipt(String mpesaReceipt) {
        this.mpesaReceipt = mpesaReceipt;
    }

    public String getCallbackUrl() {
        return callbackUrl;
    }

    public void setCallbackUrl(String callbackUrl) {
        this.callbackUrl = callbackUrl;
    }

    public String getCommandId() {
        return commandId;
    }

    public void setCommandId(String commandId) {
        this.commandId = commandId;
    }

    public String getShortCode() {
        return shortCode;
    }

    public void setShortCode(String shortCode) {
        this.shortCode = shortCode;
    }

    public String getOrigConversationId() {
        return origConversationId;
    }

    public void setOrigConversationId(String origConversationId) {
        this.origConversationId = origConversationId;
    }

    public BigInteger getStatus() {
        return status;
    }

    public void setStatus(BigInteger status) {
        this.status = status;
    }

    public Date getLastStatusCheckTime() {
        return lastStatusCheckTime;
    }

    public void setLastStatusCheckTime(Date lastStatusCheckTime) {
        this.lastStatusCheckTime = lastStatusCheckTime;
    }

    public BigInteger getStatusQueryCount() {
        return statusQueryCount;
    }

    public void setStatusQueryCount(BigInteger statusQueryCount) {
        this.statusQueryCount = statusQueryCount;
    }
}