package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Timestamp;
import java.util.Objects;

@Entity
@Table(name = "SP_OTP_LOGS")
public class SpOtpLogs {
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_OTP_LOGS_SEQ")
    @SequenceGenerator(name = "SP_OTP_LOGS_SEQ", sequenceName = "SP_OTP_LOGS_SEQ", allocationSize = 1)
    private BigDecimal id;
    @Basic
    @Column(name = "MESSAGE_TYPE")
    private String messageType;
    @Basic
    @Column(name = "TRX_ID")
    private String trxId;
    @Basic
    @Column(name = "CLIENT_ID")
    private Integer clientId;
    @Basic
    @Column(name = "SERVICE_ID")
    private Integer serviceId;
    @Basic
    @Column(name = "MSISDN")
    private String msisdn;
    @Basic
    @Column(name = "STATUS")
    private Integer status;
    @Basic
    @Column(name = "DATE_TIME")
    private Timestamp dateTime;
    @Basic
    @Column(name = "SMS_EMAIL")
    private String smsEmail;
    @Basic
    @Column(name = "EMAIL")
    private String email;
    @Basic
    @Column(name = "SENDER")
    private String sender;
    @Basic
    @Column(name = "AGENT_ID")
    private Integer agentId;
    @Basic
    @Column(name = "AGENT_STORE_ID")
    private Integer agentStoreId;
    @Basic
    @Column(name = "SEND_RECEIPT")
    private BigInteger sendReceipt;
    @Basic
    @Column(name = "MAIL_MSG")
    private String mailMsg;
    @Basic
    @Column(name = "MESSAGE")
    private String message;
    @Basic
    @Column(name = "LAST_RETRY_TIME")
    private Timestamp lastRetryTime;
    @Basic
    @Column(name = "RETRY_SEND")
    private BigInteger retrySend;
    @Basic
    @Column(name = "RETRY_COUNT")
    private BigInteger retryCount;
    @Basic
    @Column(name = "FETCH_RECEIPT_URL")
    private Long fetchReceiptUrl;

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }

    public String getTrxId() {
        return trxId;
    }

    public void setTrxId(String trxId) {
        this.trxId = trxId;
    }

    public Integer getClientId() {
        return clientId;
    }

    public void setClientId(Integer clientId) {
        this.clientId = clientId;
    }

    public Integer getServiceId() {
        return serviceId;
    }

    public void setServiceId(Integer serviceId) {
        this.serviceId = serviceId;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Timestamp getDateTime() {
        return dateTime;
    }

    public void setDateTime(Timestamp dateTime) {
        this.dateTime = dateTime;
    }

    public String getSmsEmail() {
        return smsEmail;
    }

    public void setSmsEmail(String smsEmail) {
        this.smsEmail = smsEmail;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public Integer getAgentId() {
        return agentId;
    }

    public void setAgentId(Integer agentId) {
        this.agentId = agentId;
    }

    public Integer getAgentStoreId() {
        return agentStoreId;
    }

    public void setAgentStoreId(Integer agentStoreId) {
        this.agentStoreId = agentStoreId;
    }

    public BigInteger getSendReceipt() {
        return sendReceipt;
    }

    public void setSendReceipt(BigInteger sendReceipt) {
        this.sendReceipt = sendReceipt;
    }

    public String getMailMsg() {
        return mailMsg;
    }

    public void setMailMsg(String mailMsg) {
        this.mailMsg = mailMsg;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Timestamp getLastRetryTime() {
        return lastRetryTime;
    }

    public void setLastRetryTime(Timestamp lastRetryTime) {
        this.lastRetryTime = lastRetryTime;
    }

    public BigInteger getRetrySend() {
        return retrySend;
    }

    public void setRetrySend(BigInteger retrySend) {
        this.retrySend = retrySend;
    }

    public BigInteger getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(BigInteger retryCount) {
        this.retryCount = retryCount;
    }

    public Long getFetchReceiptUrl() {
        return fetchReceiptUrl;
    }

    public void setFetchReceiptUrl(Long fetchReceiptUrl) {
        this.fetchReceiptUrl = fetchReceiptUrl;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SpOtpLogs spOtpLogs = (SpOtpLogs) o;
        return Objects.equals(id, spOtpLogs.id) && Objects.equals(messageType, spOtpLogs.messageType) && Objects.equals(trxId, spOtpLogs.trxId) && Objects.equals(clientId, spOtpLogs.clientId) && Objects.equals(serviceId, spOtpLogs.serviceId) && Objects.equals(msisdn, spOtpLogs.msisdn) && Objects.equals(status, spOtpLogs.status) && Objects.equals(dateTime, spOtpLogs.dateTime) && Objects.equals(smsEmail, spOtpLogs.smsEmail) && Objects.equals(email, spOtpLogs.email) && Objects.equals(sender, spOtpLogs.sender) && Objects.equals(agentId, spOtpLogs.agentId) && Objects.equals(agentStoreId, spOtpLogs.agentStoreId) && Objects.equals(sendReceipt, spOtpLogs.sendReceipt) && Objects.equals(mailMsg, spOtpLogs.mailMsg) && Objects.equals(message, spOtpLogs.message) && Objects.equals(lastRetryTime, spOtpLogs.lastRetryTime) && Objects.equals(retrySend, spOtpLogs.retrySend) && Objects.equals(retryCount, spOtpLogs.retryCount) && Objects.equals(fetchReceiptUrl, spOtpLogs.fetchReceiptUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, messageType, trxId, clientId, serviceId, msisdn, status, dateTime, smsEmail, email, sender, agentId, agentStoreId, sendReceipt, mailMsg, message, lastRetryTime, retrySend, retryCount, fetchReceiptUrl);
    }
}
