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

/**
 *
 * @author mwendwakelvin
 */
@Entity
@Table(name = "CLIENTS_APP_CONFIGURATIONS")
@XmlRootElement
@NamedQueries({
        @NamedQuery(name = "ClientsAppConfigurations.findAll", query = "SELECT s FROM ClientsAppConfigurations s"),
        @NamedQuery(name = "ClientsAppConfigurations.findByClientId", query = "SELECT s FROM ClientsAppConfigurations s WHERE s.clientId = :clientId"),
        @NamedQuery(name = "ClientsAppConfigurations.findByActiveStatus", query = "SELECT s FROM ClientsAppConfigurations s WHERE s.activeStatus = :activeStatus"),
        @NamedQuery(name = "ClientsAppConfigurations.findByInTrash", query = "SELECT s FROM ClientsAppConfigurations s WHERE s.inTrash = :inTrash"),
        @NamedQuery(name = "ClientsAppConfigurations.findByOtpAuth", query = "SELECT s FROM ClientsAppConfigurations s WHERE s.otpAuth = :otpAuth"),
        @NamedQuery(name = "ClientsAppConfigurations.findByPayOption", query = "SELECT s FROM ClientsAppConfigurations s WHERE s.payOption = :payOption"),
        @NamedQuery(name = "ClientsAppConfigurations.findByWithdrawalToOther", query = "SELECT s FROM ClientsAppConfigurations s WHERE s.withdrawalToOther = :withdrawalToOther"),
        @NamedQuery(name = "ClientsAppConfigurations.findByAppIdleTimeout", query = "SELECT s FROM ClientsAppConfigurations s WHERE s.appIdleTimeout = :appIdleTimeout")})
public class ClientsAppConfigurations implements Serializable {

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
    @Column(name = "ACTIVE_STATUS")
    private BigInteger activeStatus;
    @Size(max = 255)
    @Column(name = "INTRASH")
    private String inTrash;
    @Transient
    private transient String appPrimaryColor;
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
    @Column(name = "OTP_AUTHENTICATION")
    private String otpAuth;
    @Column(name = "UTILITY_PAY_OPTION")
    private String payOption;
    @Column(name = "MPESA_WITHDRAWAL_TO_OTHER")
    private BigInteger withdrawalToOther;
     @Transient
    private String headerSecondary;
    @Column(name = "APP_IDLE_TIMEOUT")
    private String appIdleTimeout;
    @Transient
    private String headerBackground;
    @Column(name = "VALIDATE_FINANCIALS")
    private BigInteger validateFinancials;
    @Column(name = "ASYNC_ELOAN")
    private BigInteger asyncEloan;
    @Column(name = "USE_MEMBER_CHANNELS")
    private BigInteger memberChannels;
    @Transient
    private Integer fieldSize3;
    @Column(name = "GENERIC_DEPOSITS")
    private BigInteger genericDeposits;
    @Column(name = "UPFRONT_LOAN_FEE")
    private BigInteger upfrontLoanFee;
    @Column(name = "LOAN_INTEREST")
    private BigInteger loanInterest;      
    @Transient
    private Integer fieldSize0;
    @Column(name = "VERSION_OLD")
    private BigDecimal versionOld;
    @Column(name = "VERSION_NEW")
    private BigDecimal versionNew;  
    @Transient
    private Integer fieldSize1;
    @Column(name = "FORCE_UPDATE")
    private BigInteger forceUpdate;
    @Column(name = "LIST_DESTINATION_ACCOUNT")
    private BigInteger listDestinationAccount;
    @Column(name = "GROUP_SOURCE_ACCOUNT")
    private BigInteger groupSourceAccount;
    @Column(name = "BALANCE_TO_FETCH_ALL")
    private BigInteger balanceToFetchAll;
    @Lob
    @Column(name = "DASHBOARD_TABS")
    private String dashboardTabs;
    @Lob
    @Column(name = "DASHBOARD_TILES")
    private String dashboardTiles;
    @Column(name = "ORGANISATION_EMAIL")
    private String organisationEmail;
    @Column(name = "PLAY_STORE_LINK")
    private String playStoreLink;    
    @Transient
    private Integer fieldSize2;
    @Column(name = "APP_NAME")
    private String appName; 
    @Column(name = "APP_PUBLISHED")
    private Integer appPublished;
    @Column(name = "NOT_PUBLISHED_MSG")
    private String notPublishedMsg; 
    @Column(name = "IAT_TYPE")
    private String iatType; 
    @Column(name = "PROMPT_STATEMENT_EMAIL")
    private BigInteger promptStatementEmail;
    @Column(name = "SHOW_FLYERS")
    private BigInteger showFlyers;
    @Column(name = "BUY_AIRTIME_TO_OWN")
    private BigInteger buyAirtimeToOwn;
    @Column(name = "VERIFY_MEMBER_NUMBER")
    private BigInteger verifyMemberNumber;
    @Column(name = "USE_MAIN_SAVINGS_ACCOUNT")
    private BigInteger useMainSavingsAccount;
    @Column(name = "DEFAULT_ACCOUNT")
    private BigInteger defaultAccount;
    @Column(name = "USE_SACCO_ACCOUNT_PAYMENT_OPTION")
    private BigInteger useSaccoAccountPaymentOption;
    @Column(name = "USE_DEFAULT_REPAYMENT_PERIOD")
    private Long useDefaultRepaymentPeriod;

