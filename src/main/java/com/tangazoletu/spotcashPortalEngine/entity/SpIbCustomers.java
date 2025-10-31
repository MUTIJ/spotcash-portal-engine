package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.Builder;

import javax.persistence.*;
import java.math.BigInteger;
import java.util.Date;
@Builder
@Entity
@Table(name = "SP_IB_CUSTOMERS")
public class SpIbCustomers {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_IB_CUSTOMERS_SEQ")
    @SequenceGenerator(name = "SP_IB_CUSTOMERS_SEQ", sequenceName = "SP_IB_CUSTOMERS_SEQ",allocationSize = 1)
    @Column(name = "ID")
    private BigInteger id;
    @Basic
    @Column(name = "SP_CUST_ID")
    private BigInteger spCustId;
    @Basic
    @Column(name = "MSISDN")
    private String msisdn;
    @Basic
    @Column(name = "EMAIL")
    private String email;
    @Basic
    @Column(name = "PASSWORD")
    private String password;
    @Basic
    @Column(name = "IMAGE")
    private String image;
    @Basic
    @Column(name = "BIOGRAPHY")
    private String biography;
    @Basic
    @Column(name = "TOKEN")
    private String token;
    @Basic
    @Column(name = "APPROVAL_STATUS")
    private String approvalStatus;
    @Basic
    @Column(name = "IN_TRASH")
    private String inTrash;
    @Basic
    @Column(name = "DATE_CREATED")
    private Date dateCreated;
    @Basic
    @Column(name = "INITIATED_BY")
    private String initiatedBy;
    @Basic
    @Column(name = "APPROVED_BY")
    private String approvedBy;
    @Basic
    @Column(name = "CLIENT_ID")
    private String clientId;
    @Basic
    @Column(name = "PORTAL_LOGIN_STATUS")
    private BigInteger portalLoginStatus;
    @Basic
    @Column(name = "OTP")
    private String otp;
    @Basic
    @Column(name = "OTP_RETRIES")
    private BigInteger otpRetries;
    @Basic
    @Column(name = "SUBSCRIPTION_STATUS")
    private BigInteger subscriptionStatus;
    @Basic
    @Column(name = "CUSTOMER_NAME")
    private String customerName;
    @Basic
    @Column(name = "ACTION")
    private String action;
    @Basic
    @Column(name = "IB_ISNEW")
    private BigInteger ibIsnew;

    @Basic
    @Column(name = "OTP_CREATION_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date otpCreationTime;

    public Date getOtpCreationTime() {
        return otpCreationTime;
    }

    public void setOtpCreationTime(Date otpCreationTime) {
        this.otpCreationTime = otpCreationTime;
    }

    public BigInteger getId() {
        return id;
    }

    public void setId(BigInteger id) {
        this.id = id;
    }

    public BigInteger getSpCustId() {
        return spCustId;
    }

    public void setSpCustId(BigInteger spCustId) {
        this.spCustId = spCustId;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getBiography() {
        return biography;
    }

    public void setBiography(String biography) {
        this.biography = biography;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }


    public String getInTrash() {
        return inTrash;
    }

    public void setInTrash(String inTrash) {
        this.inTrash = inTrash;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getInitiatedBy() {
        return initiatedBy;
    }

    public void setInitiatedBy(String initiatedBy) {
        this.initiatedBy = initiatedBy;
    }

    public String getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(String approvedBy) {
        this.approvedBy = approvedBy;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public BigInteger getPortalLoginStatus() {
        return portalLoginStatus;
    }

    public void setPortalLoginStatus(BigInteger portalLoginStatus) {
        this.portalLoginStatus = portalLoginStatus;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public BigInteger getOtpRetries() {
        return otpRetries;
    }

    public void setOtpRetries(BigInteger otpRetries) {
        this.otpRetries = otpRetries;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        SpIbCustomers that = (SpIbCustomers) o;

        if (id != that.id) return false;
        if (spCustId != null ? !spCustId.equals(that.spCustId) : that.spCustId != null) return false;
        if (msisdn != null ? !msisdn.equals(that.msisdn) : that.msisdn != null) return false;
        if (email != null ? !email.equals(that.email) : that.email != null) return false;
        if (password != null ? !password.equals(that.password) : that.password != null) return false;
        if (biography != null ? !biography.equals(that.biography) : that.biography != null) return false;
        if (token != null ? !token.equals(that.token) : that.token != null) return false;
        if (approvalStatus != null ? !approvalStatus.equals(that.approvalStatus) : that.approvalStatus != null)
            return false;
        if (inTrash != null ? !inTrash.equals(that.inTrash) : that.inTrash != null) return false;
        if (dateCreated != null ? !dateCreated.equals(that.dateCreated) : that.dateCreated != null) return false;
        if (initiatedBy != null ? !initiatedBy.equals(that.initiatedBy) : that.initiatedBy != null) return false;
        if (approvedBy != null ? !approvedBy.equals(that.approvedBy) : that.approvedBy != null) return false;
        if (clientId != null ? !clientId.equals(that.clientId) : that.clientId != null) return false;
        if (portalLoginStatus != null ? !portalLoginStatus.equals(that.portalLoginStatus) : that.portalLoginStatus != null)
            return false;
        if (otp != null ? !otp.equals(that.otp) : that.otp != null) return false;
        if (otpRetries != null ? !otpRetries.equals(that.otpRetries) : that.otpRetries != null) return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = Integer.valueOf(String.valueOf(id));
        result = 31 * result + (spCustId != null ? spCustId.hashCode() : 0);
        result = 31 * result + (msisdn != null ? msisdn.hashCode() : 0);
        result = 31 * result + (email != null ? email.hashCode() : 0);
        result = 31 * result + (password != null ? password.hashCode() : 0);
        result = 31 * result + (biography != null ? biography.hashCode() : 0);
        result = 31 * result + (token != null ? token.hashCode() : 0);
        result = 31 * result + (approvalStatus != null ? approvalStatus.hashCode() : 0);
        result = 31 * result + (inTrash != null ? inTrash.hashCode() : 0);
        result = 31 * result + (dateCreated != null ? dateCreated.hashCode() : 0);
        result = 31 * result + (initiatedBy != null ? initiatedBy.hashCode() : 0);
        result = 31 * result + (approvedBy != null ? approvedBy.hashCode() : 0);
        result = 31 * result + (clientId != null ? clientId.hashCode() : 0);
        result = 31 * result + (portalLoginStatus != null ? portalLoginStatus.hashCode() : 0);
        result = 31 * result + (otp != null ? otp.hashCode() : 0);
        result = 31 * result + (otpRetries != null ? otpRetries.hashCode() : 0);
        return result;
    }

    public BigInteger getSubscriptionStatus() {
        return subscriptionStatus;
    }

    public void setSubscriptionStatus(BigInteger subscriptionStatus) {
        this.subscriptionStatus = subscriptionStatus;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public BigInteger getIbIsnew() {
        return ibIsnew;
    }

    public void setIbIsnew(BigInteger ibIsnew) {
        this.ibIsnew = ibIsnew;
    }
}
