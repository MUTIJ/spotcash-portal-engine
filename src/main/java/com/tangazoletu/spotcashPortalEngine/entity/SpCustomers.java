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
 * @author liam
 * @co-author yeghon
 */
@Entity
@Table(name = "SP_CUSTOMERS")
@XmlRootElement
@NamedQueries({
        @NamedQuery(name = "SpCustomers.updatePin", query = "UPDATE SpCustomers SET pinNo = :newPin WHERE msisdn = :Msisdn AND clientId = :ClientId"),
        @NamedQuery(name = "SpCustomers.updateNewPin", query = "UPDATE SpCustomers SET newPinNo = :newPin, newEncrypt = :encryptType WHERE msisdn = :Msisdn AND clientId = :ClientId"),
        @NamedQuery(name = "SpCustomers.deactivateCustomer", query = "UPDATE SpCustomers SET subscriptionStatus = :subscriptionStatus WHERE msisdn = :Msisdn AND clientId = :ClientId"),
        @NamedQuery(name = "SpCustomers.updateAppLoginStatus", query = "UPDATE SpCustomers SET appLoginStatus = :appLoginStatus WHERE msisdn = :Msisdn AND clientId = :ClientId"),
        @NamedQuery(name = "SpCustomers.findAll", query = "SELECT s FROM SpCustomers s"),
        @NamedQuery(name = "SpCustomers.findById", query = "SELECT s FROM SpCustomers s WHERE s.id = :id"),
        @NamedQuery(name = "SpCustomers.findByClientId", query = "SELECT s FROM SpCustomers s WHERE s.clientId = :clientId"),
        @NamedQuery(name = "SpCustomers.findByCustomerName", query = "SELECT s FROM SpCustomers s WHERE s.customerName = :customerName"),
        @NamedQuery(name = "SpCustomers.findBySubscriptionStatus", query = "SELECT s FROM SpCustomers s WHERE s.subscriptionStatus = :subscriptionStatus"),
        @NamedQuery(name = "SpCustomers.findByMsisdn", query = "SELECT s FROM SpCustomers s WHERE s.msisdn = :msisdn"),
        @NamedQuery(name = "SpCustomers.findByPinNo", query = "SELECT s FROM SpCustomers s WHERE s.pinNo = :pinNo"),
        @NamedQuery(name = "SpCustomers.findByDateCreated", query = "SELECT s FROM SpCustomers s WHERE s.dateCreated = :dateCreated"),
        @NamedQuery(name = "SpCustomers.findByIntrash", query = "SELECT s FROM SpCustomers s WHERE s.intrash = :intrash"),
        @NamedQuery(name = "SpCustomers.findByPinStatus", query = "SELECT s FROM SpCustomers s WHERE s.pinStatus = :pinStatus"),
        @NamedQuery(name = "SpCustomers.findByRegProcessStatus", query = "SELECT s FROM SpCustomers s WHERE s.regProcessStatus = :regProcessStatus"),
        @NamedQuery(name = "SpCustomers.findBySpId", query = "SELECT s FROM SpCustomers s WHERE s.spId = :spId"),
        @NamedQuery(name = "SpCustomers.findByNationalId", query = "SELECT s FROM SpCustomers s WHERE s.nationalId = :nationalId"),
        @NamedQuery(name = "SpCustomers.findByPotrait", query = "SELECT s FROM SpCustomers s WHERE s.potrait = :potrait"),
        @NamedQuery(name = "SpCustomers.findByAgencyBnkStatus", query = "SELECT s FROM SpCustomers s WHERE s.agencyBnkStatus = :agencyBnkStatus"),
        @NamedQuery(name = "SpCustomers.findBySpCustId", query = "SELECT s FROM SpCustomers s WHERE s.spCustId = :spCustId"),
        @NamedQuery(name = "SpCustomers.findByEncryptionType", query = "SELECT s FROM SpCustomers s WHERE s.encryptionType = :encryptionType"),
        @NamedQuery(name = "SpCustomers.findByAppLoginStatus", query = "SELECT s FROM SpCustomers s WHERE s.appLoginStatus = :appLoginStatus"),
        @NamedQuery(name = "SpCustomers.findByAccountNumber", query = "SELECT s FROM SpCustomers s WHERE s.accountNumber = :accountNumber")})
