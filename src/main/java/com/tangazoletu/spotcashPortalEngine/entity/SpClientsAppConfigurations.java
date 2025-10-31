/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tangazoletu.spotcashPortalEngine.entity;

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
 * @author mwendwakelvin
 */
@Entity
@Table(name = "SP_CLIENTS_APP_CONFIGURATIONS")
@XmlRootElement
@NamedQueries({
        @NamedQuery(name = "SpClientsAppConfigurations.findAll", query = "SELECT s FROM SpClientsAppConfigurations s"),
        @NamedQuery(name = "SpClientsAppConfigurations.findByClientId", query = "SELECT s FROM SpClientsAppConfigurations s WHERE s.clientId = :clientId"),
        @NamedQuery(name = "SpClientsAppConfigurations.findByActiveStatus", query = "SELECT s FROM SpClientsAppConfigurations s WHERE s.activeStatus = :activeStatus"),
        @NamedQuery(name = "SpClientsAppConfigurations.findByInTrash", query = "SELECT s FROM SpClientsAppConfigurations s WHERE s.inTrash = :inTrash"),
        @NamedQuery(name = "SpClientsAppConfigurations.findBySmsUrl", query = "SELECT s FROM SpClientsAppConfigurations s WHERE s.smsUrl = :smsUrl"),
        @NamedQuery(name = "SpClientsAppConfigurations.findByOtpAuth", query = "SELECT s FROM SpClientsAppConfigurations s WHERE s.otpAuth = :otpAuth"),
        @NamedQuery(name = "SpClientsAppConfigurations.findByPayOption", query = "SELECT s FROM SpClientsAppConfigurations s WHERE s.payOption = :payOption"),
        @NamedQuery(name = "SpClientsAppConfigurations.findByWithdrawalToOther", query = "SELECT s FROM SpClientsAppConfigurations s WHERE s.withdrawalToOther = :withdrawalToOther"),
        @NamedQuery(name = "SpClientsAppConfigurations.findByAppIdleTimeout", query = "SELECT s FROM SpClientsAppConfigurations s WHERE s.appIdleTimeout = :appIdleTimeout"),
        @NamedQuery(name = "SpClientsAppConfigurations.findByDateCreated", query = "SELECT s FROM SpClientsAppConfigurations s WHERE s.dateCreated = :dateCreated")})
