package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

@Entity
@Table(name = "SELF_ONBOARDING_CUSTOMERS")
public class SpSelfOnboardingCustomers implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @NotNull
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SELF_ONBOARDING_CUSTOMERS_SEQ")
    @SequenceGenerator(name = "SELF_ONBOARDING_CUSTOMERS_SEQ", sequenceName = "SELF_ONBOARDING_CUSTOMERS_SEQ",allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "CLIENT_ID")
    private BigInteger clientId;
    @Column(name = "NATIONAL_ID")
    private BigInteger nationalId;
    @Size(max = 255)
    @Column(name = "CBS_CUSTOMER_NAME")
    private String cbsCustomerName;
    @Size(max = 255)
    @Column(name = "MPESA_CUSTOMER_NAME")
    private String mpesaCustomerName;
    @Size(max = 255)
    @Column(name = "MSISDN")
    private String msisdn;
    @Column(name = "PROCESSING_STATUS")
    private BigInteger processingStatus;
    @Column(name = "DATE_CREATED")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCreated;

    @Size(max = 255)
    @Column(name = "MEMBER_NO")
    private String memberNo;

    @Size(max = 255)
    @Column(name = "FOSA_ACCOUNT")
    private String fosaAccount;

    @Column(name = "CBS_STATUS")
    private BigInteger cbsStatus;

    @Size(max = 255)
    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "QUERY_RETRY_COUNT")
    private Integer queryRetryCount;

    @Column(name = "PICKED_FOR_STATUS_QUERY")
    private Integer pickedForStatusQuery;

    @Column(name = "CBS_MOBILE_ACTIVATION")
    private Integer cbsMobileActivation;

    @Column(name = "CBS_RETRY_COUNT")
    private Integer cbsRetryCount;
    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public BigInteger getClientId() {
        return clientId;
    }

    public void setClientId(BigInteger clientId) {
        this.clientId = clientId;
    }

    public BigInteger getNationalId() {
        return nationalId;
    }

    public void setNationalId(BigInteger nationalId) {
        this.nationalId = nationalId;
    }

    public String getCbsCustomerName() {
        return cbsCustomerName;
    }

    public void setCbsCustomerName(String cbsCustomerName) {
        this.cbsCustomerName = cbsCustomerName;
    }

    public String getMpesaCustomerName() {
        return mpesaCustomerName;
    }

    public void setMpesaCustomerName(String mpesaCustomerName) {
        this.mpesaCustomerName = mpesaCustomerName;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public BigInteger getProcessingStatus() {
        return processingStatus;
    }

    public void setProcessingStatus(BigInteger processingStatus) {
        this.processingStatus = processingStatus;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getMemberNo() {
        return memberNo;
    }

    public void setMemberNo(String memberNo) {
        this.memberNo = memberNo;
    }

    public String getFosaAccount() {
        return fosaAccount;
    }

    public void setFosaAccount(String fosaAccount) {
        this.fosaAccount = fosaAccount;
    }

    public BigInteger getCbsStatus() {
        return cbsStatus;
    }

    public void setCbsStatus(BigInteger cbsStatus) {
        this.cbsStatus = cbsStatus;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getQueryRetryCount() { return queryRetryCount;  }

    public void setQueryRetryCount(Integer queryRetryCount) { this.queryRetryCount = queryRetryCount; }

    public Integer getPickedForStatusQuery() {  return pickedForStatusQuery; }

    public void setPickedForStatusQuery(Integer pickedForStatusQuery) {  this.pickedForStatusQuery = pickedForStatusQuery; }

    public Integer getCbsMobileActivation() { return cbsMobileActivation; }

    public void setCbsMobileActivation(Integer cbsMobileActivation) {  this.cbsMobileActivation = cbsMobileActivation; }

    public Integer getCbsRetryCount() { return cbsRetryCount; }

    public void setCbsRetryCount(Integer cbsRetryCount) {  this.cbsRetryCount = cbsRetryCount; }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public String toString() {
        return "SpSelfOnboardingCustomers{" +
                "id=" + id +
                ", clientId=" + clientId +
                ", nationalId=" + nationalId +
                ", cbsCustomerName='" + cbsCustomerName + '\'' +
                ", mpesaCustomerName='" + mpesaCustomerName + '\'' +
                ", msisdn='" + msisdn + '\'' +
                ", processingStatus=" + processingStatus +
                ", dateCreated=" + dateCreated +
                ", memberNo='" + memberNo + '\'' +
                ", fosaAccount='" + fosaAccount + '\'' +
                ", cbsStatus=" + cbsStatus +
                ", description='" + description + '\'' +
                '}';
    }
}
