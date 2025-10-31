package com.tangazoletu.spotcashPortalEngine.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name = "SP_DISTRIBUTORS")
public class SpDistributors {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "DISTRIBUTOR_NAME")
    private String distributorName;

    @Column(name = "DISTRIBUTOR_MOBILE_NUMBER")
    private String distributorMobileNumber;

    @Column(name = "DISTRIBUTOR_ACC_NUMBER")
    private String distributorAccNumber;

    @Column(name = "DISBURSEMENT_TYPE")
    private String disbursementType;

    @Column(name = "TILL_NUMBER")
    private String tillNumber;

    @Column(name = "PAYBILL_NUMBER")
    private String paybillNumber;

    @Column(name = "PAYBILL_ACCOUNT_NUMBER")
    private String paybillAccountNumber;

    @Column(name = "ACTIVE_STATUS")
    private Integer activeStatus;

    @Column(name = "INTRASH")
    private String intrash;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "APPROVAL_STATUS")
    private Integer approvalStatus;

    @Column(name = "APPROVED_BY")
    private String approvedBy;

    @Column(name = "UPLOAD_ID")
    private Long uploadId;

    @Column(name = "CREATED_BY")
    private BigInteger createdBy;

    @Column(name = "DATE_CREATED")
    private Date dateCreated;
    @Column(name = "CLIENT_ID")
    private String clientId;
    @Column(name = "PHONE_NUMBER")
    private String phoneNumber;

    // Getters and Setters

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDistributorName() {
        return distributorName;
    }

    public void setDistributorName(String distributorName) {
        this.distributorName = distributorName;
    }

    public String getDistributorMobileNumber() {
        return distributorMobileNumber;
    }

    public void setDistributorMobileNumber(String distributorMobileNumber) {
        this.distributorMobileNumber = distributorMobileNumber;
    }

    public String getDistributorAccNumber() {
        return distributorAccNumber;
    }

    public void setDistributorAccNumber(String distributorAccNumber) {
        this.distributorAccNumber = distributorAccNumber;
    }

    public String getDisbursementType() {
        return disbursementType;
    }

    public void setDisbursementType(String disbursementType) {
        this.disbursementType = disbursementType;
    }

    public String getTillNumber() {
        return tillNumber;
    }

    public void setTillNumber(String tillNumber) {
        this.tillNumber = tillNumber;
    }

    public String getPaybillNumber() {
        return paybillNumber;
    }

    public void setPaybillNumber(String paybillNumber) {
        this.paybillNumber = paybillNumber;
    }

    public String getPaybillAccountNumber() {
        return paybillAccountNumber;
    }

    public void setPaybillAccountNumber(String paybillAccountNumber) {
        this.paybillAccountNumber = paybillAccountNumber;
    }

    public Integer getActiveStatus() {
        return activeStatus;
    }

    public void setActiveStatus(Integer activeStatus) {
        this.activeStatus = activeStatus;
    }

    public String getIntrash() {
        return intrash;
    }

    public void setIntrash(String intrash) {
        this.intrash = intrash;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(Integer approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public String getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(String approvedBy) {
        this.approvedBy = approvedBy;
    }

    public Long getUploadId() {
        return uploadId;
    }

    public void setUploadId(Long uploadId) {
        this.uploadId = uploadId;
    }

    public BigInteger getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(BigInteger createdBy) {
        this.createdBy = createdBy;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }
}
