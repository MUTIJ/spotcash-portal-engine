package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author evans.kimeli
 */
@Entity
@Table(name = "SP_LOAN_GUARANTORS")
@XmlRootElement
@NamedQueries({
        @NamedQuery(name = "SpLoanGuarantors.getGuarantorAckByTrxId", query = "SELECT COUNT(s) FROM  SpLoanGuarantors s WHERE s.trxId = :trxId and s.ackResponse =:ackResponse"),
        @NamedQuery(name = "SpLoanGuarantors.updateGuarantorByTrxId", query = "UPDATE SpLoanGuarantors SET ackResponse = :ackResponse WHERE trxId = :trxId and  msisdn =:msisdn"),
        @NamedQuery(name = "SpLoanGuarantors.updateGuarantorByMsisdn", query = "UPDATE SpLoanGuarantors SET description = :description , ackResponse = :ackResponse, ackReceiptTime = current_timestamp WHERE trxId = :trxId and  msisdn =:msisdn"),
        @NamedQuery(name = "SpLoanGuarantors.findDistinctByMsisdnEqualsIgnoreCaseAndAckResponseIsNull", query = "select distinct s from SpLoanGuarantors s where upper(s.msisdn) = upper(:msisdn) and s.ackResponse is null"),
        @NamedQuery(name = "SpLoanGuarantors.findByMsisdnEqualsAndAckResponseIsNullAndAckCodeIsNotNull", query = "select s from SpLoanGuarantors s where s.msisdn = :msisdn and s.ackResponse is null and s.ackCode is not null"),
        @NamedQuery(name = "SpLoanGuarantors.updateAckCodeByTrxIdEqualsAndMsisdnEquals", query = "update SpLoanGuarantors s set s.ackCode = :ackCode where s.trxId = :trxId and s.msisdn = :msisdn")
})


public class SpLoanGuarantors {
    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_LOAN_GUARANTORS_SEQ")
    @SequenceGenerator(name = "SP_LOAN_GUARANTORS_SEQ", sequenceName = "SP_LOAN_GUARANTORS_SEQ", allocationSize = 1)
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "TRX_ID")
    private String trxId;
    @Size(max = 200)
    @Column(name = "MSISDN")
    private String msisdn;

    @Column(name = "ACK_RESPONSE")
    private BigInteger ackResponse;
    @Column(name = "AMOUNT")
    private BigInteger guarantorAmount;

    @Column(name = "DESCRIPTION")
    private String description;

    @Size(max = 200)
    @Column(name = "ACK_CODE")
    private String ackCode;

    @Column(name = "MESSAGE_REQUEST_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date messageRequestTime;

    @Column(name = "ACK_RECEIPT_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date ackReceiptTime;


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

    public BigInteger getGuarantorAmount() {
        return guarantorAmount;
    }

    public void setGuarantorAmount(BigInteger guarantorAmount) {
        this.guarantorAmount = guarantorAmount;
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

    public void setMessageRequestTime(Date messageRequestTime) {
        this.messageRequestTime = messageRequestTime;
    }

    public void setAckReceiptTime(Date ackReceiptTime) {
        this.ackReceiptTime = ackReceiptTime;
    }

    public Date getMessageRequestTime() {
        return messageRequestTime;
    }

    public Date getAckReceiptTime() {
        return ackReceiptTime;
    }
}
