package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@XmlRootElement
@NamedQueries({
       @NamedQuery(name = "SpPendingJointWithdrawals.findByTrxIdIn", query = "select s from SpPendingJointWithdrawals s where s.trxId in :trxId")
})
@Table(name = "SP_PENDING_JOINT_WITHDRAWALS")
public class SpPendingJointWithdrawals {
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "TRX_ID")
    private String trxId;
    @Basic
    @Column(name = "CLIENT_ID")
    private Integer clientId;
    @Basic
    @Column(name = "AMOUNT")
    private BigDecimal amount;
    @Basic
    @Column(name = "MSISDN")
    private String msisdn;

    @Column(name = "ACCOUNT_NUMBER")
    private String accountNumber;

    @Column(name = "REQUEST_TIME")
    private String requestTime;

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

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getRequestTime() {
        return requestTime;
    }

    public void setRequestTime(String requestTime) {
        this.requestTime = requestTime;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SpPendingJointWithdrawals that = (SpPendingJointWithdrawals) o;
        return Objects.equals(trxId, that.trxId) && Objects.equals(clientId, that.clientId) && Objects.equals(amount, that.amount) && Objects.equals(msisdn, that.msisdn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(trxId, clientId, amount, msisdn);
    }
}
