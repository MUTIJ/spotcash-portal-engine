package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;


@Entity
@Table(name = "SP_CUSTOMERS_TO_AUTO_VALIDATE")
public class SpCustomersToAutoValidate implements Serializable {

    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "CLIENT_ID")
    private BigInteger clientId;

    @Size(max = 255)
    @Column(name = "CUSTOMER_NAME")
    private String customerName;

    @Column(name = "SUBSCRIPTION_STATUS")
    private BigInteger subscriptionStatus;

    @Size(max = 255)
    @Column(name = "MSISDN")
    private String msisdn;

    @Size(max = 255)
    @Column(name = "NATIONAL_ID")
    private String nationalId;

    @Size(max = 255)
    @Column(name = "SP_CUST_ID")
    private String spCustId;

    @Column(name = "APPROVAL_STATUS")
    private String approvalStatus;

    @Column(name = "MPESA_REGISTERED_NAME")
    private String mpesaRegisteredName;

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

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public BigInteger getSubscriptionStatus() {
        return subscriptionStatus;
    }

    public void setSubscriptionStatus(BigInteger subscriptionStatus) {
        this.subscriptionStatus = subscriptionStatus;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getSpCustId() {
        return spCustId;
    }

    public void setSpCustId(String spCustId) {
        this.spCustId = spCustId;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public String getMpesaRegisteredName() {
        return mpesaRegisteredName;
    }

    public void setMpesaRegisteredName(String mpesaRegisteredName) {
        this.mpesaRegisteredName = mpesaRegisteredName;
    }
}