public class SpCustomers implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_CUSTOMERS_SEQ")
    @SequenceGenerator(name = "SP_CUSTOMERS_SEQ", sequenceName = "SP_CUSTOMERS_SEQ", allocationSize = 1)
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_CUSTOMERS_SEQ")
    @SequenceGenerator(name = "SP_CUSTOMERS_SEQ", sequenceName = "SP_CUSTOMERS_SEQ",allocationSize = 1)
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
    @Column(name = "PIN_NO")
    private String pinNo;
    @Column(name = "DATE_CREATED")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCreated;
    @Size(max = 255)
    @Column(name = "INTRASH")
    private String intrash;
    @Size(max = 255)
    @Column(name = "PIN_STATUS")
    private String pinStatus;
    @Column(name = "REG_PROCESS_STATUS")
    private BigInteger regProcessStatus;
    @Column(name = "SP_ID")
    private BigInteger spId;
    @Size(max = 255)
    @Column(name = "NATIONAL_ID")
    private String nationalId;
    @Size(max = 255)
    @Column(name = "POTRAIT")
    private String potrait;
    @Column(name = "AGENCY_BNK_STATUS")
    private BigInteger agencyBnkStatus;
    @Size(max = 255)
    @Column(name = "SP_CUST_ID")
    private String spCustId;
    @Size(max = 50)
    @Column(name = "ACCOUNT_NUMBER")
    private String accountNumber;
    @Lob
    @Column(name = "FINGERPRINT")
    private byte[] fingerprint;
    @Column(name = "ENCRYPTION_TYPE")
    private BigInteger encryptionType;
    @Column(name = "APP_LOGIN_STATUS")
    private BigInteger appLoginStatus;
    @JoinColumn(name = "CLIENT_ID", referencedColumnName = "ID", insertable = false, updatable = false)
    @OneToOne
    private SpClients spclients;
    @Transient
    private SpClientsAppConfigurations spClientsAppConfigurations;
    @Size(max = 255)
    @Column(name = "NEW_PIN_NO")
    private String newPinNo;
    @Column(name = "NEW_ENCRYPT")
    private BigInteger newEncrypt;
    @Column(name = "FIRST_TIME_LOGIN")
    private BigInteger firstTimeLogin;
    @Column(name = "IMEI")
    private String imei;
    @Column(name = "APP_VERSION")
    private String appVersion;
    @Column(name = "COMMENTS")
    private String comments;
    @Column(name = "PIN_RETRIES")
    private Integer pinRetries;
    @Column(name = "OTP_RETRIES")
    private Integer otpRetries;
    @Column(name = "SERVICE_CONFIGS")
    private String serviceConfigs;
    @Column(name = "SERVICE_LIMIT")
    private BigInteger serviceLimit;
    @Column(name = "FINGER_PRINT_SUBSCRIPTION")
    private String fingerPrintSubscription;


    @Column(name = "FINGERPRINT_STRING")
    private String fingerPrintString;

    @Column(name = "PSWRD_RETRIES")
    private Integer passRetries;

    @Column(name = "UUID")
    private String uuid;

    @Column(name = "PASSWORD")
    private String password;

    @Column(name = "CUSTOMER_EMAIL")
    private String customerEmail;

    @Column(name = "PORTAL_LOGIN_STATUS")
    private BigInteger portalLoginStatus;

    @Column(name = "IB_PORTAL_TOKEN")
    private String ibPortalToken;
    @Column(name = "APPROVAL_STATUS")
    private String approvalStatus;

    @Column(name = "DATE_APPROVED")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateApproved;

    @Column(name = "PICKED_FOR_VALIDATION")
    private BigInteger pickedForValidation;

    @Column(name = "MPESA_REGISTERED_NAME")
    private String mpesaRegisteredName;

    @Column(name = "VALIDATION_STATUS")
    private String validationStatus;

    @Column(name = "VALIDATION_DESC")
    private String validationDesc;

    @Column(name = "VALIDATION_STATUS_COUNT")
    private Integer validationStatusCount;
    @Column(name = "ENCRYPTION_KEY")
    private String encryptionKey;

    @Column(name = "ENCRYPTION_KEY_TYPE")
    private BigInteger encryptionKeyType;


    public String getIbPortalToken() {
        return ibPortalToken;
    }

    public void setIbPortalToken(String ibPortalToken) {
        this.ibPortalToken = ibPortalToken;
    }



    public BigInteger getAppLoginStatus() {
        return appLoginStatus;
    }

    public void setAppLoginStatus(BigInteger appLoginStatus) {
        this.appLoginStatus = appLoginStatus;
    }
    public SpClientsAppConfigurations getSpClientsAppConfigurations() {
        return spClientsAppConfigurations;
    }

    public void setSpClientsAppConfigurations(SpClientsAppConfigurations spClientsAppConfigurations) {
        this.spClientsAppConfigurations = spClientsAppConfigurations;
    }
    public SpClients getSpclients() {
        return spclients;
    }

    public void setSpclients(SpClients spclients) {
        this.spclients = spclients;
    }

    public SpCustomers() {
    }

    public SpCustomers(BigDecimal id) {
        this.id = id;
    }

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

    public String getPinNo() {
        return pinNo;
    }

    public void setPinNo(String pinNo) {
        this.pinNo = pinNo;
    }

    public String getNewPinNo() {
        return newPinNo;
    }

    public void setNewPinNo(String newPinNo) {
        this.newPinNo = newPinNo;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getIntrash() {
        return intrash;
    }

    public void setIntrash(String intrash) {
        this.intrash = intrash;
    }

    public String getPinStatus() {
        return pinStatus;
    }

    public void setPinStatus(String pinStatus) {
        this.pinStatus = pinStatus;
    }

    public BigInteger getRegProcessStatus() {
        return regProcessStatus;
    }

    public void setRegProcessStatus(BigInteger regProcessStatus) {
        this.regProcessStatus = regProcessStatus;
    }

    public BigInteger getNewEncrypt() {
        return newEncrypt;
    }

    public void setNewEncrypt(BigInteger newEncrypt) {
        this.newEncrypt = newEncrypt;
    }

    public BigInteger getSpId() {
        return spId;
    }

    public void setSpId(BigInteger spId) {
        this.spId = spId;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getPotrait() {
        return potrait;
    }

    public void setPotrait(String potrait) {
        this.potrait = potrait;
    }

    public BigInteger getAgencyBnkStatus() {
        return agencyBnkStatus;
    }

    public void setAgencyBnkStatus(BigInteger agencyBnkStatus) {
        this.agencyBnkStatus = agencyBnkStatus;
    }

    public String getSpCustId() {
        return spCustId;
    }

    public void setSpCustId(String spCustId) {
        this.spCustId = spCustId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public byte[] getFingerprint() {
        return fingerprint;
    }

    public void setFingerprint(byte[] fingerprint) {
        this.fingerprint = fingerprint;
    }

    public BigInteger getEncryptionType() {
        return encryptionType;
    }

    public void setEncryptionType(BigInteger encryptionType) {
        this.encryptionType = encryptionType;
    }

    public BigInteger getFirstTimeLogin() {
        return firstTimeLogin;
    }

    public void setFirstTimeLogin(BigInteger firstTimeLogin) {
        this.firstTimeLogin = firstTimeLogin;
    }

    public String getImei() {
        return imei;
    }

    public void setImei(String imei) {
        this.imei = imei;
    }

    public String getServiceConfigs() {
        return serviceConfigs;
    }

    public void setServiceConfigs(String serviceConfigs) {
        this.serviceConfigs = serviceConfigs;
    }

    public BigInteger getServiceLimit() {
        return serviceLimit;
    }

    public void setServiceLimit(BigInteger serviceLimit) {
        this.serviceLimit = serviceLimit;
    }

    public String getFingerPrintSubscription() {
        return fingerPrintSubscription;
    }

    public void setFingerPrintSubscription(String fingerPrintSubscription) {
        this.fingerPrintSubscription = fingerPrintSubscription;
    }

    public String getFingerPrintString() {
        return fingerPrintString;
    }

    public void setFingerPrintString(String fingerPrintString) {
        this.fingerPrintString = fingerPrintString;
    }

    public String getApprovalStatus() { return approvalStatus;  }

    public void setApprovalStatus(String approvalStatus) {  this.approvalStatus = approvalStatus;}

    public String getMpesaRegisteredName() {  return mpesaRegisteredName; }

    public void setMpesaRegisteredName(String mpesaRegisteredName) {  this.mpesaRegisteredName = mpesaRegisteredName; }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof SpCustomers)) {
            return false;
        }
        SpCustomers other = (SpCustomers) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "SpCustomers{" + "id=" + id + ", clientId=" + clientId + ", customerName=" + customerName + ", subscriptionStatus=" + subscriptionStatus + ", msisdn=" + msisdn + ", pinNo=" + pinNo + ", dateCreated=" + dateCreated + ", intrash=" + intrash + ", pinStatus=" + pinStatus + ", regProcessStatus=" + regProcessStatus + ", spId=" + spId + ", nationalId=" + nationalId + ", potrait=" + potrait + ", agencyBnkStatus=" + agencyBnkStatus + ", spCustId=" + spCustId + ", accountNumber=" + accountNumber + ", fingerprint=" + "" + ", encryptionType=" + encryptionType + ", appLoginStatus=" + appLoginStatus + ", imei=" + imei  +", serviceConfigs=" + serviceConfigs  +", serviceLimit=" + serviceLimit  +'}';

    }

    public String getAppVersion() {
        return appVersion;
    }

    public void setAppVersion(String appVersion) {
        this.appVersion = appVersion;
    }

    public Integer getPinRetries() {
        return pinRetries;
    }

    public void setPinRetries(Integer pinRetries) {
        this.pinRetries = pinRetries;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public Integer getOtpRetries() {
        return otpRetries;
    }

    public void setOtpRetries(Integer otpRetries) {
        this.otpRetries = otpRetries;
    }


    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getPassRetries() {
        return passRetries;
    }

    public void setPassRetries(Integer passRetries) {
        this.passRetries = passRetries;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String custEmail) {
        this.customerEmail = customerEmail;
    }

    public BigInteger getPortalLoginStatus() {
        return portalLoginStatus;
    }

    public void setPortalLoginStatus(BigInteger portalLoginStatus) {
        this.portalLoginStatus = portalLoginStatus;
    }

    public Date getDateApproved() { return dateApproved; }

    public void setDateApproved(Date dateApproved) { this.dateApproved = dateApproved; }

    public BigInteger getPickedForValidation() {  return pickedForValidation; }

    public void setPickedForValidation(BigInteger pickedForValidation) {   this.pickedForValidation = pickedForValidation;  }

    public String getValidationStatus() {  return validationStatus;  }

    public void setValidationStatus(String validationStatus) {  this.validationStatus = validationStatus;  }

    public String getValidationDesc() { return validationDesc; }

    public void setValidationDesc(String validationDesc) {  this.validationDesc = validationDesc;}

    public Integer getValidationStatusCount() {  return validationStatusCount;  }

    public void setValidationStatusCount(Integer validationStatusCount) {  this.validationStatusCount = validationStatusCount;   }

    public String getEncryptionKey() {  return encryptionKey;  }

    public void setEncryptionKey(String encryptionKey) {  this.encryptionKey = encryptionKey; }

    public BigInteger getEncryptionKeyType() {  return encryptionKeyType;  }

    public void setEncryptionKeyType(BigInteger encryptionKeyType) { this.encryptionKeyType = encryptionKeyType; }
}
