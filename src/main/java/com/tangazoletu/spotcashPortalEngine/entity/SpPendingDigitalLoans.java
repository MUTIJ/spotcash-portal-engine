package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import java.math.BigDecimal;
import java.math.BigInteger;


/**
 *
 * @author evans.kimeli
 */
@Entity
@XmlRootElement
@NamedQueries({
        @NamedQuery(name = "SpPendingDigitalLoans.findAll", query = "SELECT s FROM SpPendingDigitalLoans s"),
        @NamedQuery(name = "SpPendingDigitalLoans.findByMsisdnEquals", query = "select s from SpPendingDigitalLoans s where s.msisdn = :msisdn")
})
@Table(name = "SP_PENDING_DIGITAL_LOANS")
public class SpPendingDigitalLoans {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "TRX_ID")
    private String trxId;

    @Column(name = "CLIENT_ID")
    private BigInteger clientId;

    @Column(name = "AMOUNT")
    private BigDecimal amount;

    @Size(max = 10)
    @Column(name = "REPAYMENT_FREQUENCY")
    private String repaymentFrequency;

    @Column(name = "REPAYMENT_PERIOD")
    private BigInteger  repaymentPeriod;

    @Column(name = "E_LOAN_CODE")
    private String  eLoanCode;

    @Column(name = "MSISDN")
    private String  msisdn;

    public String getTrxId() {
        return trxId;
    }

    public void setTrxId(String trxId) {
        this.trxId = trxId;
    }

    public BigInteger getClientId() {
        return clientId;
    }

    public void setClientId(BigInteger clientId) {
        this.clientId = clientId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getRepaymentFrequency() {
        return repaymentFrequency;
    }

    public void setRepaymentFrequency(String repaymentFrequency) {
        this.repaymentFrequency = repaymentFrequency;
    }

    public BigInteger getRepaymentPeriod() {
        return repaymentPeriod;
    }

    public void setRepaymentPeriod(BigInteger repaymentPeriod) {
        this.repaymentPeriod = repaymentPeriod;
    }

    public String geteLoanCode() {
        return eLoanCode;
    }

    public void seteLoanCode(String eLoanCode) {
        this.eLoanCode = eLoanCode;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }
}