    @Column(name = "DEFAULT_REPAYMENT_PERIOD")
    private Long defaultRepaymentPeriod;

    @Column(name = "SHOW_BALANCE_ON_LOGIN")
    private String showBalanceOnLogin;



    @Column(name = "USE_FINGERPRINT_AUTHENTICATION")
    private String useFingerPrintAuthentication;

    public String getUseFingerPrintAuthentication() {
        return useFingerPrintAuthentication;
    }

    public void setUseFingerPrintAuthentication(String useFingerPrintAuthentication) {
        this.useFingerPrintAuthentication = useFingerPrintAuthentication;
    }

    public String getShowBalanceOnLogin() {
        return showBalanceOnLogin;
    }

    public void setShowBalanceOnLogin(String showBalanceOnLogin) {
        this.showBalanceOnLogin = showBalanceOnLogin;
    }



    public Long getUseDefaultRepaymentPeriod() {
        return useDefaultRepaymentPeriod;
    }

    public Long getDefaultRepaymentPeriod() {
        return defaultRepaymentPeriod;
    }

    public ClientsAppConfigurations() {
    }

    public ClientsAppConfigurations(BigInteger clientId) {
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

    public String getAppPrimaryColor() {
        return appPrimaryColor;
    }

    public void setAppPrimaryColor(String appPrimaryColor) {
        this.appPrimaryColor =  appPrimaryColor;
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

    public String getHeaderBackground() {
        return headerBackground;
    }

    public void setHeaderBackground(String headerBackground) {
        this.headerBackground = headerBackground;
    }

    public String getHeaderSecondary() {
        return headerSecondary;
    }

    public void setHeaderSecondary(String headerSecondary) {
        this.headerSecondary = headerSecondary;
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

    public Integer getFieldSize3() {
        return fieldSize3;
    }

    public void setFieldSize3(Integer fieldSize3) {
        this.fieldSize3 = fieldSize3;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ClientsAppConfigurations)) {
            return false;
        }
        ClientsAppConfigurations other = (ClientsAppConfigurations) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.tl.spotcash.app.entity.ClientsAppConfigurations[ id=" + id + " ]";
    }

    public String getDashboardTabs() {
        return dashboardTabs;
    }

    public void setDashboardTabs(String dashboardTabs) {
        this.dashboardTabs = dashboardTabs;
    }

    public String getDashboardTiles() {
        return dashboardTiles;
    }

    public void setDashboardTiles(String dashboardTiles) {
        this.dashboardTiles = dashboardTiles;
    }

    public String getOrganisationEmail() {
        return organisationEmail;
    }

    public void setOrganisationEmail(String organisationEmail) {
        this.organisationEmail = organisationEmail;
    }

    public Integer getFieldSize1() {
        return fieldSize1;
    }

    public void setFieldSize1(Integer fieldSize1) {
        this.fieldSize1 = fieldSize1;
    }

    public Integer getFieldSize2() {
        return fieldSize2;
    }

    public void setFieldSize2(Integer fieldSize2) {
        this.fieldSize2 = fieldSize2;
    }

    public Integer getFieldSize0() {
        return fieldSize0;
    }

    public void setFieldSize0(Integer fieldSize0) {
        this.fieldSize0 = fieldSize0;
    }

    public BigInteger getListDestinationAccount() {
        return listDestinationAccount;
    }

    public void setListDestinationAccount(BigInteger listDestinationAccount) {
        this.listDestinationAccount = listDestinationAccount;
    }

    public BigInteger getGroupSourceAccount() {
        return groupSourceAccount;
    }

    public void setGroupSourceAccount(BigInteger groupSourceAccount) {
        this.groupSourceAccount = groupSourceAccount;
    }

    public BigInteger getBalanceToFetchAll() {
        return balanceToFetchAll;
    }

    public void setBalanceToFetchAll(BigInteger balanceToFetchAll) {
        this.balanceToFetchAll = balanceToFetchAll;
    }

    public String getPlayStoreLink() {
        return playStoreLink;
    }

    public void setPlayStoreLink(String playStoreLink) {
        this.playStoreLink = playStoreLink;
    }

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public Integer getAppPublished() {
        return appPublished;
    }

    public void setAppPublished(Integer appPublished) {
        this.appPublished = appPublished;
    }

    public String getNotPublishedMsg() {
        return notPublishedMsg;
    }

    public void setNotPublishedMsg(String notPublishedMsg) {
        this.notPublishedMsg = notPublishedMsg;
    }

    public String getIatType() {
        return this.iatType;
    }

    public void setIatType(String iatType) {
        this.iatType = iatType;
    }

    public BigInteger getPromptStatementEmail() {
        return this.promptStatementEmail;
    }

    public void setPromptStatementEmail(BigInteger promptStatementEmail) {
        this.promptStatementEmail = promptStatementEmail;
    }

    public BigInteger getShowFlyers() {
        return this.showFlyers;
    }

    public void setShowFlyers(BigInteger showFlyers) {
        this.showFlyers = showFlyers;
    }

    public BigInteger getBuyAirtimeToOwn() {
        return this.buyAirtimeToOwn;
    }

    public void setBuyAirtimeToOwn(BigInteger buyAirtimeToOwn) {
        this.buyAirtimeToOwn = buyAirtimeToOwn;
    }

    public BigInteger getVerifyMemberNumber() {
        return verifyMemberNumber;
    }

    public void setVerifyMemberNumber(BigInteger verifyMemberNumber) {
        this.verifyMemberNumber = verifyMemberNumber;
    }

    public BigInteger getUseMainSavingsAccount() {
        return this.useMainSavingsAccount;
    }

    public void setUseMainSavingsAccount(BigInteger useMainSavingsAccount) {
        this.useMainSavingsAccount = useMainSavingsAccount;
    }

    public BigInteger getDefaultAccount() {
        return this.defaultAccount;
    }

    public void setDefaultAccount(BigInteger defaultAccount) {
        this.defaultAccount = defaultAccount;
    }

    public BigInteger getUseSaccoAccountPaymentOption() {
        return this.useSaccoAccountPaymentOption;
    }

    public void setUseSaccoAccountPaymentOption(BigInteger saccoAccountPaymentOption) {
        this.useSaccoAccountPaymentOption = saccoAccountPaymentOption;
    }


}
