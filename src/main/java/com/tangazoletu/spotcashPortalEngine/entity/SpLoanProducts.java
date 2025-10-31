package com.tangazoletu.spotcashPortalEngine.entity;
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


import lombok.AllArgsConstructor;
import lombok.Data;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author evans.kimeli
 */
@Entity
@Table(name = "SP_LOAN_PRODUCTS")
@XmlRootElement
@Data
@NamedQueries({
        @NamedQuery(name = "SpLoanProducts.findAll", query = "SELECT s FROM SpLoanProducts s")
        , @NamedQuery(name = "SpLoanProducts.findById", query = "SELECT s FROM SpLoanProducts s WHERE s.id = :id")
        , @NamedQuery(name = "SpLoanProducts.findByProductName", query = "SELECT s FROM SpLoanProducts s WHERE s.productName = :productName")
        , @NamedQuery(name = "SpLoanProducts.findByMinAmount", query = "SELECT s FROM SpLoanProducts s WHERE s.minAmount = :minAmount")
        , @NamedQuery(name = "SpLoanProducts.findByMaxAmount", query = "SELECT s FROM SpLoanProducts s WHERE s.maxAmount = :maxAmount")
        , @NamedQuery(name = "SpLoanProducts.findByMinPeriod", query = "SELECT s FROM SpLoanProducts s WHERE s.minPeriod = :minPeriod")
        , @NamedQuery(name = "SpLoanProducts.findByMaxPeriod", query = "SELECT s FROM SpLoanProducts s WHERE s.maxPeriod = :maxPeriod")
        , @NamedQuery(name = "SpLoanProducts.findByDisbursement", query = "SELECT s FROM SpLoanProducts s WHERE s.disbursement = :disbursement")
        , @NamedQuery(name = "SpLoanProducts.findByApprovalType", query = "SELECT s FROM SpLoanProducts s WHERE s.approvalType = :approvalType")
        , @NamedQuery(name = "SpLoanProducts.findByProcessingFee", query = "SELECT s FROM SpLoanProducts s WHERE s.processingFee = :processingFee")
        , @NamedQuery(name = "SpLoanProducts.findByDefaultPenaltyRate", query = "SELECT s FROM SpLoanProducts s WHERE s.defaultPenaltyRate = :defaultPenaltyRate")
        , @NamedQuery(name = "SpLoanProducts.findByClientId", query = "SELECT s FROM SpLoanProducts s WHERE s.clientId = :clientId")
        , @NamedQuery(name = "SpLoanProducts.findByInterestRate", query = "SELECT s FROM SpLoanProducts s WHERE s.interestRate = :interestRate")
        , @NamedQuery(name = "SpLoanProducts.findByProductStatus", query = "SELECT s FROM SpLoanProducts s WHERE s.productStatus = :productStatus")
        , @NamedQuery(name = "SpLoanProducts.findByIntrash", query = "SELECT s FROM SpLoanProducts s WHERE s.intrash = :intrash")
        , @NamedQuery(name = "SpLoanProducts.findByDateCreated", query = "SELECT s FROM SpLoanProducts s WHERE s.dateCreated = :dateCreated")
        , @NamedQuery(name = "SpLoanProducts.findByProductCode", query = "SELECT s FROM SpLoanProducts s WHERE s.productCode = :productCode")})
