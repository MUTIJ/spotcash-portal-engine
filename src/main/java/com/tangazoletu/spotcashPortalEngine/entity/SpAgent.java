/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

@Entity
@Table(name = "SP_AGENTS")
@Data
@EqualsAndHashCode
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SpAgent{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_AGENTS_SEQ")
    @SequenceGenerator(name = "SP_AGENTS_SEQ", sequenceName = "SP_AGENTS_SEQ", allocationSize = 1)
    @Column(name = "AGENT_ID")
    private BigDecimal agentId;

    @Column(name = "AGENT_NAME")
    private String agentName;

    @Column(name = "PASSKEY")
    private String passKey;

    @Column(name = "ACTIVE_STATUS")
    private BigInteger activeStatus;

    @Column(name = "INTRASH")
    private String inTrash;

    @Column(name = "DATE_CREATED")
    private Date dateCreated;

    @Column(name = "BACKGROUND_COLOUR")
    private String backgroundColour;

    @Lob
    @Column(name = "CLIENT_LOGO")
    private String clientLogo;

    @Lob
    @Column(name = "RECEIPT_LOGO")
    private String receiptLogo;

    @Column(name = "CLIENT_ID")
    private BigInteger clientId;

    @Size(max = 255)
    @Column(name = "TAGLINE")
    private String tagline;

    @Size(max = 255)
    @Column(name = "FONT_COLOUR")
    private String fontColour;

    @Column(name = "PRINT_ENQUIRY")
    private BigInteger printEnquiry;

    @Column(name = "CBS_AUTH")
    private BigInteger cbsAuth;

    @Column(name = "ACCOUNT_DISPLAY")
    private BigInteger accountDisplay;

    @Column(name = "PRINT_AGENT_ID")
    private BigInteger printAgentId;

    @Column(name = "USE_NUMBER_KEYBOARD")
    private BigInteger useNumberKeyboard;

    @Column(name = "DISPLAY_ZREPORT")
    private BigInteger displayZReport;

    @Column(name = "AGENT_BALANCE")
    private BigInteger agentBalance;

    @Column(name = "SMS_URL")
    private String smsUrl;

    @Column(name = "ACCOUNT_VERIFICATION")
    private BigInteger accountVerification;

    @Column(name = "MEMBER_IMAGE")
    private BigInteger memberImage;

    @Column(name = "PRINT_ACCOUNT_NO")
    private BigInteger printAccountNo;

    @Column(name = "LOCK_ACCOUNT")
    private BigInteger lockAccount;
    @Column(name = "LOCK_COUNT")
    private BigInteger lockCount;
    @Column(name = "AUTHENTICATE_AGENT_TRANSACTION")
    private BigInteger authenticateAgentTransaction;
    @Column(name = "NM_ACCOUNT")
    private BigInteger displayNm_Trx;
    @Column(name = "NEW_PRINT_DESIGN")
    private BigInteger newPrintDesign;
    @Column(name = "ALLOW_ACCOUNT_NAME")
    private BigInteger allow_account_name;
    @Column(name = "FORCED_UPDATE")
    private BigInteger forcedUpdate;
    @Size(max = 250)
    @Column(name = "VERSION_OLD")
    private String versionOld;
    @Size(max = 250)
    @Column(name = "VERSION_NEW")
    private String versionNew;
    @Column(name = "PRINT_ACCOUNT_NAME")
    private BigInteger printAccountname;
    @Column(name = "WITHDRAWAL_SMS")
    private BigInteger enable_withdrawals_sms;
    @Column(name = "MEM_REG_REQ_ID_IMAGE")
    private BigInteger memRegReqIdImage;
    @Column(name = "MEM_REG_REQ_PASSPORT_IMAGE")
    private BigInteger memRegReqPassportImage;
    @Column(name = "MEM_REG_REQ_SIGNATURE_IMAGE")
    private BigInteger memRegReqSignatureImage;

    @Column(name = "MEM_REG_REQ_REG_FORM_IMAGE")
    private BigInteger memRegReqRegFormImage;

    @Column(name = "MEM_REG_REQ_NEW_BIO_DATA")
    private BigInteger memRegReqNewBioData;

    @Column(name = "RECEIPT_CONFIG")
    private String  receiptConfig;

    @Column(name = "RECEIPT_LABELS")
    private String  receiptLabels;

    @Column(name = "INACTIVE_TIMEOUT")
    private BigInteger inactiveTimeout;

    @Column(name = "AGENCY_SERVICES")
    private String  agencyServices;

    @Column(name = "PRINT_AGENT_RECEIPT")
    private BigInteger printAgentReceipt;

    @Lob
    @Column(name = "AGENT_RECEIPT_CONFIG")
    private String agentReceiptConfig;

    @Column(name = "STORE_BLACKLIST_COUNT")
    private BigInteger storeBlacklistCount;

    @Column(name = "STORE_BLACKLIST_TIME")
    private Double storeBlacklistTime;

    @Column(name = "OTP_RETRIES")
    private int otpRetries;

    @Column(name = "DEVICE_CAPTURE")
    private BigInteger deviceCapture;

    @Column(name = "WORKING_HOURS")
    private BigInteger workingHours;

    @Column(name = "SIM_BINDING")
    private BigInteger simBinding;

    @Column(name = "IMSI_INTERVAL")
    private int imsiInterval;

    @Column(name = "FENCE")
    private BigInteger fence;

    @Column(name = "DEACTIVATION_COUNT")
    private int deactivationCount;

    @Column(name = "CUSTOMER_PIN_RETRIES")
    private Integer customerPinRetries;
}
