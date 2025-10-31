package com.tangazoletu.spotcashPortalEngine.entity;


import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

@Entity
@Table(name = "BANK_TO_FOSA")
@XmlRootElement
@NamedQueries({
        @NamedQuery(name = "BankToFosa.findAll", query = "SELECT s FROM BankToFosa s"),
        @NamedQuery(name = "BankToFosa.findById", query = "SELECT s FROM BankToFosa s WHERE s.id = :id"),
        @NamedQuery(name = "BankToFosa.findByMsisdn", query = "SELECT s FROM BankToFosa s WHERE s.msisdn = :msisdn"),
        @NamedQuery(name = "BankToFosa.findByStatus", query = "SELECT s FROM BankToFosa s WHERE s.status = :status"),
        @NamedQuery(name = "BankToFosa.findByCustomerName", query = "SELECT s FROM BankToFosa s WHERE s.customerName = :customerName"),
        @NamedQuery(name = "BankToFosa.findByReference", query = "SELECT s FROM BankToFosa s WHERE s.reference = :reference")
})
public class BankToFosa implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "BANK_TO_FOSA_SEQ")
    @SequenceGenerator(name = "BANK_TO_FOSA_SEQ", sequenceName = "BANK_TO_FOSA_SEQ", allocationSize = 1)
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigInteger id;

    @Column(name = "MSISDN")
    private String msisdn;

    @Column(name = "CUSTOMER_NAME")
    private String customerName;

    @Column(name = "REQUEST_TIME")
    private Date requestTime;

    @Column(name = "AMOUNT")
    private BigDecimal amount;

    @Column(name = "STATUS")
    private BigInteger status;

    @Column(name = "ACCOUNT_NUMBER")
    private String accountNumber;

    @Column(name = "NARRATIVE")
    private String narrative;

    @Column(name = "REFERENCE")
    private String reference;

    @Column(name = "TRANS_TYPE")
    private String transType;

    @Column(name = "RESULT")
    private String result;

    public BankToFosa() {
    }

    public BankToFosa(String msisdn, BigDecimal amount, String customerName, String accountNumber, Date requestTime,
                      BigInteger status, String narrative, String reference, String transType, String result) {
        this.msisdn = msisdn;
        this.amount = amount;
        this.customerName = customerName;
        this.requestTime = requestTime;
        this.status = status;
        this.accountNumber = accountNumber;
        this.narrative = narrative;
        this.reference = reference;
        this.transType = transType;
        this.result = result;
    }

    public BigInteger getId() {
        return id;
    }

    public void setId(BigInteger id) {
        this.id = id;
    }

    public Date getRequestTime() {
        return requestTime;
    }

    public void setRequestTime(Date requestTime) {
        this.requestTime = requestTime;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getNarrative() {
        return narrative;
    }

    public void setNarrative(String narrative) {
        this.narrative = narrative;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigInteger getStatus() {
        return status;
    }

    public void setStatus(BigInteger status) {
        this.status = status;
    }
}