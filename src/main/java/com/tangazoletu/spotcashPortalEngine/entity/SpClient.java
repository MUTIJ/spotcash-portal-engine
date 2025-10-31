/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tangazoletu.spotcashPortalEngine.entity;

import lombok.*;

import javax.persistence.*;
import java.math.BigInteger;
import java.util.Date;


@Entity
@Table(name = "SP_CLIENTS")
@Data
@EqualsAndHashCode
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SpClient{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "SP_CLIENTS_SEQ")
    @SequenceGenerator(name = "SP_CLIENTS_SEQ", sequenceName = "SP_CLIENTS_SEQ", allocationSize = 1)
    @Column(name = "ID")
    private BigInteger id;

    @Column(name = "CLIENT_ID")
    private BigInteger clientId;

    @Column(name = "CLIENT_NAME")
    private String clientName;

    @Column(name = "SHORT_CODE")
    private String shortCode;

    @Column(name = "BULKSMS_ID")
    private String bulksmsId;

    @Column(name = "PASSKEY")
    private String passkey;

    @Column(name = "MSISDN")
    private String msisdn;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "BRIDGE_STATUS")
    private String bridgeStatus;

    @Column(name = "ACTIVE_STATUS")
    private BigInteger activeStatus;

    @Column(name = "INTRASH")
    private String intrash;

    @Column(name = "DATE_CREATED")
    private Date dateCreated;

    @Column(name = "SEND_ALERT")
    private BigInteger sendAlert;

    @Column(name = "BUSINESS_CAT_ID")
    private BigInteger businessCatId;

    @Column(name = "BUSINESS_REGION_ID")
    private BigInteger businessRegionId;

    @Column(name = "WEBSITE")
    private String website;

    @Column(name = "CONTACT_PERSON")
    private String contactPerson;

    @Column(name = "LOWER_LIMIT")
    private BigInteger lowerLimit;

    @Column(name = "UPPER_LIMIT")
    private BigInteger upperLimit;

    @Column(name = "SMS_ALERT")
    private String smsAlert;

    @Column(name = "EMAIL_ALERT")
    private String emailAlert;

    @Column(name = "SMS_ALERT_NO")
    private String smsAlertNo;

    @Column(name = "EMAIL_ALERT_ADDR")
    private String emailAlertAddr;

    @Column(name = "SENDING_NUMBER")
    private String sendingNumber;

    @Column(name = "EXPIRE_AFTER")
    private BigInteger expireAfter;

    @Column(name = "IP_ADDRESS")
    private String ipAddress;

    @Column(name = "USE_IP")
    private String useIp;

    @Column(name = "POSTAL_ADDR")
    private String postalAddr;

    @Column(name = "BANK_NAME")
    private String bankName;

    @Column(name = "ACCOUNT_NUMBER")
    private String accountNumber;

    @Column(name = "BANK_BRANCH")
    private String bankBranch;

    @Column(name = "PAYBILL")
    private String paybill;

    @Column(name = "BULKSMS_PASSKEY")
    private String bulksmsPasskey;

    @Column(name = "ACCOUNT_NAME")
    private String accountName;

    @Column(name = "CLIENT_TYPE")
    private String clientType;

    @Column(name = "LAST_ALERT_TIME")
    private Date lastAlertTime;

    @Column(name = "USE_CLIENT_PAYBILL")
    private BigInteger useClientPaybill;

    @Column(name="USE_XML_TEMPLATE")
    private BigInteger useXmlTemplate;
    @Column(name = "RESTART_BRIDGE_STATUS")
    private BigInteger restartBridgeStatus;
    @Column(name = "REFERENCE")
    private String reference;
    @Column(name = "NOTIFY_FRIEND")
    private Integer notifyFriend;
    @Column(name = "PORTAL_OTP_AUTHENTICATION")
    private Integer portalOtpAuthentication;
    @Column(name = "SEND_RECEIPT")
    private Integer sendReceipt;
    @Column(name = "PORTAL_TIMEOUT")
    private BigInteger portalTimeout;
    @Column(name = "BRIDGE_PATH")
    private String bridgePath;
    @Column(name = "VALIDATE_DEPOSIT")
    private  String validateDeposit;
    @Column(name = "VALIDATE_DP_MSG")
    private String validateDpMsg;
    @Column(name = "SACCO_PAYBILL")
    private String saccoPaybill;
    @Column(name = "DELINK_USSD_DEST_STATUS")
    private String delinkUssdDestStatus;
    @Column(name = "CURRENT_USSD_CODE")
    private String currentUssdCode;
    @Column(name = "USE_UMBRELLA")
    private Integer useUmbrella;
    @Column(name = "ENABLE_TERMS")
    private Integer enableTerms;
    @Column(name = "TERMS_URL")
    private String termsUrl;
    @Column(name = "USE_SELF_SUBSCRIPTION")
    private Integer useSelfSubscription;
    @Column(name = "USE_IMSI")
    private Integer useImsi;
    @Column(name = "AUTO_ACTIVATION")
    private Integer autoActivation;
    @Column(name = "SWAP_DAYS_TO_UNAPPROVE")
    private Integer swapDaysToUnapprove;
    @Column(name = "AUTO_REJECT_ONSWAP")
    private Integer autoRejectOnswap;
    @Column(name = "MEMBER_AUTO_VALIDATION")
    private Integer memberAutoValidation;
    @Column(name = "MEMBER_AUTO_APPROVE")
    private Integer memberAutoApprove;
    @Column(name = "TERMS_AND_CONDITIONS")
    private String termsAndConditions;
    @Column(name = "LKS_DELIMITER")
    private String lksDelimiter;



}