public class SpLoanProducts implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?) @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sp_loan_products_seq")
    @SequenceGenerator(name = "sp_loan_products_seq", sequenceName = "sp_loan_products_seq", allocationSize = 1)
    private BigDecimal id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "PRODUCT_NAME")
    private String productName;
    @Basic(optional = false)
    @NotNull
    @Column(name = "MIN_AMOUNT")
    private BigInteger minAmount;
    @Basic(optional = false)
    @NotNull
    @Column(name = "MAX_AMOUNT")
    private BigInteger maxAmount;
    @Basic(optional = false)
    @NotNull
    @Column(name = "MIN_PERIOD")
    private BigInteger minPeriod;
    @Basic(optional = false)
    @NotNull
    @Column(name = "MAX_PERIOD")
    private BigInteger maxPeriod;
    @Size(max = 100)
    @Column(name = "DISBURSEMENT")
    private String disbursement;
    @Size(max = 60)
    @Column(name = "APPROVAL_TYPE")
    private String approvalType;
    @Column(name = "PROCESSING_FEE")
    private BigInteger processingFee;
    @Column(name = "DEFAULT_PENALTY_RATE")
    private BigDecimal defaultPenaltyRate;
    @Basic(optional = false)
    @NotNull
    @Column(name = "CLIENT_ID")
    private BigInteger clientId;
    @Column(name = "INTEREST_RATE")
    private BigDecimal interestRate;
    @Size(max = 20)
    @Column(name = "PRODUCT_STATUS")
    private String productStatus;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "INTRASH")
    private String intrash;
    @Basic(optional = false)
    @NotNull
    @Column(name = "DATE_CREATED")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCreated;
    @Size(max = 50)
    @Column(name = "PRODUCT_CODE")
    private String productCode;
    @Size(max = 50)
    @Column(name = "REQUIRES_GUARANTORS")
    private String requiresGuarantors;
    @Column(name = "NO_OF_GUARANTORS")
    private BigInteger noOfGuarantors;
    @Column(name = "SELF_GUARANTORSHIP")
    private BigInteger selfGuarantorship;
    @Column(name = "NO_OF_GUARANTORS_TYPE")
    private String noOfGuarantorsType;
    @Column(name = "GUARANTEE_PERCENTAGE")
    private BigInteger guaranteePercentage;
    @Column(name = "APPROVAL_LIFETIME")
    private BigInteger approvalLifetime;

    @Column(name = "AUTO_REJECT")
    private BigInteger autoReject;

    @Basic
    @Column(name = "LOAN_TYPE")
    private String loanType;
    @Basic
    @Column(name = "SP_COMPUTE_LIMIT")
    private BigInteger spComputeLimit;
    @Basic
    @Column(name = "CHECK_PENDING_LOANS")
    private BigInteger checkPendingLoans;

    @Basic
    @Column(name = "WHITELIST_PRODUCT")
    private BigInteger whitelistProduct;

    @Basic
    @Column(name = "NUMBERS_WHITELIST")
    private String numbersWhitelist;

    @Column(name = "SCORING_URL")
    private String scoreUrl;

    @Column(name = "STANDALONE_SCORING")
    private BigInteger standaloneScoring;

    @Column(name = "COMPUTE_LOAN_AMOUNT")
    private BigInteger computeLoanAmount;

    @Column(name = "VALIDATE_GUARANTOR_AMOUNT")
    private BigInteger validateGuarantorAmount;

    @Column(name = "CHECK_CBS_APPRAISAL")
    private BigInteger checkCbsAppraisal;

    @Column(name = "LOAN_TOPUP")
    private BigInteger loanTopup;

    @Column(name = "CANCEL_PENDING_LOANS")
    private BigInteger cancelPendingLoans;

    @Column(name = "CHECK_GUARANTOR_MEMBERSHIP")
    private BigInteger checkGuarantorMembership;

    @Column(name = "LOAN_REFINANCE")
    private BigInteger loanRefinance;

    @Column(name = "LOAN_VALIDATION")
    private BigInteger loanValidation;

    public SpLoanProducts() {
    }

    public SpLoanProducts(BigDecimal id) {
        this.id = id;
    }

    public SpLoanProducts(BigDecimal id, String productName, BigInteger minAmount, BigInteger maxAmount, BigInteger minPeriod, BigInteger maxPeriod, BigInteger clientId, String intrash, Date dateCreated) {
        this.id = id;
        this.productName = productName;
        this.minAmount = minAmount;
        this.maxAmount = maxAmount;
        this.minPeriod = minPeriod;
        this.maxPeriod = maxPeriod;
        this.clientId = clientId;
        this.intrash = intrash;
        this.dateCreated = dateCreated;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigInteger getMinAmount() {
        return minAmount;
    }

    public void setMinAmount(BigInteger minAmount) {
        this.minAmount = minAmount;
    }

    public BigInteger getMaxAmount() {
        return maxAmount;
    }

    public void setMaxAmount(BigInteger maxAmount) {
        this.maxAmount = maxAmount;
    }

    public BigInteger getMinPeriod() {
        return minPeriod;
    }

    public void setMinPeriod(BigInteger minPeriod) {
        this.minPeriod = minPeriod;
    }

    public BigInteger getMaxPeriod() {
        return maxPeriod;
    }

    public void setMaxPeriod(BigInteger maxPeriod) {
        this.maxPeriod = maxPeriod;
    }

    public String getDisbursement() {
        return disbursement;
    }

    public void setDisbursement(String disbursement) {
        this.disbursement = disbursement;
    }

    public String getApprovalType() {
        return approvalType;
    }

    public void setApprovalType(String approvalType) {
        this.approvalType = approvalType;
    }

    public BigInteger getProcessingFee() {
        return processingFee;
    }

    public void setProcessingFee(BigInteger processingFee) {
        this.processingFee = processingFee;
    }

    public BigDecimal getDefaultPenaltyRate() {
        return defaultPenaltyRate;
    }

    public void setDefaultPenaltyRate(BigDecimal defaultPenaltyRate) {
        this.defaultPenaltyRate = defaultPenaltyRate;
    }

    public BigInteger getClientId() {
        return clientId;
    }

    public void setClientId(BigInteger clientId) {
        this.clientId = clientId;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    public String getProductStatus() {
        return productStatus;
    }

    public void setProductStatus(String productStatus) {
        this.productStatus = productStatus;
    }

    public String getIntrash() {
        return intrash;
    }

    public void setIntrash(String intrash) {
        this.intrash = intrash;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public BigInteger getGuaranteePercentage() {
        return guaranteePercentage;
    }

    public void setGuaranteePercentage(BigInteger guaranteePercentage) {
        this.guaranteePercentage = guaranteePercentage;
    }

    public String getRequiresGuarantors() {
        return requiresGuarantors;
    }

    public void setRequiresGuarantors(String requiresGuarantors) {
        this.requiresGuarantors = requiresGuarantors;
    }

    public BigInteger getNoOfGuarantors() {
        return noOfGuarantors;
    }

    public void setNoOfGuarantors(BigInteger noOfGuarantors) {
        this.noOfGuarantors = noOfGuarantors;
    }

    public BigInteger getApprovalLifetime() {
        return approvalLifetime;
    }

    public void setApprovalLifetime(BigInteger approvalLifetime) {
        this.approvalLifetime = approvalLifetime;
    }

    public BigInteger getAutoReject() {
        return autoReject;
    }

    public void setAutoReject(BigInteger autoReject) {
        this.autoReject = autoReject;
    }

    public String getLoanType() {
        return loanType;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }

    public BigInteger getSpComputeLimit() {
        return spComputeLimit;
    }

    public void setSpComputeLimit(BigInteger spComputeLimit) {
        this.spComputeLimit = spComputeLimit;
    }

    public BigInteger getCheckPendingLoans() {
        return checkPendingLoans;
    }

    public void setCheckPendingLoans(BigInteger checkPendingLoans) {
        this.checkPendingLoans = checkPendingLoans;
    }

    public BigInteger getWhitelistProduct() {
        return whitelistProduct;
    }

    public void setWhitelistProduct(BigInteger whitelistProduct) {
        this.whitelistProduct = whitelistProduct;
    }

    public String getNumbersWhitelist() {
        return numbersWhitelist;
    }

    public void setNumbersWhitelist(String numbersWhitelist) {
        this.numbersWhitelist = numbersWhitelist;
    }

    public String getScoreUrl() {
        return scoreUrl;
    }

    public void setScoreUrl(String scoreUrl) {
        this.scoreUrl = scoreUrl;
    }

    public BigInteger getStandaloneScoring() {
        return standaloneScoring;
    }

    public void setStandaloneScoring(BigInteger standaloneScoring) {
        this.standaloneScoring = standaloneScoring;
    }

    public BigInteger getComputeLoanAmount() {
        return computeLoanAmount;
    }

    public void setComputeLoanAmount(BigInteger computeLoanAmount) {
        this.computeLoanAmount = computeLoanAmount;
    }

    public String getNoOfGuarantorsType() {
        return noOfGuarantorsType;
    }

    public void setNoOfGuarantorsType(String noOfGuarantorsType) {
        this.noOfGuarantorsType = noOfGuarantorsType;
    }

    public BigInteger getValidateGuarantorAmount() {
        return validateGuarantorAmount;
    }

    public void setValidateGuarantorAmount(BigInteger validateGuarantorAmount) {
        this.validateGuarantorAmount = validateGuarantorAmount;
    }

    public BigInteger getSelfGuarantorship() {
        return selfGuarantorship;
    }

    public void setSelfGuarantorship(BigInteger validateGuarantorAmount) {
        this.validateGuarantorAmount = validateGuarantorAmount;
    }

    public BigInteger getCheckCbsAppraisal() {
        return checkCbsAppraisal;
    }

    public void setCheckCbsAppraisal(BigInteger checkCbsAppraisal) {
        this.checkCbsAppraisal = checkCbsAppraisal;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
// TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof SpLoanProducts)) {
            return false;
        }
        SpLoanProducts other = (SpLoanProducts) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.tangazoletu.newspotcashrestapi.entity.SpLoanProducts[ id=" + id + " ]";
    }

}