public class SpClientsAppConfigurations implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "CLIENT_ID")
    private BigInteger clientId;
    @Column(name = "DATE_CREATED")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCreated;
    @Column(name = "ACTIVE_STATUS")
    private BigInteger activeStatus;
    @Size(max = 255)
    @Column(name = "INTRASH")
    private String inTrash;
    @Size(max = 255)
    @Column(name = "PRIMARY_BG_COLOR")
    private String primaryBackgroundColour;
    @Size(max = 255)
    @Column(name = "SECONDARY_BG_COLOR")
    private String secondaryBackgroundColour;
    @Size(max = 255)
    @Column(name = "FONT_COLOR")
    private String fontColour;
    @Lob
    @Column(name = "ORGANIZATION_LOGO")
    private String clientLogo;
    @Lob
    @Column(name = "APP_LOGO")
    private String appLogo;
    @Size(max = 255)
    @Column(name = "APPLICATION_NAME")
    private String applicationName;
    @Size(max = 255)
    @Column(name = "ORGANIZATION_SLOGAN")
    private String organizationSlogan;
    @Column(name = "SMS_URL")
    private String smsUrl;
    @Column(name = "OTP_AUTHENTICATION")
    private String otpAuth;
    @Column(name = "UTILITY_PAY_OPTION")
    private String payOption;
    @Column(name = "MPESA_WITHDRAWAL_TO_OTHER")
    private BigInteger withdrawalToOther;
    @Column(name = "APP_IDLE_TIMEOUT")
    private String appIdleTimeout;
    @Column(name = "VALIDATE_FINANCIALS")
    private BigInteger validateFinancials;
    @Column(name = "ASYNC_ELOAN")
    private BigInteger asyncEloan;
    @Column(name = "USE_MEMBER_CHANNELS")
    private BigInteger memberChannels;
    @Column(name = "GENERIC_DEPOSITS")
    private BigInteger genericDeposits;
    @Column(name = "UPFRONT_LOAN_FEE")
    private BigInteger upfrontLoanFee;
    @Column(name = "LOAN_INTEREST")
    private BigInteger loanInterest;
    @Column(name = "NOTIFY_FRIEND")
    private BigInteger notifyFriend;
    @Column(name = "COMBINED_ACC_FROM_CBS")
    private Integer combined_acc_from_cbs;
    @Column(name = "NEW_MINISTATEMENT")
    private BigInteger newMinistatement;
    @Column(name="VALIDATE_TYPE")
    private BigInteger validateType;
    @Column(name="AUTOMATIC_DEPOSIT_REVERSAL")
    private BigInteger automaticDepositReversal;
    @Lob
    @Column(name = "REVERSAL_RESPONSE_CODES")
    private String reversalResponseCodes;
    @Column(name = "VERSION_OLD")
    private BigDecimal versionOld;
    @Column(name = "VERSION_NEW")
    private BigDecimal versionNew;
    @Column(name = "FORCE_UPDATE")
    private BigInteger forceUpdate;
    @Column(name="USE_MSG_TEMPLATE")
    private String useMessageTemplate;
    @Column(name="USE_CBS_RESPONSE")
    private BigInteger useCbsResponse;

    @Column(name="USE_FINGERPRINT_AUTHENTICATION")
    private String useFingerprintAuthentication;

    public SpClientsAppConfigurations() {
    }

    public SpClientsAppConfigurations(BigInteger clientId) {
        this.clientId = clientId;
    }

    public String getApplicationName() {
        return applicationName;
    }

    public void setApplicationName(String applicationName) {
        this.applicationName = applicationName;
    }

    public BigInteger getActiveStatus() {
        return activeStatus;
    }

    public void setActiveStatus(BigInteger activeStatus) {
        this.activeStatus = activeStatus;
    }

    public String getInTrash() {
        return inTrash;
    }

    public void setIntrash(String inTrash) {
        this.inTrash = inTrash;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getPrimaryBackgroundColour() {
        return primaryBackgroundColour;
    }

    public void setPrimaryBackgroundColour(String primaryBackgroundColour) {
        this.primaryBackgroundColour = primaryBackgroundColour;
    }

    public String getSecondaryBackgroundColour() {
        return secondaryBackgroundColour;
    }

    public void setSecondaryBackgroundColour(String secondaryBackgroundColour) {
        this.secondaryBackgroundColour = secondaryBackgroundColour;
    }

    public String getClientLogo() {
        return clientLogo;
    }

    public void setClientLogo(String clientLogo) {
        this.clientLogo = clientLogo;
    }

    public String getAppLogo() {
        return appLogo;
    }

    public void setAppLogo(String appLogo) {
        this.appLogo = appLogo;
    }

    public BigInteger getClientId() {
        return clientId;
    }

    public void setClientId(BigInteger clientId) {
        this.clientId = clientId;
    }

    public String getOrganizationSlogan() {
        return organizationSlogan;
    }

    public void setOrganizationSlogan(String organizationSlogan) {
        this.organizationSlogan = organizationSlogan;
    }

    public String getFontColour() {
        return fontColour;
    }

    public void setFontColour(String fontColour) {
        this.fontColour = fontColour;
    }

    public String getSmsUrl() {
        return smsUrl;
    }

    public void setSmsUrl(String smsUrl) {
        this.smsUrl = smsUrl;
    }

    public String getOtpAuth() {
        return otpAuth;
    }

    public void setOtpAuth(String otpAuth) {
        this.otpAuth = otpAuth;
    }

    public String getPayOption() {
        return payOption;
    }

    public void setPayOption(String payOption) {
        this.payOption = payOption;
    }

    public BigInteger getWithdrawalToOther() {
        return withdrawalToOther;
    }

    public void setWithdrawalToOther(BigInteger withdrawalToOther) {
        this.withdrawalToOther = withdrawalToOther;
    }

    public String getAppIdleTimeout() {
        return appIdleTimeout;
    }

    public void setAppIdleTimeout(String appIdleTimeout) {
        this.appIdleTimeout = appIdleTimeout;
    }

    public BigInteger getValidateFinancials() {
        return validateFinancials;
    }

    public void setValidateFinancials(BigInteger validateFinancials) {
        this.validateFinancials = validateFinancials;
    }

    public BigInteger getAsyncEloan() {
        return asyncEloan;
    }

    public void setAsyncEloan(BigInteger asyncEloan) {
        this.asyncEloan = asyncEloan;
    }

    public BigInteger getMemberChannels() { return memberChannels; }

    public void setMemberChannels(BigInteger memberChannels) { this.memberChannels = memberChannels; }
    public BigInteger getGenericDeposits() {
        return genericDeposits;
    }


    public BigInteger getUseCbsResponse() {
        return useCbsResponse;
    }

    public void setUseCbsResponse(BigInteger useCbsResponse) {
        this.useCbsResponse = useCbsResponse;
    }

    public void setGenericDeposits(BigInteger genericDeposits) {
        this.genericDeposits = genericDeposits;
    }

    public BigInteger getUpfrontLoanFee() {
        return upfrontLoanFee;
    }

    public void setUpfrontLoanFee(BigInteger upfrontLoanFee) {
        this.upfrontLoanFee = upfrontLoanFee;
    }

    public BigInteger getLoanInterest() {
        return loanInterest;
    }

    public void setLoanInterest(BigInteger loanInterest) {
        this.loanInterest = loanInterest;
    }

    public BigInteger getNotifyFriend() {
        return notifyFriend;
    }

    public void setNotifyFriend(BigInteger notifyFriend) {
        this.notifyFriend = notifyFriend;
    }

    public Integer getCombined_acc_from_cbs() {
        return combined_acc_from_cbs;
    }

    public void setCombined_acc_from_cbs(Integer combined_acc_from_cbs) {
        this.combined_acc_from_cbs = combined_acc_from_cbs;
    }

    public BigInteger getNewMinistatement() {
        return newMinistatement;
    }

    public void setNewMinistatement(BigInteger newMinistatement) {
        this.newMinistatement = newMinistatement;
    }

    public BigInteger getValidateType() {
        return validateType;
    }

    public void setValidateType(BigInteger validateType) {
        this.validateType = validateType;
    }

    public BigInteger getAutomaticDepositReversal() {
        return automaticDepositReversal;
    }

    public void setAutomaticDepositReversal(BigInteger automaticDepositReversal) {
        this.automaticDepositReversal = automaticDepositReversal;
    }

    public String getReversalResponseCodes() {
        return reversalResponseCodes;
    }

    public void setReversalResponseCodes(String reversalResponseCodes) {
        this.reversalResponseCodes = reversalResponseCodes;
    }

    public BigDecimal getVersionNew() {
        return versionNew;
    }

    public void setVersionNew(BigDecimal versionNew) {
        this.versionNew = versionNew;
    }

    public BigDecimal getVersionOld() {
        return versionOld;
    }

    public void setVersionOld(BigDecimal versionOld) {
        this.versionOld = versionOld;
    }

    public BigInteger getForceUpdate() {
        return forceUpdate;
    }

    public void setForceUpdate(BigInteger forceUpdate) {
        this.forceUpdate = forceUpdate;
    }

    public String getUseMessageTemplate() {
        return useMessageTemplate;
    }

    public void setUseMessageTemplate(String useMessageTemplate) {
        this.useMessageTemplate = useMessageTemplate;
    }

    public String getUseFingerprintAuthentication() {
        return useFingerprintAuthentication;
    }

    public void setUseFingerprintAuthentication(String useFingerprintAuthentication) {
        this.useFingerprintAuthentication = useFingerprintAuthentication;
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
        if (!(object instanceof SpClientsAppConfigurations)) {
            return false;
        }
        SpClientsAppConfigurations other = (SpClientsAppConfigurations) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.tl.spotcash.app.entity.SpClientsAppConfigurations[ id=" + id + " ]";
    }
}
